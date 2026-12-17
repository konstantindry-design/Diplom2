package ru.yandex.praktikum.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.praktikum.model.User;

public class UserClient extends BaseHttpClient {
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";
    private static final String USER_PATH = "/api/auth/user";

    @Step("Создание пользователя")
    public Response register(User user) {
        return getRequestSpecification()
                .body(user)
                .post(REGISTER_PATH);
    }

    @Step("Логин пользователя")
    public Response login(User user) {
        return getRequestSpecification()
                .body(user)
                .post(LOGIN_PATH);
    }

    @Step("Изменение данных пользователя")
    public Response update(String accessToken, User user) {
        return getRequestSpecification()
                .header("Authorization", accessToken)
                .body(user)
                .patch(USER_PATH);
    }

    @Step("Удаление пользователя")
    public Response delete(String accessToken) {
        return getRequestSpecification()
                .header("Authorization", accessToken)
                .delete(USER_PATH);
    }
}





