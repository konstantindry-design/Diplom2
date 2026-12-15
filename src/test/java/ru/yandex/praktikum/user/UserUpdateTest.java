package ru.yandex.praktikum.user;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;

public class UserUpdateTest {

    private final UserClient userClient = new UserClient();
    private String accessToken;

    @Test
    public void updateUserWithAuthReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");

        User updatedUser = new User(user.getEmail() + "new", user.getPassword(), user.getName() + "new");
        Response response = userClient.update(accessToken, updatedUser);

        response.then().statusCode(200).body("success", equalTo(true));
    }

    @Test
    public void updateUserWithoutAuthReturnsUnauthorized() {
        User user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");

        User updatedUser = new User(user.getEmail() + "new", user.getPassword(), user.getName() + "new");
        Response response = userClient.update("", updatedUser);

        response.then().statusCode(401).body("success", equalTo(false));
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }
}
//
