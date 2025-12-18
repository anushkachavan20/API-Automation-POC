package com.api.automation.utils;

import io.qameta.allure.Allure;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class AllureLoggerFilter implements Filter {

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        long startTime = System.currentTimeMillis();

        // Proceed with request
        Response response = ctx.next(requestSpec, responseSpec);

        long responseTime = System.currentTimeMillis() - startTime;

        // Attach request to Allure
        Allure.addAttachment(
                "Request",
                requestSpec.getMethod() + " " + requestSpec.getURI() + "\n" +
                        (requestSpec.getBody() != null ? requestSpec.getBody() : "")
        );

        // Attach response to Allure
        Allure.addAttachment(
                "Response",
                response.getStatusLine() + "\n" + response.getBody().asPrettyString()
        );

        // Attach response time to Allure
        Allure.addAttachment("Response Time", responseTime + " ms");

        // Also print to console (optional)
        System.out.println(requestSpec.getMethod() + " " + requestSpec.getURI() +
                " | Response time: " + responseTime + " ms");

        return response;
    }
}
