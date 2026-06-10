package com.example.demoUdemyP1.section8_springComponents;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class GameRunnerQualifier {

    private final GamingConsole game;

    public GameRunnerQualifier(@Qualifier(value = "SuperContraGameQualifier") GamingConsole game) { //Loosly Coupled
        this.game = game;
    }

    public  void run(){
        System.out.println("Running game:"+ game);
        game.up();
        game.down();
        game.left();
        game.right();
    }
}
