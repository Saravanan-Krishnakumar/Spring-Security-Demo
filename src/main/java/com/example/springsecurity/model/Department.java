package com.example.springsecurity.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class Department {

    @Id
    @GeneratedValue
    private Long deptId;

    @NotEmpty
    private String deptName;

    @NotEmpty
    private String manager;

    @NotBlank
    private String deptCode;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Employee> employeeList = new ArrayList<>();
}
