package com.api.automation.tests;

import com.api.automation.pojo.BookingData;
import com.api.automation.pojo.CreateBookingResponse;
import com.api.automation.utils.BookingDataProvider;
import com.api.automation.builders.RequestSpecBuilderUtil;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UpdateBookingTest {

    private RequestSpecification spec;

    @BeforeMethod
    public void setup() {
        spec = RequestSpecBuilderUtil.getRequestSpec();
    }

    @Test(dataProvider = "bookingCreateUpdateData",
            dataProviderClass = BookingDataProvider.class)
    public void updateBookingTest(BookingData createData, BookingData updateData) {

        int bookingId =
                given()
                        .spec(spec)
                        .body(createData)
                        .post("/booking")
                        .as(CreateBookingResponse.class)
                        .getBookingid();

        BookingData updatedBooking =
                given()
                        .spec(spec)
                        .body(updateData) // serialization
                        .when()
                        .put("/booking/" + bookingId)
                        .then()
                        .statusCode(200)
                        .body(matchesJsonSchemaInClasspath("updateBookingSchema.json"))
                        .extract()
                        .as(BookingData.class); // deserialization

        Assert.assertEquals(updatedBooking.getFirstname(), updateData.getFirstname());
    }
}
