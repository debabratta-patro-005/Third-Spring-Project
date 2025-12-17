package com.kodnest.thirdspringproject;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ItDepartment implements Department {
    public void work() {
        System.out.println("ItDepartment work");
    }

    @Override
    public String toString() {
        return "ItDepartment{}";
    }
}
