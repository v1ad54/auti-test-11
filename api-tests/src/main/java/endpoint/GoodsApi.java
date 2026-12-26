package endpoint;

import config.ApiConfig;
import config.ApiProperties;
import dto.GoodsDto;
import groovyjarjarpicocli.CommandLine;
import io.qameta.allure.Allure;
import io.qameta.allure.Link;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoodsApi {

    /**
     * Метод выполняет запрос /list и возвращает ответ
     * Возвращает первые 1000000 товаров
     * @return
     */
    @Step("Получить список товаров")
//    @Link(Urls.LIST)
    public static Response getList() {
        // Вместо анотации @Link, т.к. она требует константу на этапе компиляции,
        // а у нас константа создается во время выполнения и инициализируется из конфига
        Allure.link("Endpoint: GET /list", ApiProperties.apiConfig.url() + Urls.LIST);

        return RestApiBuilder.getBaseRS()
                .when()
                    .queryParam("page", 0)
                    .queryParam("size", 1000000)
                    .get(Urls.LIST)
                .then()
                .extract()
                    .response();
    }

    /**
     * Метод выполняет запрос /list и возвращает ответ
     * @return
     */
    @Step("Получить страницу номер {page} из {size} товаров")
    public static Response getList(int page, int size) {
        Allure.link("Endpoint: GET /list", ApiProperties.apiConfig.url() + Urls.LIST);

        return RestApiBuilder.getBaseRS()
                .when()
                .queryParam("page", page)
                .queryParam("size", size)
                .get(Urls.LIST)
                .then()
                .extract()
                .response();
    }


    /**
     * Метод создает товар - выполняет запрос /add и возвращает ответ
     * @param name  - наименование
     * @param price - цена
     * @return
     */
    @Step("Добавить товар '{name}' с ценой {price}")
    public static Response addGoods(String name, double price) {
        Allure.link("Endpoint: POST /add", ApiProperties.apiConfig.url() + Urls.ADD);

        return RestApiBuilder.getBaseRS()
                .when()
                    .contentType(ContentType.JSON)
                    .body(new GoodsDto(name, price))
                    .post(Urls.ADD)
                .then()
                .extract()
                    .response();
    }

    /**
     * Метод создает товар - выполняет запрос /add и возвращает ответ
     * @param goods - DTO структура товара
     * @return
     */
    @Step("Добавить товар '{goods.name}' с ценой {goods.price}")
    public static Response addGoods(GoodsDto goods) {
        Allure.link("Endpoint: POST /add", ApiProperties.apiConfig.url() + Urls.ADD);

        return RestApiBuilder.getBaseRS()
                .when()
                    .contentType(ContentType.JSON)
                    .body(goods)
                    .post(Urls.ADD)
                .then()
                .extract()
                    .response();
    }

    /**
     * Метод создает товар - выполняет запрос /add и возвращает ответ
     * Ручное создание контекста
     * @param name  - наименование
     * @param price - цена
     * @return
     */
    @Step("Добавить товар '{name}' с ценой {price}")
    public static Response addGoodsManual(String name, double price) {
        Allure.link("Endpoint: POST /add", ApiProperties.apiConfig.url() + Urls.ADD);

        return RestApiBuilder.getBaseRS()
                .when()
                    .contentType("application/json")
//                    .body("{\"name\": \"%s\", \"price\": %.2f}".formatted(name, price))
                    .body(String.format("{\"name\": \"%s\", \"price\": %.2f}",name, price))
                    .post(Urls.ADD)
                .then()
                .extract()
                    .response();
    }

    /**
     * Метод удаляет товар с id - - выполняет DELETE запрос и возвращает ответ
     * @param id
     * @return
     */
    @Step("Удалить товар с id = {id}")
    public static Response deleteGoods(int id){
        Allure.link("Endpoint: DELETE /{id}", ApiProperties.apiConfig.url() + "/%s".formatted(id));

        return RestApiBuilder.getBaseRS()
                .when()
                    .pathParam("id", id)
                    .delete(Urls.DELETE)
                .then()
                .extract()
                    .response();
    }

    /**
     * Метод запрашивает товар с id и возвращает ответ
     * @param id
     * @return
     */
    @Step("Получить товар с id = {id}")
    public static Response getGoods(int id) {
        Allure.link("Endpoint: GET /{id}", ApiProperties.apiConfig.url() + "/%d".formatted(id));

        return RestApiBuilder.getBaseRS()
                .when()
                    .pathParam("id", id)
                    .get(Urls.GET)
                .then()
                .extract()
                    .response();
    }

    /**
     * Метод обновляет товар с id и возвращает ответ
     * @param id
     * @param goods
     * @return
     */
    @Step("Обновить товар с id = {id} (новое наименование '{goods.name}', цена {goods.price})")
    public static Response patchGoods(int id, GoodsDto goods) {
        Allure.link("Endpoint: PATCH /{id}", ApiProperties.apiConfig.url() + "/%d".formatted(id));

        return RestApiBuilder.getBaseRS()
                .when()
                    .pathParam("id", id)
                    .contentType(ContentType.JSON)
                    .body(goods)
                    .patch(Urls.PATCH)
                .then()
                .extract()
                    .response();
    }

}
