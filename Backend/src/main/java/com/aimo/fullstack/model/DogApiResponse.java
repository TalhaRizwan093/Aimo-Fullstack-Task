package com.aimo.fullstack.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DogApiResponse(List<String> message, String status) {
}
