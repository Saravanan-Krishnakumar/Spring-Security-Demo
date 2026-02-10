package com.example.springsecurity.serviceImpl;

import com.example.springsecurity.dao.DepartmentRepository;
import com.example.springsecurity.dao.EmployeeRepository;
import com.example.springsecurity.dao.UserRepository;
import com.example.springsecurity.exception.DepartmentNotFoundException;
import com.example.springsecurity.exception.EmployeeNotFoundException;
import com.example.springsecurity.exception.UserNotFoundException;
import com.example.springsecurity.model.Department;
import com.example.springsecurity.model.Employee;
import com.example.springsecurity.model.User;
import com.example.springsecurity.service.EmployeeService;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {


    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Employee getEmployeeById(Long id) {
        Employee employee = null;
        if(null != id) {
           employee = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee Id not found"));
        }
        return employee;
    }

    @Override
    public List<Employee> getEmployeeList() {
        return employeeRepository.findAll().stream().sorted().toList();
    }

    @Override
    public Employee addEmployee(Employee employee, Long deptId, Long userId) {
        Employee emp = null;
        if(null != employee && null != deptId && null != userId) {
            Department dept = departmentRepository.findById(deptId).orElseThrow(() -> new DepartmentNotFoundException("Invalid department Id"));
            User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("Invalid User Id"));
            employee.setDepartment(dept);
            employee.setUser(user);
            emp = employeeRepository.save(employee);
        }
        return emp;
    }

    @Override
    public String updateEmployee(Employee employee, Long empId) {
        Employee emp;
        if(null != employee) {
            emp = employeeRepository.findById(empId).orElseThrow(() -> new EmployeeNotFoundException("Invalid Employee Id"));
            if(StringUtils.isNotEmpty(employee.getEmployeeName()))
                emp.setEmployeeName(employee.getEmployeeName());
            if(StringUtils.isNotBlank(String.valueOf(employee.getAge())))
                emp.setAge(employee.getAge());
            if(StringUtils.isNotEmpty(employee.getDesignation()))
                emp.setDesignation(employee.getDesignation());
            if(StringUtils.isNotBlank(String.valueOf(employee.getSalary())))
                emp.setSalary(employee.getSalary());
            employeeRepository.save(emp);
        }
        return "Employee updated successfully";
    }

    @Override
    public String deleteEmployee(Long id) {
        if(null != id) {
            employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Invalid Employee Id"));
            employeeRepository.deleteById(id);
        }
        return "Employee deleted successfully";
    }
}
