package com.api.framework.auth;

import io.restassured.specification.RequestSpecification;

/**
 * API Key authentication provider
 * Supports both header and query parameter placement
 */
public class ApiKeyProvider implements AuthenticationProvider {
    private final String apiKey;
    private final String headerName;
    private final String queryParamName;
    private final boolean useHeader;

    /**
     * Constructor for API Key in header
     * 
     * @param apiKey The API key value
     * @param headerName The header name (e.g., "X-API-Key", "apikey")
     */
    public ApiKeyProvider(String apiKey, String headerName) {
        this.apiKey = apiKey;
        this.headerName = headerName;
        this.queryParamName = null;
        this.useHeader = true;
    }

    /**
     * Constructor for API Key in query parameter
     * 
     * @param apiKey The API key value
     * @param queryParamName The query parameter name (e.g., "api_key", "key")
     */
    public ApiKeyProvider(String apiKey, String queryParamName, boolean useQueryParam) {
        this.apiKey = apiKey;
        this.headerName = null;
        this.queryParamName = queryParamName;
        this.useHeader = false;
    }

    @Override
    public RequestSpecification authenticate(RequestSpecification request) {
        if (useHeader) {
            return request.header(headerName, apiKey);
        } else {
            return request.queryParam(queryParamName, apiKey);
        }
    }

    @Override
    public AuthType getAuthType() {
        return AuthType.API_KEY;
    }
}

