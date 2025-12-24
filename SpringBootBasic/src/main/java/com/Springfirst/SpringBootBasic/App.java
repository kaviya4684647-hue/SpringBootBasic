package com.Springfirst.SpringBootBasic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.Springfirst.SpringBootBasic","controller"})
public class App {
    public static void main(String[] args) {
        System.out.println("Spring Boot Application Stared...");
        SpringApplication.run(App.class, args);
    }
}
