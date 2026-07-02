package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jms.annotation.EnableJms;
@EnableJms

@EntityScan(basePackages = {"com.example.model"})
@ComponentScan(basePackages = {"com.example"})
@EnableJpaRepositories(basePackages = {"com.example.repo"})
@SpringBootApplication
public class MovieTicketBookingFinalApplication {

    public static void main(String[] args) {
        SpringApplication.run(MovieTicketBookingFinalApplication.class, args);
    }
}