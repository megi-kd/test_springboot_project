package com.example.demoUdemyP1.section7_gameLooslyCouplesAndSpringConfig;

import com.example.demoUdemyP1.section2_gameLooslyCoupled.GameRunner;
import com.example.demoUdemyP1.section2_gameLooslyCoupled.GamingConsole;
import com.example.demoUdemyP1.section2_gameLooslyCoupled.PacManGame;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GameConfiguration {

    @Bean
    public GamingConsole game() {
        return new PacManGame();
    }

    @Bean
    public GameRunner gameRunner(GamingConsole game) {
        return new GameRunner(game);
    }
}
