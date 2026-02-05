package com.example.spring_jpa.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = { "com.example.spring_jpa.entities" }) // Entity'leri bul.
@ComponentScan(basePackages = { "com.example.spring_jpa" }) // Controller'ları bul.
@EnableJpaRepositories(basePackages = { "com.example.spring_jpa" }) // Repository'leri bul.
public class SpringJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringJpaApplication.class, args);
	}

}
