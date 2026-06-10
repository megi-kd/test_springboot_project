package com.example.demoUdemyP1.section8_springDependencyInjection;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@ComponentScan
public class DependencyInjectionLauncherAppSection8 {


    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(DependencyInjectionLauncherAppSection8.class);
        System.out.println("Defined bean definitions:");
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);

    }
}
