package com.api.framework.auth;

import java.util.Map;

import io.restassured.specification.RequestSpecification;

/**
 * Custom Headers authentication provider
 * Allows setting custom headers for authentication
 */
public class CustomHeadersProvider implements AuthenticationProvider {
    private final Map<String, String> headers;

    public CustomHeadersProvider(Map<String, String> headers) {
        this.headers = headers;
    }

    @Override
    public RequestSpecification authenticate(RequestSpecification request) {
        RequestSpecification authenticatedRequest = request;
        for (Map.Entry<String, String> header : headers.entrySet()) {
            authenticatedRequest = authenticatedRequest.header(header.getKey(), header.getValue());
        }
        return authenticatedRequest;
    }

    @Override
    public AuthType getAuthType() {
        return AuthType.CUSTOM_HEADERS;
    }
}

