package ru.yandex.praktikum.client;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseHttpClient {
    protected static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";
    protected static final String CONTENT_TYPE = "application/json";

    protected RequestSpecification getRequestSpecification() {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .header("Content-type", CONTENT_TYPE);
    }
}
//