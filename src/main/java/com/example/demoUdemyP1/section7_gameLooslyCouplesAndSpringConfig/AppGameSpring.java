package com.example.demoUdemyP1.section7_gameLooslyCouplesAndSpringConfig;

import com.example.demoUdemyP1.section2_gameLooslyCoupled.GameRunner;
import com.example.demoUdemyP1.section2_gameLooslyCoupled.GamingConsole;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppGameSpring {

  public static void main(String[] args) {

      var context = new AnnotationConfigApplicationContext(GameConfiguration.class);
      System.out.println("Using spring context with GameConfiguration class and calling defined bean 'game'");
      context.getBean(GamingConsole.class).up();
      context.getBean(GameRunner.class).run();
  }
}
