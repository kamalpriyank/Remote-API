package com.ri.api.support;

import io.restassured.specification.RequestSpecification;
import io.restassured.RestAssured;

import java.util.HashMap;
import java.util.Map;

public class TestContext {
    private static final ThreadLocal<TestContext> context = new ThreadLocal<>();
    private RequestSpecification requestSpec;
    private Map<String, Object> scenarioData;

    private TestContext() {
        this.scenarioData = new HashMap<>();
    }

    public static TestContext getInstance() {
        if (context.get() == null) {
            context.set(new TestContext());
        }
        return context.get();
    }

    public static void reset() {
        if (context.get() != null) {
            context.get().scenarioData.clear();
            context.remove();
        }
    }

    public RequestSpecification getRequestSpecification() {
        if (requestSpec == null) {
            requestSpec = RestAssured.given()
                    .contentType("application/json")
                    .accept("application/json");
        }
        return requestSpec;
    }

    public void setRequestSpecification(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    public void setData(String key, Object value) {
        scenarioData.put(key, value);
    }

    public Object getData(String key) {
        return scenarioData.get(key);
    }

    public String getStringData(String key) {
        return (String) scenarioData.get(key);
    }
}
