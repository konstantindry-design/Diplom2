package ru.yandex.praktikum.model;

import java.util.Random;

public class UserRandomizer {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    private static final Random RANDOM = new Random();

    public static User getRandomUser() {
        String email = generateString(8) + "@example.com";
        String password = generateString(8);
        String name = generateString(6);
        return new User(email, password, name);
    }

    private static String generateString(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }
}
//