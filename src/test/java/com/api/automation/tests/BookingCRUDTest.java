
package com.api.automation.tests;

import com.api.automation.pojo.BookingData;
import com.api.automation.pojo.CreateBookingResponse;
import com.api.automation.utils.BookingDataProvider;
import com.api.automation.builders.RequestSpecBuilderUtil;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class BookingCRUDTest {

    private RequestSpecification spec;
    private Map<String, Integer> bookingIdMap;

    @BeforeClass
    public void setup() {
        spec = RequestSpecBuilderUtil.getRequestSpec();
        bookingIdMap = new HashMap<>();
    }

    // ------------------ CREATE ------------------
    @Test(dataProvider = "bookingCreateUpdateData", dataProviderClass = BookingDataProvider.class)
    public void createBooking(BookingData createData, BookingData updateData) {

        Response response = given()
                .spec(spec)
                .body(createData)                 // Serialization
                .when()
                .post("/booking");

        response.then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("createBookingSchema.json"));

        // ✅ Deserialize full response
        CreateBookingResponse createResponse =
                response.as(CreateBookingResponse.class);

        int bookingId = createResponse.getBookingid();
        bookingIdMap.put(createData.getFirstname(), bookingId);

        BookingData responseBooking = createResponse.getBooking();

        // Assertions
        Assert.assertEquals(responseBooking.getFirstname(), createData.getFirstname());
        Assert.assertEquals(responseBooking.getLastname(), createData.getLastname());
        Assert.assertEquals(responseBooking.getTotalprice(), createData.getTotalprice());
        Assert.assertEquals(responseBooking.isDepositpaid(), createData.isDepositpaid());
        Assert.assertEquals(
                responseBooking.getBookingdates().getCheckin(),
                createData.getBookingdates().getCheckin()
        );
        Assert.assertEquals(
                responseBooking.getBookingdates().getCheckout(),
                createData.getBookingdates().getCheckout()
        );
        Assert.assertEquals(responseBooking.getAdditionalneeds(), createData.getAdditionalneeds());
    }

    // ------------------ GET ------------------
    @Test(dataProvider = "bookingCreateUpdateData",
            dataProviderClass = BookingDataProvider.class,
            dependsOnMethods = "createBooking")
    public void getBooking(BookingData createData, BookingData updateData) {

        int bookingId = bookingIdMap.get(createData.getFirstname());

        BookingData responseBooking = given()
                .spec(spec)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("getBookingSchema.json"))
                .extract()
                .as(BookingData.class);        // Deserialization

        Assert.assertEquals(responseBooking.getFirstname(), createData.getFirstname());
    }

    // ------------------ UPDATE ------------------
    @Test(dataProvider = "bookingCreateUpdateData",
            dataProviderClass = BookingDataProvider.class,
            dependsOnMethods = "getBooking")
    public void updateBooking(BookingData createData, BookingData updateData) {

        int bookingId = bookingIdMap.get(createData.getFirstname());

        BookingData responseBooking = given()
                .spec(spec)
                .body(updateData)              // Serialization
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("updateBookingSchema.json"))
                .extract()
                .as(BookingData.class);        // Deserialization

        Assert.assertEquals(responseBooking.getFirstname(), updateData.getFirstname());
    }

    // ------------------ DELETE ------------------
    @Test(dataProvider = "bookingCreateUpdateData",
            dataProviderClass = BookingDataProvider.class,
            dependsOnMethods = "updateBooking")
    public void deleteBooking(BookingData createData, BookingData updateData) {

        int bookingId = bookingIdMap.get(createData.getFirstname());

        given()
                .spec(spec)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);
    }
}
