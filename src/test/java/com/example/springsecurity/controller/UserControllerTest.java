package com.example.springsecurity.controller;

import com.example.springsecurity.exception.UserNotFoundException;
import com.example.springsecurity.model.User;
import com.example.springsecurity.service.UserService;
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
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    private User user;

    @BeforeEach
    void setup() {
        user = new User();
        user.setUserId(1L);
        user.setUsername("adminUser");
        user.setPassword("Admin@123");
        user.setRole("ADMIN");
    }

    @Test
    void addUser_success() throws Exception {
        Mockito.when(userService.addUser(any(User.class))).thenReturn(user);

        mockMvc.perform(post("/user/addUser")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated())
                .andExpect(content().string("User with Id 1 has been added"));
    }

    @Test
    void deleteUser_success() throws Exception {
        Mockito.when(userService.deleteUser(any(Long.class))).thenReturn("User deleted successfully");

        mockMvc.perform(delete("/user/deleteUser/1"))
                .andExpect(status().isAccepted())
                .andExpect(content().string("User deleted successfully"));
    }

    @Test
    void deleteUser_error() throws Exception {
        Mockito.when((userService.deleteUser(any(Long.class)))).thenThrow(new UserNotFoundException("Invalid User Id"));

        mockMvc.perform(delete("/user/deleteUser/0"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("404"))
                .andExpect(jsonPath("$.message").value("Invalid User Id"));
    }
}
