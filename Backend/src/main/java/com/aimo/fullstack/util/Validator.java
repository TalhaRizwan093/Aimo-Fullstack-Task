package com.aimo.fullstack.util;

import com.aimo.fullstack.constant.ApiConstants;
import com.aimo.fullstack.exception.ValidationException;

public final class Validator {

    //Validate nationality parameter for additional business logic
    public static void validateNationality(String nationality) {
        if (nationality != null && !nationality.trim().isEmpty()) {
            String trimmed = nationality.trim().toUpperCase();

            if (!trimmed.matches(ApiConstants.NATIONALITY_PATTERN)) {
                throw new ValidationException(
                        "Invalid nationality format. Use 2-letter country codes (e.g., 'FI' or 'FI,SE,NO')"
                );
            }

            String[] codes = trimmed.split(",");
            if (codes.length != java.util.stream.Stream.of(codes).distinct().count()) {
                throw new ValidationException("Duplicate country codes are not allowed");
            }
        }
    }
}
