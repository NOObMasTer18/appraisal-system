package com.akshay.appraisalsystem.controller;

import com.akshay.appraisalsystem.entity.Appraisal;
import com.akshay.appraisalsystem.service.AppraisalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/appraisals")
public class AppraisalController {

    @Autowired
    private AppraisalService appraisalService;

    @PostMapping
    public Appraisal createAppraisal(@RequestParam Long id, @RequestParam Long cycleId){
        return appraisalService.createAppraisal(id, cycleId);
    }

    @PutMapping("/{id}")
    public Appraisal updateAppraisal(@PathVariable Long id, @RequestBody Appraisal appraisal){
        return appraisalService.updateAppraisal(id, appraisal);
    }

    @PostMapping("/{id}/submit")
    public Appraisal submitAppraisal(@PathVariable Long id, @RequestParam Long employeeId){
        return appraisalService.submitAppraisal(id,employeeId);
    }

    @PostMapping("/{id}/review")
    public Appraisal reviewAppraisal(@PathVariable Long id, @RequestParam Long managerId, @RequestParam Integer rating, @RequestParam String comment){
        return appraisalService.reviewAppraisal(id, managerId, rating, comment);
    }
}
