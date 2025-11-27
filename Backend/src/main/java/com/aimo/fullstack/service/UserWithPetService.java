package com.aimo.fullstack.service;

import com.aimo.fullstack.client.ApiClient;
import com.aimo.fullstack.constant.ApiConstants;
import com.aimo.fullstack.mapper.UserMapper;
import com.aimo.fullstack.model.RandomUserApiResponse;
import com.aimo.fullstack.model.UserWithPet;
import com.aimo.fullstack.util.UrlBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

@Service
public class UserWithPetService {

    private static final Logger logger = LoggerFactory.getLogger(UserWithPetService.class);

    private final WebClient webClient;
    private final String randomUserApiUrl;
    private final String dogApiUrl;

    public UserWithPetService(WebClient webClient,
                              @Value("${api.randomuser.url}") String randomUserApiUrl,
                              @Value("${api.dogceo.url}") String dogApiUrl) {
        this.webClient = webClient;
        this.randomUserApiUrl = randomUserApiUrl;
        this.dogApiUrl = dogApiUrl;
    }

    public List<UserWithPet> getUsersWithPets(Integer count, String nationality) {
        int userCount = (count != null) ? count : ApiConstants.DEFAULT_USER_COUNT;
        String normalizedNationality = (nationality != null && !nationality.trim().isEmpty())
                ? nationality.trim().toUpperCase()
                : null;

        logger.info("Fetching {} users with pets, nationality filter: {}", userCount, normalizedNationality);

        try {
            // Fetch users from RandomUser API
            String userUrl = UrlBuilder.buildRandomUserApiUrl(randomUserApiUrl, userCount, normalizedNationality);
            List<RandomUserApiResponse.UserData> users = ApiClient.fetchUsers(webClient, userUrl);

            if (users.isEmpty()) {
                return Collections.emptyList();
            }

            // Fetch dog images from Dog CEO API
            List<String> dogImages = fetchDogImages(webClient, dogApiUrl, userCount);

            // Aggregate users with their pets
            return UserMapper.aggregateUsersWithPets(users, dogImages);

        } catch (Exception e) {
            logger.error("Error fetching users with pets", e);
            throw new RuntimeException("Failed to fetch users with pets: " + e.getMessage(), e);
        }
    }

    private List<String> fetchDogImages(WebClient webClient, String baseUrl, int count) {
        List<String> allDogImages = new ArrayList<>();
        int maxBatchSize = ApiConstants.MAX_DOG_API_BATCH_SIZE;

        int batches = (count + maxBatchSize - 1) / maxBatchSize;

        IntStream.range(0, batches).forEach(i -> {
            int batchSize = Math.min(maxBatchSize, count - (i * maxBatchSize));
            ApiClient.fetchDogImageBatch(webClient, baseUrl, batchSize).ifPresent(allDogImages::addAll);
        });

        return allDogImages;
    }

}
