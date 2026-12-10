package ru.yandex.praktikum.user;

import io.restassured.response.Response;
import org.junit.Test;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;

public class UserCreateTest {

    private final UserClient userClient = new UserClient();

    @Test
    public void createUserWithUniqueDataReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();

        Response response = userClient.register(user);

        response.then().statusCode(200).body("success", equalTo(true));
    }

    @Test
    public void createDuplicateUserReturnsError() {
        User user = UserRandomizer.getRandomUser();
        userClient.register(user);

        Response response = userClient.register(user);

        response.then().statusCode(403).body("success", equalTo(false));
    }
}


