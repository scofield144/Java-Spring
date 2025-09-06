package com.scofield.learning_spring_framerwork_game;

import org.springframework.stereotype.Component;

@Component
public class GameRunner {

    final private GameConsole game;


    public GameRunner(GameConsole game) {
        this.game = game;
    }
    public void run() {
        System.out.println("Running out");
        game.up();
        game.down();
        game.left();
        game.right();
    }
}
