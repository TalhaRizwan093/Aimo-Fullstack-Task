package com.aimo.fullstack.util;

/**
 * Utility class for building API URLs
 */
public final class UrlBuilder {

    public static String buildRandomUserApiUrl(String baseUrl, int count, String nationality) {
        StringBuilder url = new StringBuilder(baseUrl)
                .append("?results=")
                .append(count);

        if (nationality != null && !nationality.isEmpty()) {
            url.append("&nat=").append(nationality);
        }

        return url.toString();
    }

    public static String buildDogApiUrl(String baseUrl, int batchSize) {
        return baseUrl.replace("/random", "/random/" + batchSize);
    }
}
