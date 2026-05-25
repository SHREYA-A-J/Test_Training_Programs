package com.training.tests;
 
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
 
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
 
public class Apiitests {
 
    // REST base URL for demo purpose
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
 
    @BeforeClass
    public void setup() {
        // Base URI setup
        RestAssured.baseURI = BASE_URL;
 
        // Relax SSL validation to avoid PKIX errors
        RestAssured.useRelaxedHTTPSValidation();
 
        // Enable logging if validation fails
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
 
    @Test
    public void demo_GET() {
        System.out.println("===== GET Method Demo =====");
 
        Response response = RestAssured.get("/posts/1");
 
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Content Type: " + response.getContentType());
        System.out.println("Response JSON:\n" + response.asPrettyString());
 
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
    }
 
    @Test
    public void demo_POST() {
        System.out.println("===== POST Demo =====");
 
        String requestBody =
                "{\n" +
                "  \"title\": \"REST Assured Demo\",\n" +
                "  \"body\": \"Hello Freshers! This is POST request\",\n" +
                "  \"userId\": 101\n" +
                "}";
 
        Response response = RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)
                .when()
                    .post("/posts");
 
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response JSON:\n" + response.asPrettyString());
 
        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertEquals(response.jsonPath().getString("title"), "REST Assured Demo");
        Assert.assertEquals(response.jsonPath().getInt("userId"), 101);
    }
    @Test
    public void demo_PUT() {
        System.out.println("===== PUT Demo =====");
 
        String requestBody =
                "{\n" +
                "  \"id\": 1,\n" +
                "  \"title\": \"Updated Title\",\n" +
                "  \"body\": \"This is a PUT request demo\",\n" +
                "  \"userId\": 101\n" +
                "}";
 
        Response response = RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)
                .when()
                    .put("/posts/1");
 
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response JSON:\n" + response.asPrettyString());
 
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("title"), "Updated Title");
    }
 
    @Test
    public void demo_DELETE() {
        System.out.println("===== DELETE Demo =====");
 
        Response response = RestAssured
                .given()
                    .contentType(ContentType.JSON)
                .when()
                    .delete("/posts/1");
 
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response JSON:\n" + response.asPrettyString());
 
        // jsonplaceholder returns 200 for DELETE requests
        Assert.assertEquals(response.getStatusCode(), 200);
    }
 
}
 