package com.example.weatherapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.mongodb.config.EnableReactiveMongoAuditing;

@SpringBootApplication
@EnableScheduling
@EnableReactiveMongoAuditing
@EnableConfigurationProperties({SchedulerProperties.class})
public class WeatherappApplication {
    public static void main(String[] args) {
        SpringApplication.run(WeatherappApplication.class, args);
    }
}
