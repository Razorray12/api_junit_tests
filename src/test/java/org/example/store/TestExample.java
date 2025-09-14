package org.example.store;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.example.petstore.UserApi;
import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestExample {


    UserApi user = new UserApi(); // Класс для отправки запросов из User

    final String BODY = "{\n" +
            "  \"id\": 8,\n" +
            "  \"username\": \"user12345\",\n" +
            "  \"firstName\": \"Ivan\",\n" +
            "  \"lastName\": \"Ivanov\",\n" +
            "  \"email\": \"ivanov@example.ru\",\n" +
            "  \"password\": \"12345\",\n" +
            "  \"phone\": \"+79999999999\",\n" +
            "  \"userStatus\": 0\n" +
            "}";

    // Тест для проверки работы создания пользователя, в случае успеха статус код равен 200, возвращает json с id пользователя
    @Test
    @Order(1)
    public void shouldCreateUserSuccessfully() {
        Response response = user.createUser(BODY);
        String message = response.then().statusCode(200).extract().path("message");
        String id = JsonPath.from(BODY).getString("id");
        Assertions.assertEquals(id,message);
    }

    // Тест для проверки поиска пользователя по username, в случае успеха статус код равен 200, возвращает json идентичный BODY
    @Test
    @Order(2)
    public void testFindUserByUsernameSuccessfully() {
        String username = JsonPath.from(BODY).getString("username");
        Response response = user.getUserByName(username);

        String usernameFromResponse = response.then().statusCode(200).extract().path("username");

        Assertions.assertEquals(username,usernameFromResponse);
    }

    // Тест для проверки удаления пользователя по username, в случае успеха статус код равен 200, возвращает json с username пользователя
    @Test
    @Order(3)
    public void testDeleteUserByUsernameSuccessfully() {
        String username = JsonPath.from(BODY).getString("username");
        Response response = user.deleteUser(username);

        String message = response.then().statusCode(200).extract().path("message");

        Assertions.assertEquals(username,message);
    }

}
