package com.example.demoUdemyP1.section1_gameTightlyCoupled;

public class GameRunner {

    private final MarioGame game;

    public GameRunner(MarioGame game) {  //Tight Coupled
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
