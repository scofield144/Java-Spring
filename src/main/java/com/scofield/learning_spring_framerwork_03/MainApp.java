package com.scofield.learning_spring_framerwork_03;

import com.scofield.learning_spring_framerwork_game.GameConsole;
import com.scofield.learning_spring_framerwork_game.GameRunner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(" com.scofield.learning_spring_framerwork_game")
public class MainApp {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(MainApp.class);

        context.getBean(GameConsole.class).up();
        context.getBean(GameRunner.class).run();



    }
}
