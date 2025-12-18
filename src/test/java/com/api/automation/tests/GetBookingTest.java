package com.api.automation.tests;

import com.api.automation.pojo.BookingData;
import com.api.automation.pojo.CreateBookingResponse;
import com.api.automation.builders.RequestSpecBuilderUtil;
import com.api.automation.utils.BookingDataProvider;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class GetBookingTest {

    private RequestSpecification spec;

    @BeforeMethod
    public void setup() {
        spec = RequestSpecBuilderUtil.getRequestSpec();
    }

    @Test(
            dataProvider = "bookingCreateUpdateData",
            dataProviderClass = BookingDataProvider.class
    )
    public void getBookingTest(BookingData createData, BookingData updateData) {

        // 🔹 STEP 1: CREATE (prerequisite)
        CreateBookingResponse createResponse =
                given()
                        .spec(spec)
                        .body(createData)              // ✅ Serialization
                        .when()
                        .post("/booking")
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreateBookingResponse.class); // ✅ Deserialization

        int bookingId = createResponse.getBookingid();

        // 🔹 STEP 2: GET + schema + deserialization
        BookingData responseBooking =
                given()
                        .spec(spec)
                        .when()
                        .get("/booking/" + bookingId)
                        .then()
                        .statusCode(200)
                        .body(matchesJsonSchemaInClasspath("getBookingSchema.json"))
                        .extract()
                        .as(BookingData.class);   // ✅ Deserialization

        // 🔹 STEP 3: Assertions
        Assert.assertEquals(responseBooking.getFirstname(), createData.getFirstname());
        Assert.assertEquals(responseBooking.getLastname(), createData.getLastname());
        Assert.assertEquals(responseBooking.getTotalprice(), createData.getTotalprice());
        Assert.assertEquals(responseBooking.isDepositpaid(), createData.isDepositpaid());
    }
}
