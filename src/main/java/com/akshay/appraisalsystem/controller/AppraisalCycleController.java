package com.akshay.appraisalsystem.controller;


import com.akshay.appraisalsystem.entity.AppraisalCycle;
import com.akshay.appraisalsystem.service.AppraisalCycleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cycles")
public class AppraisalCycleController {
    @Autowired
    private AppraisalCycleService appraisalCycleService;

    // Create
    @PostMapping
    public AppraisalCycle createCycle(@RequestBody AppraisalCycle appraisalCycle){
        return appraisalCycleService.createCycle(appraisalCycle);
    }

    // Get All
    @GetMapping
    public List<AppraisalCycle> getAllCycles(){
        return appraisalCycleService.getAllCycles();
    }

    // Get By ID
    @GetMapping("/{id}")
    public AppraisalCycle getCycleById(@PathVariable Long id){
        return appraisalCycleService.getCycleById(id);
    }

    // Update
    @PutMapping("/{id}")
    public AppraisalCycle updateCycle(@PathVariable Long id, @RequestBody AppraisalCycle appraisalCycle){
        return appraisalCycleService.updateCycle(id, appraisalCycle);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteCycleById(@PathVariable Long id){
        appraisalCycleService.deleteCycle(id);
        return "Cycle has been deleted!";
    }
}
