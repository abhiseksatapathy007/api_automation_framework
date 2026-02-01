package com.api.framework.examples;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.api.framework.auth.AuthType;
import com.api.framework.auth.AuthenticationManager;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

/**
 * Examples demonstrating different authentication types
 */
public class AuthenticationExamples {

    @Test
    public void exampleOAuth2PasswordGrant() {
        Map<String, String> config = new HashMap<>();
        config.put("tokenUrl", "https://auth.example.com");
        config.put("tokenUri", "/oauth/token");
        config.put("clientId", "your_client_id");
        config.put("clientSecret", "your_client_secret");
        config.put("username", "your_username");
        config.put("password", "your_password");

        AuthenticationManager authManager = AuthenticationManager.create(
            AuthType.OAUTH2_PASSWORD_GRANT, config);

        RequestSpecification request = RestAssured.given();
        request = authManager.authenticate(request);
        // Use request for API calls
    }

    @Test
    public void exampleOAuth2ClientCredentials() {
        Map<String, String> config = new HashMap<>();
        config.put("tokenUrl", "https://auth.example.com");
        config.put("tokenUri", "/oauth/token");
        config.put("clientId", "your_client_id");
        config.put("clientSecret", "your_client_secret");

        AuthenticationManager authManager = AuthenticationManager.create(
            AuthType.OAUTH2_CLIENT_CREDENTIALS, config);

        RequestSpecification request = RestAssured.given();
        request = authManager.authenticate(request);
    }

    @Test
    public void exampleBasicAuth() {
        Map<String, String> config = new HashMap<>();
        config.put("username", "your_username");
        config.put("password", "your_password");

        AuthenticationManager authManager = AuthenticationManager.create(
            AuthType.BASIC_AUTH, config);

        RequestSpecification request = RestAssured.given();
        request = authManager.authenticate(request);
    }

    @Test
    public void exampleApiKeyInHeader() {
        Map<String, String> config = new HashMap<>();
        config.put("apiKey", "your_api_key");
        config.put("headerName", "X-API-Key");

        AuthenticationManager authManager = AuthenticationManager.create(
            AuthType.API_KEY, config);

        RequestSpecification request = RestAssured.given();
        request = authManager.authenticate(request);
    }

    @Test
    public void exampleApiKeyInQueryParam() {
        Map<String, String> config = new HashMap<>();
        config.put("apiKey", "your_api_key");
        config.put("queryParamName", "api_key");

        AuthenticationManager authManager = AuthenticationManager.create(
            AuthType.API_KEY, config);

        RequestSpecification request = RestAssured.given();
        request = authManager.authenticate(request);
    }

    @Test
    public void exampleBearerToken() {
        Map<String, String> config = new HashMap<>();
        config.put("token", "your_bearer_token");

        AuthenticationManager authManager = AuthenticationManager.create(
            AuthType.BEARER_TOKEN, config);

        RequestSpecification request = RestAssured.given();
        request = authManager.authenticate(request);
    }

    @Test
    public void exampleCustomHeaders() {
        Map<String, String> config = new HashMap<>();
        config.put("Authorization", "Custom token123");
        config.put("X-Custom-Header", "custom-value");

        AuthenticationManager authManager = AuthenticationManager.create(
            AuthType.CUSTOM_HEADERS, config);

        RequestSpecification request = RestAssured.given();
        request = authManager.authenticate(request);
    }

    @Test
    public void exampleNoAuth() {
        Map<String, String> config = new HashMap<>();
        AuthenticationManager authManager = AuthenticationManager.create(
            AuthType.NO_AUTH, config);

        RequestSpecification request = RestAssured.given();
        request = authManager.authenticate(request);
    }
}

