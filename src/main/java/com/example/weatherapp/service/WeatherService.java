package com.example.weatherapp.service;

import com.example.weatherapp.dto.WeatherResponse;
import com.example.weatherapp.model.CityRequest;
import com.example.weatherapp.repository.CityRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class WeatherService {

    @Value("${weather.api.url}")
    private String apiBase;

    @Value("${weather.api.key}")
    private String apiKey;

    private final CityRequestRepository cityRequestRepository;
    private final WebClient webClient = WebClient.builder().build();

    public Mono<WeatherResponse> getWeatherAndLogRequest(String city) {
        String url = String.format("%s/current.json?key=%s&q=%s&aqi=no", apiBase, apiKey, city);
        return webClient.get()
                .uri(url)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(WeatherResponse.class)
                .flatMap(resp -> {
                    if (resp != null && resp.getLocation() != null && resp.getCurrent() != null) {
                        CityRequest req = CityRequest.builder()
                                .city(resp.getLocation().getName())
                                .country(resp.getLocation().getCountry())
                                .localtime(resp.getLocation().getLocaltime())
                                .tempC(resp.getCurrent().getTemp_c())
                                .condition(resp.getCurrent().getCondition().getText())
                                .build();
                        return cityRequestRepository.save(req).thenReturn(resp);
                    }
                    return Mono.justOrEmpty(resp);
                });
    }
}
