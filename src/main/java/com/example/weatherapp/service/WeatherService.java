package com.example.weatherapp.service;

import com.example.weatherapp.dto.WeatherResponse;
import com.example.weatherapp.model.CityRequest;
import com.example.weatherapp.repository.CityRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WeatherService {

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final CityRequestRepository cityRequestRepository;

    @Transactional
    public WeatherResponse getWeatherAndLogRequest(String city) {
        String url = String.format(
                "%s/current.json?key=%s&q=%s&aqi=no",
                apiUrl, apiKey, city
        );
        WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);

        if (response != null && response.getLocation() != null) {
            CityRequest cityRequest = new CityRequest(
                    response.getLocation().getName(),
                    response.getLocation().getCountry(),
                    response.getLocation().getLocaltime(),
                    response.getCurrent().getTemp_c(),
                    response.getCurrent().getCondition().getText()
            );
            cityRequestRepository.save(cityRequest);
        }

        return response;
    }
}