package ru.yandex.praktikum.order;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.client.OrderClient;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;

public class OrderGetTest {

    private final UserClient userClient = new UserClient();
    private final OrderClient orderClient = new OrderClient();
    private String accessToken;

    @Test
    public void getOrdersWithAuthReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");

        Response response = orderClient.getUserOrders(accessToken);

        response.then().statusCode(200).body("success", equalTo(true));
    }

    @Test
    public void getOrdersWithoutAuthReturnsUnauthorized() {
        Response response = orderClient.getUserOrders("");

        response.then().statusCode(401).body("success", equalTo(false));
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }
}
