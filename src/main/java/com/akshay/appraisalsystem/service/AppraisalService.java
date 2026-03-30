package com.akshay.appraisalsystem.service;

import com.akshay.appraisalsystem.entity.Appraisal;
import com.akshay.appraisalsystem.repository.AppraisalRepository;

public interface AppraisalService {

    Appraisal createAppraisal(Long employeeId, Long cycleId);

    Appraisal updateAppraisal(Long id, Appraisal updated);

    Appraisal submitAppraisal(Long id, Long employeeId);

    Appraisal reviewAppraisal(Long id, Long managerId, Integer managerRating, String managerComment);
}
