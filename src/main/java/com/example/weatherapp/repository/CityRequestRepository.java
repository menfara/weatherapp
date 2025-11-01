package com.example.weatherapp.repository;

import com.example.weatherapp.model.CityRequest;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface CityRequestRepository extends ReactiveMongoRepository<CityRequest, String> {

    Flux<CityRequest> findTop100ByOrderByCreatedAtDesc();

}
