package com.training.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class appitest {

    @BeforeClass
    public void setup() {
        baseURI = "https://restful-booker.herokuapp.com";
        useRelaxedHTTPSValidation(); // fixed method name
    }

    @Test
    public void createToken() {
        String body = """
            {
                "username": "admin",
                "password": "password123"
            }
            """;

        Response response = given()
                .header("Content-Type", "application/json")
                .body(body)
                .log().all()
            .when()
                .post("/auth")
            .then()
                .log().all()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getString("token"));
    }
}
