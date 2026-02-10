package com.example.springsecurity.controller;


import com.example.springsecurity.exception.DepartmentNotFoundException;
import com.example.springsecurity.model.Department;
import com.example.springsecurity.service.DepartmentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DepartmentController.class)
@AutoConfigureMockMvc(addFilters = false)
public class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DepartmentService departmentService;

    @Autowired
    private ObjectMapper objectMapper;

    private Department department;

    @BeforeEach
    void setup() {
        department = new Department();
        department.setDeptId(1L);
        department.setDeptName("Technical");
        department.setManager("TechManager");
        department.setDeptCode("TECH");
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void addDepartment_success() throws Exception {
        Mockito.when(departmentService.addDepartment(any(Department.class))).thenReturn(department);

        mockMvc.perform(post("/department/addDepartment")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(department)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.deptId").value("1"))
                .andExpect(jsonPath("$.deptName").value("Technical"))
                .andExpect(jsonPath("$.manager").value("TechManager"))
                .andExpect(jsonPath("$.deptCode").value("TECH"));
    }

    @Test
    void deleteDepartment_success() throws Exception {
        Mockito.when(departmentService.deleteDepartment(any(Long.class))).thenReturn("Department Technical deleted successfully");

        mockMvc.perform(delete("/department/deleteDepartment/1"))
                .andExpect(status().isAccepted())
                .andExpect(content().string("Department Technical deleted successfully"));

    }

    @Test
    void deleteDepartment_error() throws Exception {
        Mockito.when(departmentService.deleteDepartment(any(Long.class))).thenThrow(new DepartmentNotFoundException("Invalid department Id"));

        mockMvc.perform(delete("/department/deleteDepartment/0"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("404"))
                .andExpect(jsonPath("$.message").value("Invalid department Id"));
    }

}
