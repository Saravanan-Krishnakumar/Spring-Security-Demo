package com.example.springsecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableMethodSecurity
public class ProjectConfig {

    /*
        Method to intercept the request
        for authentication
     */
    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(AbstractHttpConfigurer::disable)
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))
                .authorizeHttpRequests((requests) ->

                 //Public endpoint (no auth)
                requests.requestMatchers("/user/addUser",
                                "/h2-console/**").permitAll()

                //Admin only endpoints
                        .requestMatchers("/department/**",
                                "/user/deleteUser/**").authenticated()

                //Public endpoints (Auth required)
                        .requestMatchers("/employee/addEmployee/department/**",
                                "/employee/getEmployee/**",
                                "/employee/getEmployeeList",
                                "/employee/updateEmployee/**",
                                "/employee/deleteEmployee/**").authenticated()
                );
        httpSecurity.httpBasic(withDefaults());
        return httpSecurity.build();
    }


    /*
        Password encode bean for encryption
     */
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
