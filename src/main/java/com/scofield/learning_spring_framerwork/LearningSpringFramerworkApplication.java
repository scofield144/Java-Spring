package com.scofield.learning_spring_framerwork;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.lang.reflect.Array;
import java.util.Arrays;

@SpringBootApplication
public class LearningSpringFramerworkApplication {

	public static void main(String[] args){

        var context = new AnnotationConfigApplicationContext(HellowWorldConfiguration.class);
        System.out.println(context.getBean("name"));
        System.out.println(context.getBean("person"));
        System.out.println(context.getBean("address"));

        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);

//        SpringApplication.run(LearningSpringFramerworkApplication.class, args);

	}
}