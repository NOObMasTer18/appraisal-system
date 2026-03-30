package com.akshay.appraisalsystem.service;

import com.akshay.appraisalsystem.entity.AppraisalCycle;

import java.time.LocalDate;
import java.util.List;

public interface AppraisalCycleService {
    public AppraisalCycle createCycle(AppraisalCycle cycle);

    public List<AppraisalCycle> getAllCycles();

    public AppraisalCycle getCycleById(Long id);

    public AppraisalCycle updateCycle(Long id,AppraisalCycle cycle);

    public void deleteCycle(Long id);
}
