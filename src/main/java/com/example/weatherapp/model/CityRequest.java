package com.example.weatherapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor
public class CityRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String country;
    @Column(name = "`localtime`")
    private String localtime;
    private double temp_c;
    private String condition_text;

    public CityRequest(String city, String country, String localtime, double temp_c, String condition_text) {
        this.city = city;
        this.country = country;
        this.localtime = localtime;
        this.temp_c = temp_c;
        this.condition_text = condition_text;
    }
}