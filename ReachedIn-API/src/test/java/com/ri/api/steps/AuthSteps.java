package com.ri.api.steps;

import com.ri.api.pom.api.AuthApi;
import com.ri.api.support.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static org.assertj.core.api.Assertions.assertThat;

public class AuthSteps {
    private TestContext context;
    private AuthApi authApi;
    private Response response;

    public AuthSteps() {
        this.context = TestContext.getInstance();
        this.authApi = new AuthApi();
    }

    @Given("I have valid login credentials")
    public void iHaveValidLoginCredentials() {
        context.setData("email", "reachedinad1@gmail.com");
        context.setData("password", "P1neapple@");
    }

    @Given("I have login credentials with missing password")
    public void iHaveLoginCredentialsWithMissingPassword() {
        context.setData("email", "reachedinad1@gmail.com");
        // Intentionally not setting password
    }

    @When("I submit login request")
    public void iSubmitLoginRequest() {
        String email = context.getStringData("email");
        String password = context.getStringData("password");
            response = authApi.login(email, password);
        context.setData("response", response);
    }

    @Then("I should receive a successful response with status code {int}")
    public void iShouldReceiveSuccessfulResponse(int expectedStatusCode) {
        assertThat(response.getStatusCode())
                .as("Response status code")
                .isEqualTo(expectedStatusCode);
    }

    @Then("I should receive an authentication token")
    public void iShouldReceiveAuthenticationToken() {
        String token = response.jsonPath().getString("token");
        assertThat(token)
                .as("Authentication token")
                .isNotNull()
                .isNotEmpty();
        context.setData("authToken", token);
    }

    @Then("I should receive an error response with status code {int}")
    public void iShouldReceiveErrorResponse(int expectedStatusCode) {
        assertThat(response.getStatusCode())
                .as("Error response status code")
                .isEqualTo(expectedStatusCode);
    }

    @Then("the error message should indicate {string}")
    public void theErrorMessageShouldIndicate(String expectedMessage) {
        String actualMessage = response.jsonPath().getString("errors.detail");
        assertThat(actualMessage)
                .as("Error message")
                .contains(expectedMessage);
    }
}
