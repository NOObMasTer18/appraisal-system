package com.akshay.appraisalsystem.service.Impl;

import com.akshay.appraisalsystem.entity.Appraisal;
import com.akshay.appraisalsystem.entity.AppraisalCycle;
import com.akshay.appraisalsystem.entity.Employee;
import com.akshay.appraisalsystem.entity.enums.AppraisalStatus;
import com.akshay.appraisalsystem.entity.enums.Role;
import com.akshay.appraisalsystem.repository.AppraisalCycleRepository;
import com.akshay.appraisalsystem.repository.AppraisalRepository;
import com.akshay.appraisalsystem.repository.EmployeeRepository;
import com.akshay.appraisalsystem.service.AppraisalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AppraisalServiceImpl implements AppraisalService {

    @Autowired
    private AppraisalRepository appraisalRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AppraisalCycleRepository appraisalCycleRepository;

    @Override
    public Appraisal createAppraisal(Long employeeId, Long cycleId) {
        Employee employee = employeeRepository.findById(cycleId).orElseThrow(() -> new RuntimeException("Employee not found"));

        if(employee.getRole() != Role.EMPLOYEE ){
            throw new RuntimeException("Only employee can create appraisal");
        }
        AppraisalCycle cycle = appraisalCycleRepository.findById(cycleId).orElseThrow(() -> new RuntimeException("Cycle not found"));

        Appraisal appraisal = new Appraisal();
        appraisal.setEmployee(employee);
        appraisal.setCycle(cycle);
        appraisal.setStatus(AppraisalStatus.DRAFT);

        return appraisalRepository.save(appraisal);
    }

    @Override
    public Appraisal updateAppraisal(Long cycleId, Appraisal updated) {

        Appraisal existing = appraisalRepository.findById(cycleId).orElseThrow();

        if(existing.getStatus() != AppraisalStatus.DRAFT){
            throw new RuntimeException("Cannot edit after submission");
        }

        if(updated.getGoals() != null ){
            existing.setGoals(updated.getGoals());
        }

        if(updated.getSelfRating() != null){
            existing.setSelfRating(updated.getSelfRating());
        }

        return appraisalRepository.save(existing);

    }

    @Override
    public Appraisal submitAppraisal(Long id, Long employeeId) {

        Appraisal appraisal = appraisalRepository.findById(id).orElseThrow(() -> new RuntimeException("Appraisal not found"));

        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new RuntimeException("Employee not found"));

        if(employee.getRole() != Role.EMPLOYEE ){
            throw new RuntimeException("Only employee can submit appraisal");
        }

        appraisal.setStatus(AppraisalStatus.SUBMITTED);
        appraisal.setSubmittedAt(LocalDateTime.now());

        return appraisalRepository.save(appraisal);

    }

    @Override
    public Appraisal reviewAppraisal(Long id, Long managerId, Integer managerRating, String managerComment) {

        Appraisal appraisal = appraisalRepository.findById(id).orElseThrow(() -> new RuntimeException("Appraisal not found"));

        Employee manager = employeeRepository.findById(managerId).orElseThrow(() -> new RuntimeException("Manager not found"));

        if(manager.getRole() != Role.MANAGER){
            throw new RuntimeException("Only manager can review");
        }

        if(appraisal.getStatus() != AppraisalStatus.SUBMITTED){
            throw new RuntimeException("Appraisal not submitted yet");
        }

        appraisal.setManagerRating(managerRating);
        appraisal.setManagerComment(managerComment);
        appraisal.setStatus(AppraisalStatus.REVIEWED);

        return appraisalRepository.save(appraisal);

    }
}
