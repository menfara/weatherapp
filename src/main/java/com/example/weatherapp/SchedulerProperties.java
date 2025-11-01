package com.example.weatherapp;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Getter
@Setter
@Validated
@ConfigurationProperties(prefix = "app.scheduler")
public class SchedulerProperties {

    private boolean enabled = true;

    @NotBlank
    private String cron = "0 */15 * * * *";

    @Min(1)
    private int maxCities = 10;

    @Min(1)
    private int parallelism = 4;
}
