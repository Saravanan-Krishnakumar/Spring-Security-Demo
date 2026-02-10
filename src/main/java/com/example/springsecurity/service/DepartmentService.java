package com.example.springsecurity.service;


import com.example.springsecurity.model.Department;

public interface DepartmentService {

    public Department addDepartment(Department department);
    public String deleteDepartment(Long deptId);
}
