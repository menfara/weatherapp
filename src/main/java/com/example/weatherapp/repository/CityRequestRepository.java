package com.example.weatherapp.repository;

import com.example.weatherapp.model.CityRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRequestRepository extends JpaRepository<CityRequest, Long> {
}
