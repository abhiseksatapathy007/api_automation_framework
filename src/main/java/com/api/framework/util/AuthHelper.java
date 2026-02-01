package com.api.framework.util;

import java.util.HashMap;
import java.util.Map;

import org.aeonbits.owner.ConfigFactory;

import com.api.framework.auth.AuthType;
import com.api.framework.auth.AuthenticationManager;
import com.api.framework.config.Environment;

import io.restassured.specification.RequestSpecification;

/**
 * Helper class for authentication setup
 */
public class AuthHelper {
    private Environment env;
    private AuthenticationManager authManager;

    public AuthHelper() {
        this.env = ConfigFactory.create(Environment.class);
        this.authManager = createAuthManager();
    }

    public AuthHelper(Environment environment) {
        this.env = environment;
        this.authManager = createAuthManager();
    }

    /**
     * Creates authentication manager based on configuration
     */
    private AuthenticationManager createAuthManager() {
        String authTypeStr = env.authType();
        AuthType authType;

        try {
            authType = AuthType.valueOf(authTypeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            authType = AuthType.NO_AUTH;
        }

        Map<String, String> config = new HashMap<>();

        switch (authType) {
            case OAUTH2_PASSWORD_GRANT:
                config.put("tokenUrl", env.oauth2TokenUrl());
                config.put("tokenUri", env.oauth2TokenUri());
                config.put("clientId", env.oauth2ClientId());
                config.put("clientSecret", env.oauth2ClientSecret());
                config.put("username", env.oauth2Username());
                config.put("password", env.oauth2Password());
                break;

            case OAUTH2_CLIENT_CREDENTIALS:
                config.put("tokenUrl", env.oauth2TokenUrl());
                config.put("tokenUri", env.oauth2TokenUri());
                config.put("clientId", env.oauth2ClientId());
                config.put("clientSecret", env.oauth2ClientSecret());
                break;

            case BASIC_AUTH:
                config.put("username", env.basicAuthUsername());
                config.put("password", env.basicAuthPassword());
                break;

            case API_KEY:
                config.put("apiKey", env.apiKey());
                config.put("headerName", env.apiKeyHeaderName());
                break;

            case BEARER_TOKEN:
                config.put("token", env.bearerToken());
                break;

            case NO_AUTH:
            default:
                authType = AuthType.NO_AUTH;
                break;
        }

        return AuthenticationManager.create(authType, config);
    }

    /**
     * Applies authentication to the request specification
     * 
     * @param request The request specification
     * @return Authenticated request specification
     */
    public RequestSpecification authenticate(RequestSpecification request) {
        return authManager.authenticate(request);
    }

    /**
     * Gets the authentication manager
     * 
     * @return AuthenticationManager instance
     */
    public AuthenticationManager getAuthManager() {
        return authManager;
    }
}

