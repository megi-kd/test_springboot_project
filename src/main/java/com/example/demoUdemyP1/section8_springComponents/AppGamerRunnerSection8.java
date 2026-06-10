package com.example.demoUdemyP1.section8_springComponents;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.example.demoUdemyP1.section8_springComponents")
public class AppGamerRunnerSection8 {


    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(AppGamerRunnerSection8.class);
        System.out.println("Primary bean is MarioGame");
        context.getBean(GamingConsole.class).up(); //default is MarioGame
        context.getBean(GameRunner.class).run();

        System.out.println("Qualifier is used for SuperContraGame in other GameRunnerQualifier");
        context.getBean(GameRunnerQualifier.class).run();
    }
}
