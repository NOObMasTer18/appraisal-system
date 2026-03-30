package com.akshay.appraisalsystem.repository;

import com.akshay.appraisalsystem.entity.Appraisal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppraisalRepository extends JpaRepository<Appraisal,Long> {
}
