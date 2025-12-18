package com.api.automation.tests;

import static io.restassured.RestAssured.given;

import com.api.automation.builders.RequestSpecBuilderUtil;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class AuthTest {

    @Test
    public void verifyAuthorizedRequest() {
        // Get the reusable RequestSpecification with token attached
        RequestSpecification spec = RequestSpecBuilderUtil.getRequestSpec();

        // Send GET request and capture the response
        Response response =
                given()
                        .spec(spec)
                        .when()
                        .get("/booking");

        // Verify status code
        response.then().statusCode(200);

        // Print only the status code
        System.out.println("Response Status Code: " + response.getStatusCode());
    }
}
