package com.example.demoUdemyP1.section9_lazyInitialization;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
class ClassA {

}

@Component
class ClassB{
    private ClassA classA;

    public ClassB(ClassA classA) {
        System.out.println("Some initialization in ClassB");
        this.classA = classA;
    }
}


@Component
@Lazy
class ClassC{
    private ClassA classA;

    public ClassC(ClassA classA) {
        System.out.println("Some initialization in ClassC");
        this.classA = classA;
    }

    public void doSomething() {
        System.out.println("Calling method of ClassC");
    }
}

@Configuration
@ComponentScan
public class LazyInitializationLauncherApp {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(LazyInitializationLauncherApp.class);
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out:: println);
        System.out.println("Until here only ClassB is initialized, since ClassC is marked with @Lazy");
        context.getBean(ClassC.class).doSomething(); //this will initialize ClassC
        System.out.println("Now we can see initialization log from ClassC as well");
    }
}
