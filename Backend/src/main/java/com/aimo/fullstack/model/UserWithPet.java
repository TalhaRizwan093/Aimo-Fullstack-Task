package com.aimo.fullstack.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserWithPet {
    private String id;
    private String gender;
    private String country;
    private String name;
    private String email;
    private DobInfo dob;
    private String phone;
    private String petImage;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DobInfo {
        private String date;
        private Integer age;
    }
}
