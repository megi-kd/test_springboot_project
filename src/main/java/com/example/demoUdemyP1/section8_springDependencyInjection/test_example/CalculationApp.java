package com.example.demoUdemyP1.section8_springDependencyInjection.test_example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class CalculationApp {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(CalculationApp.class);
        System.out.println("GET BusinessCalculationService Bean and call findMax using MongoDB as primary");
        System.out.println("max value:" + context.getBean(BusinessCalculationService.class).findMax());
    }
}
