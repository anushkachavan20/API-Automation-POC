//package com.api.automation.utils;
//
//import static io.restassured.RestAssured.given;
//
//import io.restassured.response.Response;
//
//public class TokenManager {
//
//    private static String token;
//
//    public static String getToken() {
//        if (token == null) {
//            token = generateToken();
//        }
//        return token;
//    }
//
//    private static String generateToken() {
//        Response response =
//                given()
//                        .baseUri("http://restful-booker.herokuapp.com") // Add base URI
//                        .contentType("application/json")
//                        .body("{ \"username\": \"admin\", \"password\": \"password123\" }")
//                        .when()
//                        .post("/auth");
//
//        return response.then()
//                .statusCode(200)
//                .extract()
//                .path("token");
//    }
//}



package com.api.automation.utils;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class TokenManager {

    private static String token;
    private static long expiryTime; // epoch time in ms

    public static String getToken() {
        if (token == null || System.currentTimeMillis() >= expiryTime) {
            token = generateToken();
        }
        return token;
    }

    private static String generateToken() {
        Response response = given()
                .baseUri("http://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body("{\"username\": \"admin\", \"password\": \"password123\"}")
                .when()
                .post("/auth");

        response.then().statusCode(200);

        // Token expires in 1 minute in this API
        expiryTime = System.currentTimeMillis() + 60_000;

        return response.jsonPath().getString("token");
    }
}
