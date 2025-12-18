package com.api.automation.utils;

import com.api.automation.pojo.BookingData;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.IOException;

public class BookingDataProvider {

    @DataProvider(name = "bookingCreateUpdateData")
    public static Object[][] getBookingData() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File("src/test/java/com/api/automation/utils/bookingData.json"));

        Object[][] data = new Object[root.size()][2]; // [][0]=create, [][1]=update

        for (int i = 0; i < root.size(); i++) {
            BookingData create = mapper.treeToValue(root.get(i).get("create"), BookingData.class);
            BookingData update = mapper.treeToValue(root.get(i).get("update"), BookingData.class);
            data[i][0] = create;
            data[i][1] = update;
        }

        return data;
    }


}
