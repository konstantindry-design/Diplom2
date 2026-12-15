package ru.yandex.praktikum.order;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.client.OrderClient;
import ru.yandex.praktikum.client.UserClient;
import ru.yandex.praktikum.model.User;
import ru.yandex.praktikum.model.UserRandomizer;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class OrderGetTest {

    private final UserClient userClient = new UserClient();
    private final OrderClient orderClient = new OrderClient();
    private String accessToken;

    @Before
    public void setUp() {
        User user = UserRandomizer.getRandomUser();
        accessToken = userClient.register(user).then().extract().path("accessToken");
    }

    @Test
    @DisplayName("Получение заказов авторизованным пользователем")
    @Description("Авторизованный пользователь запрашивает список своих заказов; ожидается 200 OK и success: true")
    public void getOrdersWithAuthReturnsSuccess() {
        Response response = orderClient.getUserOrders(accessToken);

        response.then().statusCode(HttpStatus.SC_OK).body("success", equalTo(true));
    }

    @Test
    @DisplayName("Получение заказов без авторизации")
    @Description("Запрос списка заказов без токена авторизации; ожидается 401 Unauthorized, success: false и сообщение об ошибке")
    public void getOrdersWithoutAuthReturnsUnauthorized() {
        Response response = orderClient.getUserOrders("");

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
