package com.akshay.appraisalsystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name="appraisal_cycles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppraisalCycle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cycleName;

    private LocalDate startDate;
    private LocalDate endDate;

    private String status;
}
