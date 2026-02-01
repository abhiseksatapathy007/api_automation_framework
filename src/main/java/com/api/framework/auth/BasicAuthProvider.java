package com.api.framework.auth;

import io.restassured.specification.RequestSpecification;

/**
 * Basic Authentication provider
 */
public class BasicAuthProvider implements AuthenticationProvider {
    private final String username;
    private final String password;

    public BasicAuthProvider(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public RequestSpecification authenticate(RequestSpecification request) {
        return request.auth().basic(username, password);
    }

    @Override
    public AuthType getAuthType() {
        return AuthType.BASIC_AUTH;
    }
}

