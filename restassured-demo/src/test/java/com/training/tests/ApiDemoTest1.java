package com.training.tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
 
public class ApiDemoTest1 {
 
    @Test
    public void ValidateStatusCode200() {
 
        baseURI = "https://jsonplaceholder.typicode.com";
 
        given()
        .relaxedHTTPSValidation()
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
    public void ValidateCreatePost() {
 
        baseURI = "https://jsonplaceholder.typicode.com";
 
        String requestBody = "{\n" +
                "  \"title\": \"foo\",\n" +
                "  \"body\": \"bar\",\n" +
                "  \"userId\": 1\n" +
                "}";
 
        given()
            .relaxedHTTPSValidation()
            .header("Content-Type", "application/json")
            .body(requestBody)
            .log().all()
        .when()
            .post("/posts")
        .then()
            .log().all()
            .statusCode(201)
            .body("title", equalTo("foo"))
            .body("body", equalTo("bar"))
            .body("userId", equalTo(1));
    }
}