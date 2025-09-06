package com.scofield.learning_spring_framerwork_dependence;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@ComponentScan
public class MainApp {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(MainApp.class);
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);

    }
}
