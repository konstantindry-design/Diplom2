package ru.yandex.praktikum.user;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class UserLoginTest {

    private final UserClient userClient = new UserClient();
    private User user;
    private String accessToken;

    @Before
    public void setUp() {
        user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");
    }

    @Test
    @DisplayName("Логин с неверным логином")
    @Description("Авторизация с несуществующим email и корректным паролем; ожидается 401 Unauthorized, success: false и сообщение об ошибке")
    public void loginWithWrongEmailReturnsError() {
        User wrongEmailUser = new User("wrong" + user.getEmail(), user.getPassword(), user.getName());

        Response response = userClient.login(wrongEmailUser);

        response.then().statusCode(HttpStatus.SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", notNullValue());
    }

    @Test
    @DisplayName("Логин с неверным паролем")
    @Description("Авторизация с существующим email и неверным паролем; ожидается 401 Unauthorized, success: false и сообщение об ошибке")
    public void loginWithWrongPasswordReturnsError() {
        User wrongPasswordUser = new User(user.getEmail(), "incorrect" + user.getPassword(), user.getName());

        Response response = userClient.login(wrongPasswordUser);

        response.then().statusCode(HttpStatus.SC_UNAUTHORIZED)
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


