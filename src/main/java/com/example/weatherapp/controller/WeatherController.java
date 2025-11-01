package com.example.weatherapp.controller;

import com.example.weatherapp.dto.WeatherResponse;
import com.example.weatherapp.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Mono;

@Controller
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping("/")
    public Mono<String> index() {
        return Mono.just("weather");
    }

    @GetMapping("/weather")
    public Mono<String> getWeather(@RequestParam String city, Model model) {
        return weatherService.getWeatherAndLogRequest(city)
                .map(resp -> {
                    model.addAttribute("weather", resp);
                    return "weather";
                });
    }

    @GetMapping("/api/weather")
    public Mono<WeatherResponse> api(@RequestParam String city) {
        return weatherService.getWeatherAndLogRequest(city);
    }
}
