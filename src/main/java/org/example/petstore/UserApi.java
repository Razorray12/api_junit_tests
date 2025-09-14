package org.example.petstore;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.example.BaseRequestSpecification;

public class UserApi {

    RequestSpecification request = new BaseRequestSpecification().getSpecification();

    // Метод отправляющий запрос на получение пользователя по его имени
    public Response getUserByName(String username) {
        return request.get("/v2/user/{username}", username);
    }

    // Метод отправляющий запрос на создание пользователя
    public Response createUser(String userBody) {
        return request.body(userBody).post("/v2/user");
    }

    // Метод отправляющий запрос на удаление пользователя по его имени
    public Response deleteUser(String username) {
        return request.delete("/v2/user/{username}", username);
    }

}
