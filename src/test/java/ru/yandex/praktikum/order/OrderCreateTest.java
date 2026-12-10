package ru.yandex.praktikum.order;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.client.OrderClient;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.Order;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;

public class OrderCreateTest {

    private final UserClient userClient = new UserClient();
    private final OrderClient orderClient = new OrderClient();
    private String accessToken;

    private List<String> getRealIngredientIds() {
        return orderClient.getIngredients()
                .then().extract().path("data._id");
    }

    private List<String> pickIngredients(List<String> allIds, int count) {
        return allIds.subList(0, Math.min(count, allIds.size()));
    }

    @Test
    public void createOrderWithIngredientsAndAuthReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");

        List<String> ingredients = pickIngredients(getRealIngredientIds(), 3);
        Order order = new Order(ingredients);
        Response response = orderClient.create(order, accessToken);

        response.then().statusCode(200).body("success", equalTo(true));
    }

    @Test
    public void createOrderWithIngredientsWithoutAuthReturnsSuccess() {
        List<String> ingredients = pickIngredients(getRealIngredientIds(), 2);
        Order order = new Order(ingredients);
        Response response = orderClient.create(order, "");

        response.then().statusCode(200).body("success", equalTo(true));
    }

    @Test
    public void createOrderWithoutIngredientsReturnsError() {
        Order order = new Order(null);
        Response response = orderClient.create(order, "");

        response.then().statusCode(400).body("success", equalTo(false));
    }

    @Test
    public void createOrderWithInvalidIngredientHashReturnsServerError() {
        Order order = new Order(List.of("61c0c5a71d1f82001bdaaaa6d"));
        Response response = orderClient.create(order, "");

        response.then().statusCode(500);
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }
}


