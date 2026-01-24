package com.example.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.config.AppConfig;
import com.example.entity.User;
import com.example.service.UserService;

public class UserMain {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        UserService userService  = context.getBean(UserService.class);

        for (User user : userService.getUserList()) {
            System.out.println(user);
        }

          
    }

}
