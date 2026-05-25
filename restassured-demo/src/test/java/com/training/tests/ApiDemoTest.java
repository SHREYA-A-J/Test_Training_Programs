package com.training.tests;
 
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
 
import org.testng.annotations.Test;
 
public class ApiDemoTest {
 
    @Test
    public void validateMethod() {
 
        // Ignore SSL certificate issues (required in your environment)
        useRelaxedHTTPSValidation();
 
        // Base URI
        baseURI = "https://jsonplaceholder.typicode.com";
        
 
        given()
                .log().all()
        .when()
                .get("/posts/1")
        .then()
                .log().all()
                .statusCode(200)
 
                // Body validations
                .body("id", equalTo(1))
                .body("userId", notNullValue())
 
                // Header validations (VALID ones)
                .header("Content-Type", containsString("application/json"))
                .header("Connection", containsString("keep-alive"));
    }
}
 