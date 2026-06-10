package com.example.demoUdemyP1.section8_springDependencyInjection.field;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
class FruitClass {
    @Autowired // Field Injection dependency
    DependencyAppleClass dependencyAppleClass;
    @Autowired
    DependencyOrangeClass dependencyOrangeClass;

    @Override
    public String toString() {
        return "Using " + dependencyAppleClass
                + " and " + dependencyOrangeClass;
    }
}
@Component
class DependencyAppleClass {

}

@Component
class DependencyOrangeClass {

}
@Configuration
@ComponentScan
public class DependencyInjection_Field_LauncherAppSection8 {


    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(DependencyInjection_Field_LauncherAppSection8.class);
        System.out.println("Defined bean definitions:");
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);

        System.out.println("FruitClass with dependencies injected using field injection");
        System.out.println(context.getBean(FruitClass.class).toString());

    }
}
