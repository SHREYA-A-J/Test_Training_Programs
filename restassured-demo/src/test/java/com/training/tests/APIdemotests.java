package com.training.tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class APIdemotests {

    @Test
    public void validateMethod() {
        useRelaxedHTTPSValidation();
        baseURI = "https://jsonplaceholder.typicode.com";

        given()
            .log().all()
        .when()
            .get("/posts/1")
        .then()
            .log().all()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", notNullValue())
            .header("Content-Type", containsString("application/json"));
    }

    @Test
    public void createPost_shouldReturn201() {
        useRelaxedHTTPSValidation(); // important for SSL handshake
        baseURI = "https://jsonplaceholder.typicode.com";

        String payload = """
            {
              "title": "freshers api test",
              "body": "rest assured demo",
              "userId": 101
            }
            """;

        given()
            .header("Content-Type", "application/json; charset=UTF-8")
            .body(payload)
            .log().all()
        .when()
            .post("/posts") // corrected endpoint
        .then()
            .log().all()
            .statusCode(201)
            .body("title", equalTo("freshers api test"))
            .body("userId", equalTo(101));
    }
}
