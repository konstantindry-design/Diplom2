package ru.yandex.praktikum.user;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;

public class UserLoginTest {

    private final UserClient userClient = new UserClient();
    private String accessToken;

    @Test
    public void loginWithExistingUserReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");

        Response response = userClient.login(user);

        response.then().statusCode(200).body("success", equalTo(true));
    }

    @Test
    public void loginWithWrongPasswordReturnsError() {
        User user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");

        User wrongPasswordUser = new User(user.getEmail(), "incorrect" + user.getPassword(), user.getName());
        Response response = userClient.login(wrongPasswordUser);

        response.then().statusCode(401).body("success", equalTo(false));
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }
}


