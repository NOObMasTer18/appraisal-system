package com.akshay.appraisalsystem.entity;

import com.akshay.appraisalsystem.entity.enums.Role;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name="employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String password;

    private String department;

    @Enumerated(EnumType.STRING)
    private Role role;


}
