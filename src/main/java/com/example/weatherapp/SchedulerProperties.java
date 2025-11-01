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

    /** Enable/disable scheduled job */
    private boolean enabled = true;

    /** Cron expression used by @Scheduled (Spring format with seconds) */
    @NotBlank
    private String cron = "0 */15 * * * *";

    /** Max distinct recent cities to refresh */
    @Min(1)
    private int maxCities = 10;

    /** Parallel web calls to weather API */
    @Min(1)
    private int parallelism = 4;
}
