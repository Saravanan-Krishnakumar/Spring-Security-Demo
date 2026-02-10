package com.example.springsecurity.controller;

import com.example.springsecurity.exception.DepartmentNotFoundException;
import com.example.springsecurity.exception.EmployeeNotFoundException;
import com.example.springsecurity.model.Department;
import com.example.springsecurity.model.Employee;
import com.example.springsecurity.model.User;
import com.example.springsecurity.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
@AutoConfigureMockMvc(addFilters = false)
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    private Employee employee;

    @BeforeEach
    void setup() {
        User user = new User();
        user.setUserId(1L);
        user.setUsername("adminUser");
        user.setPassword("Admin@123");
        user.setRole("ADMIN");
        Department department = new Department();
        department.setDeptId(1L);
        department.setDeptName("Technical");
        department.setManager("TechManager");
        department.setDeptCode("TECH");
        employee = new Employee();
        employee.setEmployeeId(1L);
        employee.setEmployeeName("Employee");
        employee.setDesignation("Developer");
        employee.setAge(28);
        employee.setSalary(90000.00);
        employee.setDepartment(department);
        employee.setUser(user);
    }

    @Test
    void addEmployee_success() throws Exception {
        Mockito.when(employeeService.addEmployee(any(Employee.class), any(Long.class), any(Long.class))).thenReturn(employee);
        mockMvc.perform(post("/employee/addEmployee/department/1")
                        .param("userId", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee)))
                        .andExpect(status().isCreated())
                        .andExpect(jsonPath("$.employeeName").value("Employee"))
                        .andExpect(jsonPath("$.designation").value("Developer"))
                        .andExpect(jsonPath("$.age").value(28))
                        .andExpect(jsonPath("$.salary").value(90000.00));
    }

    @Test
    void addEmployee_error() throws Exception {
        Mockito.when(employeeService.addEmployee(any(Employee.class), any(Long.class), any(Long.class))).thenThrow(new DepartmentNotFoundException("Invalid department Id"));

        mockMvc.perform(post("/employee/addEmployee/department/0")
                .param("userId", "1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("404"))
                .andExpect(jsonPath("$.message").value("Invalid department Id"));
    }

    @Test
    void getEmployee_success() throws Exception {
        Mockito.when(employeeService.getEmployeeById(any(Long.class))).thenReturn(employee);

        mockMvc.perform(get("/employee/getEmployee/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeName").value("Employee"))
                .andExpect(jsonPath("$.designation").value("Developer"))
                .andExpect(jsonPath("$.age").value(28))
                .andExpect(jsonPath("$.salary").value(90000.00));
    }

    @Test
    void getEmployee_error() throws Exception {
        Mockito.when(employeeService.getEmployeeById(any(Long.class))).thenThrow(new EmployeeNotFoundException("Employee Id not found"));

        mockMvc.perform(get("/employee/getEmployee/0"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("404"))
                .andExpect(jsonPath("$.message").value("Employee Id not found"));
    }

    @Test
    void getEmployeeList() throws Exception {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(employee);
        Mockito.when(employeeService.getEmployeeList()).thenReturn(employeeList);

        mockMvc.perform(get("/employee/getEmployeeList"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void deleteEmployee() throws Exception {
        Mockito.when(employeeService.deleteEmployee(any(Long.class))).thenReturn("Employee deleted successfully");

        mockMvc.perform(delete("/employee/deleteEmployee/1"))
                .andExpect(status().isAccepted())
                .andExpect(content().string("Employee deleted successfully"));
    }

    @Test
    void updateEmployee() throws Exception {
        employee.setDesignation("Senior Developer");
        employee.setSalary(90000.00);
        Mockito.when(employeeService.updateEmployee(any(Employee.class), any(Long.class))).thenReturn("Employee updated successfully");

        mockMvc.perform(patch("/employee/updateEmployee/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isOk())
                .andExpect(content().string("Employee updated successfully"));

    }
}
