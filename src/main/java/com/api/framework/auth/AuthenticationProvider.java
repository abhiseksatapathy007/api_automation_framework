package com.api.framework.auth;

import io.restassured.specification.RequestSpecification;

/**
 * Interface for authentication providers
 */
public interface AuthenticationProvider {
    /**
     * Applies authentication to the request specification
     * 
     * @param request The request specification to authenticate
     * @return The authenticated request specification
     */
    RequestSpecification authenticate(RequestSpecification request);
    
    /**
     * Gets the authentication type
     * 
     * @return The authentication type
     */
    AuthType getAuthType();
}

