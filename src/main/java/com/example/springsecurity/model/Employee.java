package com.example.springsecurity.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
public class Employee {

    @Id
    @GeneratedValue
    private Long employeeId;

    @NotEmpty
    private String employeeName;

    @NotEmpty
    private String designation;

    @NotNull
    private int age;

    @NotNull
    private double salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @JsonIgnore
    private Department department;

    @OneToOne
    @JoinColumn(name = "user_Id", unique = true)
    @JsonIgnore
    private User user;
}
