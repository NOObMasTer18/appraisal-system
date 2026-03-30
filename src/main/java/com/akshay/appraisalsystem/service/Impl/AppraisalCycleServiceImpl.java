package com.akshay.appraisalsystem.service.Impl;

import com.akshay.appraisalsystem.entity.AppraisalCycle;
import com.akshay.appraisalsystem.repository.AppraisalCycleRepository;
import com.akshay.appraisalsystem.service.AppraisalCycleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppraisalCycleServiceImpl implements AppraisalCycleService {

    @Autowired
    private AppraisalCycleRepository appraisalCycleRepository;

    @Override
    public AppraisalCycle createCycle(AppraisalCycle cycle) {
        return appraisalCycleRepository.save(cycle);
    }

    @Override
    public List<AppraisalCycle> getAllCycles() {
        return appraisalCycleRepository.findAll();
    }

    @Override
    public AppraisalCycle getCycleById(Long id) {
        return appraisalCycleRepository.findById(id).orElse(null);
    }

    @Override
    public AppraisalCycle updateCycle(Long id, AppraisalCycle updatedCycle) {
        AppraisalCycle existing = appraisalCycleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cycle not found"));

        if (updatedCycle.getCycleName() != null)
            existing.setCycleName(updatedCycle.getCycleName());

        if (updatedCycle.getStartDate() != null)
            existing.setStartDate(updatedCycle.getStartDate());

        if (updatedCycle.getEndDate() != null)
            existing.setEndDate(updatedCycle.getEndDate());

        if (updatedCycle.getStatus() != null)
            existing.setStatus(updatedCycle.getStatus());

        return appraisalCycleRepository.save(existing);
    }

    @Override
    public void deleteCycle(Long id){
        appraisalCycleRepository.deleteById(id);
    }




}
