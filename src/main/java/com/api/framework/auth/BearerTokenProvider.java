package com.api.framework.auth;

import io.restassured.specification.RequestSpecification;

/**
 * Bearer Token authentication provider
 */
public class BearerTokenProvider implements AuthenticationProvider {
    private final String token;

    public BearerTokenProvider(String token) {
        this.token = token;
    }

    @Override
    public RequestSpecification authenticate(RequestSpecification request) {
        return request.header("Authorization", "Bearer " + token);
    }

    @Override
    public AuthType getAuthType() {
        return AuthType.BEARER_TOKEN;
    }
}

