package com.api.automation.tests;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import com.api.automation.builders.RequestSpecBuilderUtil;

public class BaseTest {

    @BeforeClass
    public void setup() {
        RestAssured.requestSpecification =
                RequestSpecBuilderUtil.getRequestSpec();
    }
}
