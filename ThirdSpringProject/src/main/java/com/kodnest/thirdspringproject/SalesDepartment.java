package com.kodnest.thirdspringproject;

import org.springframework.stereotype.Component;

@Component
public class SalesDepartment implements Department {
    public void work() {
        System.out.println("SalesDepartment work");
    }
}
