package com.ri.api.support;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.restassured.RestAssured;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Hooks {

    @Before
    public void setUp() {
        loadEnvironmentProperties();
        configureRestAssured();
    }

    @After
    public void tearDown() {
        TestContext.reset();
    }

    private void loadEnvironmentProperties() {
        String environment = System.getProperty("env", "dev");
        String propertiesFile = "/env/" + environment + ".properties";

        Properties properties = new Properties();
        try (InputStream inputStream = getClass().getResourceAsStream(propertiesFile)) {
            if (inputStream == null) {
                throw new RuntimeException("Properties file not found: " + propertiesFile);
            }
            properties.load(inputStream);

            // Set system properties for use throughout the framework
            properties.forEach((key, value) ->
                    System.setProperty(key.toString(), value.toString())
            );

        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties file: " + propertiesFile, e);
        }
    }

    private void configureRestAssured() {
        String baseUrl = System.getProperty("base.url");
        String basePath = System.getProperty("base.path", "");

        if (baseUrl == null) {
            throw new RuntimeException("base.url property is not set");
        }

        RestAssured.baseURI = baseUrl;
        if (!basePath.isEmpty()) {
            RestAssured.basePath = basePath;
        }
    }
}