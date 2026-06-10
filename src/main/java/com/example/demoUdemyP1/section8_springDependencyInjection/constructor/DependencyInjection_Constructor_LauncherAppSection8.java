package com.example.demoUdemyP1.section8_springDependencyInjection.constructor;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
class FruitClass {
    DependencyAppleClass dependencyAppleClass;
    DependencyOrangeClass dependencyOrangeClass;

    public FruitClass(DependencyAppleClass dependencyAppleClass,
                      DependencyOrangeClass dependencyOrangeClass) {
        System.out.println("Constructor injection dependency");
        this.dependencyAppleClass = dependencyAppleClass;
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
public class DependencyInjection_Constructor_LauncherAppSection8 {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(DependencyInjection_Constructor_LauncherAppSection8.class);
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
        System.out.println(context.getBean(FruitClass.class));
    }


}
