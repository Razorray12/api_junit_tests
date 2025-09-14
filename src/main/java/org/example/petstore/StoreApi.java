package org.example.petstore;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.example.BaseRequestSpecification;

/*
Класс содержащий описание методов из petstore api
Методы из раздела Store
 */
public class StoreApi {

    /*
    Используем базовую спецификацию для отправки запросов
     */
    RequestSpecification request = new BaseRequestSpecification().getSpecification();

    /*
    Метод отправляющий запрос на получение инвентаря
    https://petstore.swagger.io/#/store/getInventory
     */
    public Response getInventory() {
        return request.get("/v2/store/inventory");
    }

}
