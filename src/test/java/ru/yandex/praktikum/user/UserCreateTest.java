package ru.yandex.praktikum.user;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class UserCreateTest {

    private final UserClient userClient = new UserClient();
    private String accessToken;

    @Test
    @DisplayName("Создание пользователя с уникальными данными")
    @Description("Регистрация пользователя с валидными email, паролем и именем; ожидается 200 OK и success: true")
    public void createUserWithUniqueDataReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();

        Response response = userClient.register(user);
        accessToken = response.then().extract().path("accessToken");

        response.then().statusCode(HttpStatus.SC_OK).body("success", equalTo(true));
    }

    @Test
    @DisplayName("Создание пользователя без email")
    @Description("Попытка регистрации без обязательного поля email; ожидается 403 Forbidden, success: false и сообщение об ошибке")
    public void createUserWithoutEmailReturnsError() {
        User user = new User("", UserRandomizer.getRandomUser().getPassword(), UserRandomizer.getRandomUser().getName());

        Response response = userClient.register(user);

        response.then().statusCode(HttpStatus.SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", notNullValue());
    }

    @Test
    @DisplayName("Создание пользователя без пароля")
    @Description("Попытка регистрации без обязательного поля password; ожидается 403 Forbidden, success: false и сообщение об ошибке")
    public void createUserWithoutPasswordReturnsError() {
        User user = new User(UserRandomizer.getRandomUser().getEmail(), "", UserRandomizer.getRandomUser().getName());

        Response response = userClient.register(user);

        response.then().statusCode(HttpStatus.SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", notNullValue());
    }

    @Test
    @DisplayName("Создание пользователя без имени")
    @Description("Попытка регистрации без обязательного поля name; ожидается 403 Forbidden, success: false и сообщение об ошибке")
    public void createUserWithoutNameReturnsError() {
        User user = new User(UserRandomizer.getRandomUser().getEmail(), UserRandomizer.getRandomUser().getPassword(), "");

        Response response = userClient.register(user);

        response.then().statusCode(HttpStatus.SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", notNullValue());
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }
}





