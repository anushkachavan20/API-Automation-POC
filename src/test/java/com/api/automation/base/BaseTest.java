package com.api.automation.base;

import com.api.automation.builders.RequestSpecBuilderUtil;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected RequestSpecification spec;
    protected static Map<String, Integer> bookingIdMap = new HashMap<>();

    @BeforeClass
    public void setup() {
        spec = RequestSpecBuilderUtil.getRequestSpec();
    }
}
