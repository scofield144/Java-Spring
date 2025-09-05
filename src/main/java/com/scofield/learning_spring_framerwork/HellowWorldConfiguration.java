package com.scofield.learning_spring_framerwork;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
record Person (String name,int age){};
record Address (String country, String province ) {};
@Configuration
public class HellowWorldConfiguration {

    @Bean
    public String name( ) {
        return "Rangel";
    }

    @Bean
    public Person person() {
        return new Person("Tales", 24);
    }

    @Bean
    public Address address() {
        return new Address("Angola", "Luanda");
    }
}