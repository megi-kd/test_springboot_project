package com.example.demoUdemyP1.section3_6_springLooslyCoupled;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;

public class AppGameBasicSpringLC {

    public static void main(String[] args) {
        //1.Launch context
        var context = new AnnotationConfigApplicationContext(AppConfig.class);
        //2.Configure the things we want Spring to manage -
        // defining AppConfig with @Configuration
        //defining method myName() with @Bean

        //3. Retrieving beans managed by Spring
        var result =   context.getBean("myName");
        System.out.println(result);
        var person = context.getBean("person");
        System.out.println(person);

        var address = context.getBean("myAddress");  //get Bean by name
        System.out.println(address);
        var address2 = context.getBean(Address.class); //get Bean by type
        System.out.println(address2);

        var personWithMethodCalls = context.getBean("personWithMethodCalls");
        System.out.println(personWithMethodCalls);

        var personWithAddress = context.getBean("personWithAddress");
        System.out.println(personWithAddress);

        var personWithAddress2 = context.getBean("personWithParametersFromOtherBean");
        System.out.println(personWithAddress2);


        var personWithAdd = context.getBean(PersonWithAddress.class); //get Bean by type



        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
        Arrays.stream(context.getBeanDefinitionNames()).forEach(beanName -> System.out.println(("beanName: " + beanName)));
       System.out.println(context.getBeanDefinition("person"));
    }
}
