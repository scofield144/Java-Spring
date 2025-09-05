package com.scofield.learning_spring_framerwork_02.demos;

public class WeatherService {
    private WeatherDAO weatherDAO = new StaticDataWeatherDAOImpl();

    public String getHistoricalHigh(String location) {
        return weatherDAO.find(location);
    }
}