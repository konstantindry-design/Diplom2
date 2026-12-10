package ru.yandex.praktikum.user;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;

public class UserCreateTest {

    private final UserClient userClient = new UserClient();
    private String accessToken;

    @Test
    public void createUserWithUniqueDataReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();

        Response response = userClient.register(user);
        accessToken = response.then().extract().path("accessToken");

        response.then().statusCode(200).body("success", equalTo(true));
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }
}




