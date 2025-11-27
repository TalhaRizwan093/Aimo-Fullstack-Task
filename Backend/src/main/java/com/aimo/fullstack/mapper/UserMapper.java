package com.aimo.fullstack.mapper;

import com.aimo.fullstack.model.RandomUserApiResponse;
import com.aimo.fullstack.model.UserWithPet;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public final class UserMapper {

    public static List<UserWithPet> aggregateUsersWithPets(List<RandomUserApiResponse.UserData> users,
                                                            List<String> dogImages) {
        return IntStream.range(0, users.size())
                .mapToObj(i -> {
                    String petImage = i < dogImages.size() ? dogImages.get(i) : null;
                    return mapToUserWithPet(users.get(i), petImage);
                })
                .toList();
    }


    public static UserWithPet mapToUserWithPet(RandomUserApiResponse.UserData userData, String petImage) {
        UserWithPet userWithPet = new UserWithPet();

        userWithPet.setId(extractUserId(userData));
        userWithPet.setGender(userData.gender());
        userWithPet.setCountry(userData.nat());
        userWithPet.setName(formatFullName(userData.name()));
        userWithPet.setEmail(userData.email());
        userWithPet.setDob(mapDobInfo(userData.dob()));
        userWithPet.setPhone(userData.phone());
        userWithPet.setPetImage(petImage);

        return userWithPet;
    }

    private static String extractUserId(RandomUserApiResponse.UserData userData) {
        return Optional.ofNullable(userData.id())
                .map(RandomUserApiResponse.UserData.Id::value)
                .orElse("N/A");
    }

    private static String formatFullName(RandomUserApiResponse.UserData.Name name) {
        return name.first() + " " + name.last();
    }

    private static UserWithPet.DobInfo mapDobInfo(RandomUserApiResponse.UserData.Dob dob) {
        UserWithPet.DobInfo dobInfo = new UserWithPet.DobInfo();
        dobInfo.setDate(dob.date());
        dobInfo.setAge(dob.age());
        return dobInfo;
    }
}
