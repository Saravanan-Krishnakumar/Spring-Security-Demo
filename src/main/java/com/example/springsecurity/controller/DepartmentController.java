package com.example.springsecurity.controller;

import com.example.springsecurity.model.Department;
import com.example.springsecurity.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/addDepartment")
    public ResponseEntity<Department> addDepartment(@Valid @RequestBody Department
                                                            department) {
        Department dept = departmentService.addDepartment(department);
        return new ResponseEntity<>(dept, HttpStatus.CREATED);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleteDepartment/{Id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long Id) {
        String res = departmentService.deleteDepartment(Id);
        return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
    }
}
