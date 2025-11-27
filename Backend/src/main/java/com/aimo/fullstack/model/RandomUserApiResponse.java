package com.aimo.fullstack.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RandomUserApiResponse(List<UserData> results) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record UserData(
            String gender,
            Name name,
            String email,
            String phone,
            Dob dob,
            Id id,
            String nat
    ) {
        @JsonIgnoreProperties(ignoreUnknown = true)
        public record Name(String first, String last) {
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public record Dob(String date, Integer age) {
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public record Id(String value) {
        }
    }
}
