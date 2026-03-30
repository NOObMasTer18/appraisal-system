package com.akshay.appraisalsystem.entity;

import com.akshay.appraisalsystem.entity.enums.AppraisalStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Appraisal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "cycle_id")
    private AppraisalCycle cycle;

    private List<String> goals;

    private Integer selfRating;

    private String managerComment;

    private Integer managerRating;

    @Enumerated(EnumType.STRING)
    private AppraisalStatus status;

    private LocalDateTime submittedAt;

}
