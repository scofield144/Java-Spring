package com.scofield.learning_spring_framerwork_02.looseCoupling;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class AppConfig {
    @Bean
    @Profile("Gasoline")
    public Motor motorGasoline(){
        return new MotorGasoline();
    }
    @Bean
    @Profile("Electric")
    public Motor motorElectric(){
        return new MotorElectric();
    }

    @Bean
    public Car car(Motor motor) {
        return new Car(motor);
    }
}
