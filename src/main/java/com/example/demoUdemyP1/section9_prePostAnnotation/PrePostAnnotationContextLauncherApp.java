package com.example.demoUdemyP1.section9_prePostAnnotation;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
class ClassA {

    public void getReady() {
        System.out.println("Doing some logic ClassA");
    }
}

@Component
class ClassB {

    private ClassA classA;

    public ClassB(ClassA classA) {
        this.classA = classA;
        System.out.println("All initialization done, all dependencies are ready");
    }

    @PostConstruct
    public void postConstructInitialization() {
        //this method is called as soon as the dependencies are wired up and initialized
        System.out.println("Post Construct Initialization called");
        classA.getReady();
    }

    @PreDestroy
    public void cleanup() {
        //just before the bean is removed from the context, this method is called
        System.out.println("Cleanup called");
    }
}

@Configuration
@ComponentScan
public class PrePostAnnotationContextLauncherApp {

    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(PrePostAnnotationContextLauncherApp.class)) {
            Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
        }
    }
}