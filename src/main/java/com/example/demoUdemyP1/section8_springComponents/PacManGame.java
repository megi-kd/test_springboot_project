package com.example.demoUdemyP1.section8_springComponents;

import org.springframework.stereotype.Component;

@Component
public class PacManGame implements GamingConsole {
    @Override
    public void up() {
        System.out.println("PacMan Game up");
    }

    @Override
    public void down() {
        System.out.println("PacMan Game down");
    }

    @Override
    public void left() {
        System.out.println("PacMan Game left");
    }

    @Override
    public void right() {
        System.out.println("PacMan Game right");
    }
}
