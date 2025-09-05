package com.scofield.learning_spring_framerwork_02.demos;

public class StaticDataWeatherDAOImpl implements WeatherService {
    private WeatherDAO weatherDAO;


    public String getHistoricalHigh(String location) {
                WeatherDAO ws = weatherDAO.find(location);
        return "You in " + ws;
    }

    public WeatherDAO getWeatherDAO() {
        return weatherDAO;
    }

    public void setWeatherDAO(WeatherDAO weatherDAO) {
        this.weatherDAO = weatherDAO;
    }
}
