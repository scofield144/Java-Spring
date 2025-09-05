package com.scofield.learning_spring_framerwork_02;

import com.scofield.learning_spring_framerwork_02.demos.WeatherService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;

@SpringBootApplication
public class MainApp {
	public static void main(String[] args){
        WeatherService ws = new WeatherService();
        String weather = ws.getHistoricalHigh("New York");
        System.out.println(weather);
//        SpringApplication.run(LearningSpringFramerworkApplication.class, args);

	}
}