package com.example.demoUdemyP1.section8_springDependencyInjection.setters;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
class FruitClass {
    DependencyAppleClass dependencyAppleClass;
    DependencyOrangeClass dependencyOrangeClass;

    @Autowired
    public void setDependencyAppleClass(DependencyAppleClass dependencyAppleClass) {
        System.out.println("Setter injection dependency");
        this.dependencyAppleClass = dependencyAppleClass;
    }

    @Autowired
    public void setDependencyOrangeClass(DependencyOrangeClass dependencyOrangeClass) {
        this.dependencyOrangeClass = dependencyOrangeClass;
    }

    @Override
    public String toString() {
        return "Using " + dependencyAppleClass
                + " and " + dependencyOrangeClass;
    }
}
@Component
class DependencyAppleClass {
    @Override
    public String toString() {
        return "Dependency Apple Class";
    }
}

@Component
class DependencyOrangeClass {
    @Override
    public String toString() {
        return "Dependency Orange Class";
    }
}

@Configuration
@ComponentScan
public class DependencyInjection_Setters_LauncherAppSection8 {


    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(DependencyInjection_Setters_LauncherAppSection8.class);
        System.out.println("Defined bean definitions:");
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);

        System.out.println("FruitClass with dependencies injected using field injection");
        System.out.println(context.getBean(FruitClass.class));

    }
}
