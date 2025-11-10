package com.ri.api.pom.api;

import com.ri.api.support.TestContext;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class AuthApi {
    private TestContext context;

    public AuthApi() {
        this.context = TestContext.getInstance();
    }

    public Response login(String email, String password) {
        Map<String, String> loginData = new HashMap<>();
        loginData.put("email", email);
        loginData.put("password", password);

        return context.getRequestSpecification()
                .body(loginData)
                .when()
                .post("/auth/login");
    }
}
