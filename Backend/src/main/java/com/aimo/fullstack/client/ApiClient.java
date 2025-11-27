package com.aimo.fullstack.client;

import com.aimo.fullstack.model.DogApiResponse;
import com.aimo.fullstack.model.RandomUserApiResponse;
import com.aimo.fullstack.util.UrlBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Optional;

/**
 * Client for fetching data from external APIs
 */
public final class ApiClient {

    private static final Logger logger = LoggerFactory.getLogger(ApiClient.class);

    public static List<RandomUserApiResponse.UserData> fetchUsers(WebClient webClient, String url) {
        try {
            return Optional.ofNullable(webClient.get()
                            .uri(url)
                            .retrieve()
                            .bodyToMono(RandomUserApiResponse.class)
                            .block())
                    .map(RandomUserApiResponse::results)
                    .orElseThrow(() -> new RuntimeException("Failed to fetch users from RandomUser API"));
        } catch (Exception e) {
            logger.error("Error fetching users from RandomUser API: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch users from RandomUser API: " + e.getMessage(), e);
        }
    }

    public static Optional<List<String>> fetchDogImageBatch(WebClient webClient, String baseUrl, int batchSize) {
        String url = UrlBuilder.buildDogApiUrl(baseUrl, batchSize);

        try {
            return Optional.ofNullable(webClient.get()
                            .uri(url)
                            .retrieve()
                            .bodyToMono(DogApiResponse.class)
                            .block())
                    .map(DogApiResponse::message);
        } catch (Exception e) {
            logger.warn("Error fetching dog images batch of size {}: {}", batchSize, e.getMessage());
            return Optional.empty();
        }
    }
}
