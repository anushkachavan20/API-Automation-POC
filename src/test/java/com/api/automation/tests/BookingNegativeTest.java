package com.api.automation.tests;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertTrue;

import io.restassured.response.Response;
import org.testng.annotations.Test;

public class BookingNegativeTest {

    private static final String BASE_URI = "https://restful-booker.herokuapp.com";

    // 1️⃣ Invalid Token → 403
    @Test
    public void createBookingWithInvalidToken_shouldReturn4xx() {

        String payload = """
            {
              "firstname": "John",
              "lastname": "Doe",
              "totalprice": 120,
              "depositpaid": true
            }
            """;

        Response response =
                given()
                        .baseUri(BASE_URI)
                        .contentType("application/json")
                        .header("Cookie", "token=invalid123")
                        .body(payload)
                        .when()
                        .post("/booking");

        int statusCode = response.getStatusCode();
        System.out.println("Invalid Token Status Code: " + statusCode);

        // ✅ STRICT 4xx validation
        assertTrue(statusCode >= 400 && statusCode < 500,
                "Expected 4xx error but got: " + statusCode);
    }

    // 2️⃣ Missing Required Fields → 400
    @Test
    public void createBookingWithMissingFields_shouldReturn4xx() {

        String payload = """
            {
              "firstname": "John"
            }
            """;

        Response response =
                given()
                        .baseUri(BASE_URI)
                        .contentType("application/json")
                        .body(payload)
                        .when()
                        .post("/booking");

        int statusCode = response.getStatusCode();
        System.out.println("Missing Fields Status Code: " + statusCode);

        assertTrue(statusCode >= 400 && statusCode < 500,
                "Expected 4xx error but got: " + statusCode);
    }

    // 3️⃣ Invalid JSON → 400
    @Test
    public void createBookingWithInvalidJson_shouldReturn4xx() {

        String invalidJson = "{ firstname: John }"; // ❌ invalid JSON

        Response response =
                given()
                        .baseUri(BASE_URI)
                        .contentType("application/json")
                        .body(invalidJson)
                        .when()
                        .post("/booking");

        int statusCode = response.getStatusCode();
        System.out.println("Invalid JSON Status Code: " + statusCode);

        assertTrue(statusCode >= 400 && statusCode < 500,
                "Expected 4xx error but got: " + statusCode);
    }
}
