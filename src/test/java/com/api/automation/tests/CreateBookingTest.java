package com.api.automation.tests;

import com.api.automation.pojo.BookingData;
import com.api.automation.pojo.CreateBookingResponse;
import com.api.automation.utils.BookingDataProvider;
import com.api.automation.builders.RequestSpecBuilderUtil;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class CreateBookingTest {

    private RequestSpecification spec;
    private Map<String, Integer> bookingIdMap;

    @BeforeClass
    public void setup() {
        spec = RequestSpecBuilderUtil.getRequestSpec();
        bookingIdMap = new HashMap<>();
    }

    @Test(dataProvider = "bookingCreateUpdateData", dataProviderClass = BookingDataProvider.class)
    public void createBooking(BookingData createData, BookingData updateData) {

        CreateBookingResponse createResponse = given()
                .spec(spec)
                .body(createData)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("createBookingSchema.json"))
                .extract()
                .as(CreateBookingResponse.class);

        int bookingId = createResponse.getBookingid();
        bookingIdMap.put(createData.getFirstname(), bookingId);

        BookingData responseBooking = createResponse.getBooking();

        // Assertions
        Assert.assertEquals(responseBooking.getFirstname(), createData.getFirstname());
        Assert.assertEquals(responseBooking.getLastname(), createData.getLastname());
        Assert.assertEquals(responseBooking.getTotalprice(), createData.getTotalprice());
        Assert.assertEquals(responseBooking.isDepositpaid(), createData.isDepositpaid());
        Assert.assertEquals(responseBooking.getBookingdates().getCheckin(), createData.getBookingdates().getCheckin());
        Assert.assertEquals(responseBooking.getBookingdates().getCheckout(), createData.getBookingdates().getCheckout());
        Assert.assertEquals(responseBooking.getAdditionalneeds(), createData.getAdditionalneeds());
    }
}
