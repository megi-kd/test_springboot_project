package com.example.demoUdemyP1.section2_gameLooslyCoupled;

public class AppGameBasicLC {

    public static void main(String[] args) {
        var marioGame = new MarioGame();
        var superContraGame = new SuperContraGame();
        var pacManGame = new PacManGame();
        var game1 = new GameRunner(marioGame);   //Loosly Coupled
        game1.run();
        var game2 = new GameRunner(superContraGame);   //Loosly Coupled
        game2.run();

        var game3 = new GameRunner(pacManGame);   //Loosly Coupled
        game3.run();
    }
}
