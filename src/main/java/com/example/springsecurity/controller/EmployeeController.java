package com.example.springsecurity.controller;

import com.example.springsecurity.model.Employee;
import com.example.springsecurity.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/getEmployee/{Id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long Id) {
        Employee employee = employeeService.getEmployeeById(Id);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @GetMapping("/getEmployeeList")
    public ResponseEntity<List<Employee>> getEmployeeList() {
        List<Employee> employeeList = employeeService.getEmployeeList();
        return new ResponseEntity<>(employeeList, HttpStatus.OK);
    }

    @PostMapping("/addEmployee/department/{deptId}")
    public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee employee, @PathVariable Long deptId, @RequestParam (name = "userId") Long userId) {
        Employee emp = employeeService.addEmployee(employee, deptId, userId);
        return new ResponseEntity<>(emp, HttpStatus.CREATED);
    }

    @PatchMapping("/updateEmployee/{Id}")
    public ResponseEntity<String> updateEmployee(@RequestBody Employee employee, @PathVariable Long Id) {
        String res = employeeService.updateEmployee(employee, Id);
        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleteEmployee/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        String res = employeeService.deleteEmployee(id);
        return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
    }

}
