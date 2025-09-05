package com.scofield.learning_spring_framerwork_02.demos;

public class StaticDataWeatherDAOImpl implements WeatherDAO{
    @Override
    public String find(String location) {
        return "Sunny in " + location;
    }
}
