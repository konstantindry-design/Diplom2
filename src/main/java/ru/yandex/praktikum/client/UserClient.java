package ru.yandex.praktikum.client;

import io.restassured.response.Response;
import ru.yandex.praktikum.model.User;

public class UserClient extends BaseHttpClient {
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";

    public Response register(User user) {
        return getRequestSpecification()
                .body(user)
                .post(REGISTER_PATH);
    }

    public Response login(User user) {
        return getRequestSpecification()
                .body(user)
                .post(LOGIN_PATH);
    }
}


