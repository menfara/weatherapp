package com.example.weatherapp.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "city_requests")
public class CityRequest {
    @Id
    private String id;
    private String city;
    private String country;
    private String localtime;
    private double tempC;
    private String condition;

    @CreatedDate
    private Instant createdAt;
}
