package ru.yandex.praktikum.client;

import io.restassured.response.Response;
import ru.yandex.praktikum.model.Order;

public class OrderClient extends BaseHttpClient {
    private static final String ORDER_PATH = "/api/orders";
    private static final String INGREDIENTS_PATH = "/api/ingredients";

    public Response create(Order order, String accessToken) {
        return getRequestSpecification()
                .header("Authorization", accessToken)
                .body(order)
                .post(ORDER_PATH);
    }

    public Response getUserOrders(String accessToken) {
        return getRequestSpecification()
                .header("Authorization", accessToken)
                .get(ORDER_PATH);
    }

    public Response getIngredients() {
        return getRequestSpecification()
                .get(INGREDIENTS_PATH);
    }
}

