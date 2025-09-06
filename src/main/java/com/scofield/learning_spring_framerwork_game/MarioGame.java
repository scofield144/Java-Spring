package com.scofield.learning_spring_framerwork_game;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MarioGame implements GameConsole{
    public void up() {
        System.out.println("jump");
    }
    public void down() {
        System.out.println("Go into the hole");
    }public void left() {
        System.out.println("Go back");
    }public void right() {
        System.out.println("Go in front");
    }
}
