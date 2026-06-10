package com.example.demoUdemyP1.section8_springComponents;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MarioGame implements GamingConsole {
    
    public void up() {
        System.out.println("Mario goes up");
    }

     public void down() {
        System.out.println("Mario goes down");
    }

     public void left() {
        System.out.println("Mario goes left");
    }

     public void right() {
        System.out.println("Mario goes right");
    }
}
