package com.training.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;  // <-- Correct Response class
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SimpleDemoBestTest {
    private static final String BASE_URL = "http://jsonplaceholder.typicode.com";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    public void demo_GET() {
        System.out.println("==== GET Method Demo ====");

        Response response = RestAssured.get("/posts/1");  // RestAssured returns io.restassured.response.Response

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Content Type: " + response.getContentType());
        System.out.println("Response JSON: \n" + response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
    }
}
