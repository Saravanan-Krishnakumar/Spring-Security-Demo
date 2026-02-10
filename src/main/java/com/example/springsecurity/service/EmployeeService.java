package com.example.springsecurity.service;


import com.example.springsecurity.model.Employee;

import java.util.List;

public interface EmployeeService {

    public Employee getEmployeeById(Long id);
    public List<Employee> getEmployeeList();
    public Employee addEmployee(Employee employee, Long deptId, Long userId);
    public String updateEmployee(Employee employee, Long Id);
    public String deleteEmployee(Long id);

}
