package ru.dypose.test.data;


import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.lessThan;

public class Main {
    private static RequestSpecification requestSpec;

    // Response спецификация
    private static ResponseSpecification responseSpec;

    @BeforeAll
    static void setUp() {
        // Создание Request спецификации
        requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://petstore.swagger.io/v2/")
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.ALL) // Логирование всего запроса
                .build();

        // Создание Response спецификации
        responseSpec = new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectStatusCode(200)
                .expectResponseTime(lessThan(5000L)).log(LogDetail.ALL)
                .build();
    }


    @Test
    public void test() {

        User user = RestAssured.given()
                .spec(requestSpec)
                .pathParam("user", "user1")
                .when()
                .get("/user/{user}")
                .then()
                .spec(responseSpec).extract().as(User.class);

    }
}
