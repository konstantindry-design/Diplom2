package ru.yandex.praktikum.user;

import io.restassured.response.Response;
import org.junit.Test;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;

public class UserDeleteTest {

    private final UserClient userClient = new UserClient();

    @Test
    public void deleteExistingUserReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();
        Response registerResponse = userClient.register(user);
        String accessToken = registerResponse.then().extract().path("accessToken");

        Response response = userClient.delete(accessToken);

        response.then().statusCode(202).body("success", equalTo(true));
    }

    @Test
    public void deleteWithoutTokenReturnsUnauthorized() {
        Response response = userClient.delete("");

        response.then().statusCode(401).body("success", equalTo(false));
    }
}
//

