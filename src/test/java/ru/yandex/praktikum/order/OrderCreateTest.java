package ru.yandex.praktikum.order;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Test;
import ru.yandex.praktikum.client.OrderClient;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.Order;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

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
    @DisplayName("Создание заказа с ингредиентами авторизованным пользователем")
    @Description("Авторизованный пользователь создаёт заказ с валидными ингредиентами; ожидается 200 OK и success: true")
    public void createOrderWithIngredientsAndAuthReturnsSuccess() {
        User user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");

        List<String> ingredients = pickIngredients(getRealIngredientIds(), 3);
        Order order = new Order(ingredients);
        Response response = orderClient.create(order, accessToken);

        response.then().statusCode(HttpStatus.SC_OK).body("success", equalTo(true));
    }

    @Test
    @DisplayName("Создание заказа без авторизации")
    @Description("Неавторизованный пользователь создаёт заказ с валидными ингредиентами; ожидается 200 OK и success: true")
    public void createOrderWithIngredientsWithoutAuthReturnsSuccess() {
        List<String> ingredients = pickIngredients(getRealIngredientIds(), 2);
        Order order = new Order(ingredients);
        Response response = orderClient.create(order, "");

        response.then().statusCode(HttpStatus.SC_OK).body("success", equalTo(true));
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов")
    @Description("Попытка создать заказ без ингредиентов; ожидается 400 Bad Request, success: false и сообщение об ошибке")
    public void createOrderWithoutIngredientsReturnsError() {
        Order order = new Order(null);
        Response response = orderClient.create(order, "");

        response.then().statusCode(HttpStatus.SC_BAD_REQUEST)
                .body("success", equalTo(false))
                .body("message", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа с невалидным хешем ингредиента")
    @Description("Попытка создать заказ с несуществующим хешем ингредиента; ожидается 500 Internal Server Error")
    public void createOrderWithInvalidIngredientHashReturnsServerError() {
        Order order = new Order(List.of("61c0c5a71d1f82001bdaaaa6d"));
        Response response = orderClient.create(order, "");

        response.then().statusCode(HttpStatus.SC_INTERNAL_SERVER_ERROR);
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }
}



