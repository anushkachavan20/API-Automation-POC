package com.api.automation.tests;

import com.api.automation.pojo.BookingData;
import com.api.automation.pojo.CreateBookingResponse;
import com.api.automation.utils.BookingDataProvider;
import com.api.automation.builders.RequestSpecBuilderUtil;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteBookingTest {

    private RequestSpecification spec;

    @BeforeMethod
    public void setup() {
        spec = RequestSpecBuilderUtil.getRequestSpec();
    }

    @Test(dataProvider = "bookingCreateUpdateData",
            dataProviderClass = BookingDataProvider.class)
    public void deleteBookingTest(BookingData createData, BookingData updateData) {

        int bookingId =
                given()
                        .spec(spec)
                        .body(createData)
                        .post("/booking")
                        .as(CreateBookingResponse.class)
                        .getBookingid();

        given()
                .spec(spec)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);
    }
}
