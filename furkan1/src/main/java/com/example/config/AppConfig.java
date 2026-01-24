package com.example.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.entity.User;
import com.example.service.UserService;

@Configuration
public class AppConfig {

    @Bean
    public UserService userService() {

        UserService userService = new UserService();

        List<User> users = new ArrayList<>();
        users.add(new User("Kaan"));
        users.add(new User("Ayhan"));

        userService.setUserList(users);

        return userService;

    }

}
