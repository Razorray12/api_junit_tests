package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/*
Класс содержащий базовые настройки для отправки запросов
 */
public class BaseRequestSpecification {

    /*
    Метод содержащий спецификацию для отправки запросов
    Определяет URL запроса
    Определяет один из базовых хедеров
     */
    public RequestSpecification getSpecification() {
        RequestSpecification request = RestAssured.given();
        request.baseUri("https://petstore.swagger.io");
        request.header("accept", "application/json");
        request.contentType("application/json"); // добавил, т.к всегда json ответ
        return request;
    }

}
