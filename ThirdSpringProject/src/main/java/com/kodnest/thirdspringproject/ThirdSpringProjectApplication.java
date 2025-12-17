package com.kodnest.thirdspringproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ThirdSpringProjectApplication {

    public static void main(String[] args) {

        ApplicationContext ac = SpringApplication.run(ThirdSpringProjectApplication.class, args);
        Employee emp = ac.getBean(Employee.class);
        System.out.println(emp);
    }

}
