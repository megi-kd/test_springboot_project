package com.example.demoUdemyP1.section1_gameTightlyCoupled;

public class AppGameBasicTC {

    public static void main(String[] args) {
        MarioGame marioGame = new MarioGame();
        GameRunner game = new GameRunner(marioGame);  //Tight Coupled
        //SuperContraGame superContraGame = new SuperContraGame();
        //GameRunner game = new GameRunner(superContraGame);

        game.run();
    }
}
