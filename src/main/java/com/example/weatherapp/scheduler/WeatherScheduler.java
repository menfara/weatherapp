package com.example.weatherapp.scheduler;

import com.example.weatherapp.SchedulerProperties;
import com.example.weatherapp.model.CityRequest;
import com.example.weatherapp.repository.CityRequestRepository;
import com.example.weatherapp.service.WeatherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Component
@RequiredArgsConstructor
public class WeatherScheduler {

    private final CityRequestRepository cityRequestRepository;
    private final WeatherService weatherService;
    private final SchedulerProperties props;


    @Scheduled(cron = "${app.scheduler.cron}")
    public void refreshRecentCities() {
        if (!props.isEnabled()) {
            log.debug("Scheduler disabled, skipping run");
            return;
        }

        AtomicInteger processed = new AtomicInteger();

        cityRequestRepository.findTop100ByOrderByCreatedAtDesc()
                .map(CityRequest::getCity)
                .filter(city -> city != null && !city.isBlank())
                .distinct()
                .take(props.getMaxCities())
                .doOnSubscribe(s -> log.info("Scheduler started: refreshing up to {} cities", props.getMaxCities()))
                .flatMap(city -> weatherService.getWeatherAndLogRequest(city)
                                .doOnSuccess(resp -> {
                                    int n = processed.incrementAndGet();
                                    log.info("Refreshed [{}] (#{})", city, n);
                                })
                                .doOnError(err -> log.warn("Failed to refresh [{}]: {}", city, err.toString()))
                                .onErrorResume(e -> reactor.core.publisher.Mono.empty()) // swallow errors per-city
                        , props.getParallelism())
                .publishOn(Schedulers.boundedElastic())
                .then()
                .doOnTerminate(() -> log.info("Scheduler finished, processed {} cities", processed.get()))
                .subscribe();
    }
}
