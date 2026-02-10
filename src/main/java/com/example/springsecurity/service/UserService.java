package com.example.springsecurity.service;

import com.example.springsecurity.model.User;

public interface UserService {

    public User addUser(User user);
    public String deleteUser(Long Id);
}
