package com.example.demoUdemyP1.section2_gameLooslyCoupled;

public class GameRunner {

    private final GamingConsole game;

    public GameRunner(GamingConsole game) { //Loosly Coupled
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
