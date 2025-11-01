package com.example.weatherapp.dto;

import lombok.Data;

@Data
public class WeatherResponse {
    private Location location;
    private Current current;

    @Data
    public static class Location {
        private String name;
        private String region;
        private String country;
        private String localtime;
    }

    @Data
    public static class Current {
        private double temp_c;
        private Condition condition;
        private double wind_kph;
        private int humidity;
    }

    @Data
    public static class Condition {
        private String text;
        private String icon;
    }
}
