package com.api.automation.utils;

public class ConfigReader {

    public static String getBaseUrl() {
        String env = System.getProperty("env", "qa");

        switch (env.toLowerCase()) {
            case "stage":
                return "https://reqres.in";
            case "qa":
            default:
                return "https://restful-booker.herokuapp.com";
        }
    }
}
