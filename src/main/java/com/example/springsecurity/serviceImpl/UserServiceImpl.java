package com.example.springsecurity.serviceImpl;

import com.example.springsecurity.dao.UserRepository;
import com.example.springsecurity.exception.UserNotFoundException;
import com.example.springsecurity.model.User;
import com.example.springsecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User addUser(User user) {
        if(null != user) {
            String password = user.getPassword();
            String encryptPassword = passwordEncoder.encode(password);
            user.setPassword(encryptPassword);
            return userRepository.save(user);
        }
        return null;
    }

    @Override
    public String deleteUser(Long Id) {
        if(null != Id) {
            userRepository.findById(Id).orElseThrow(() -> new UserNotFoundException("Invalid User Id"));
            userRepository.deleteById(Id);
        }
        return "User deleted successfully";
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();

    }
}
