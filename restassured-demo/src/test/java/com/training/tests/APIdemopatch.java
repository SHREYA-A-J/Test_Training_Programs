package com.training.tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class APIdemopatch {

    @BeforeClass
    public void setup() {
        useRelaxedHTTPSValidation();
        baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void validateMethod() {
        given()
            .log().all()
        .when()
            .get("/posts/1")
        .then()
            .log().all()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", notNullValue())
            .header("Content-Type", containsString("application/json"))
            .header("Connection", containsString("keep-alive"));
    }

    @Test
    public void createPost_shouldReturn201() {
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
            .post("/posts")
        .then()
            .log().all()
            .statusCode(201)
            .body("title", equalTo("freshers api test"))
            .body("userId", equalTo(101));
    }

    @Test
    public void updatePost_shouldReturn200() {
        String patchPayload = """
            {
              "title": "updated title"
            }
            """;

        given()
            .header("Content-Type", "application/json; charset=UTF-8")
            .body(patchPayload)
            .log().all()
        .when()
            .patch("/posts/1")
        .then()
            .log().all()
            .statusCode(200)
            .body("title", equalTo("updated title"));
            // JSONPlaceholder does not guarantee "id" in PATCH response
    }
}
