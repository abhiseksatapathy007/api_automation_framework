package com.api.framework.auth;

import io.restassured.specification.RequestSpecification;

/**
 * No Authentication provider
 * Used when no authentication is required
 */
public class NoAuthProvider implements AuthenticationProvider {
    @Override
    public RequestSpecification authenticate(RequestSpecification request) {
        return request;
    }

    @Override
    public AuthType getAuthType() {
        return AuthType.NO_AUTH;
    }
}

