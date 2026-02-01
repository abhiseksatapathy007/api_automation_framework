package com.api.framework.auth;

import java.util.HashMap;
import java.util.Map;

import io.restassured.specification.RequestSpecification;

/**
 * Manager class for handling different authentication types
 */
public class AuthenticationManager {
    private AuthenticationProvider authProvider;

    /**
     * Creates an authentication provider based on the specified type
     * 
     * @param authType The type of authentication
     * @param config Configuration map containing required parameters
     * @return AuthenticationManager instance
     */
    public static AuthenticationManager create(AuthType authType, Map<String, String> config) {
        AuthenticationManager manager = new AuthenticationManager();
        manager.authProvider = createProvider(authType, config);
        return manager;
    }

    /**
     * Sets a custom authentication provider
     * 
     * @param provider The authentication provider
     * @return AuthenticationManager instance
     */
    public AuthenticationManager setProvider(AuthenticationProvider provider) {
        this.authProvider = provider;
        return this;
    }

    /**
     * Applies authentication to the request specification
     * 
     * @param request The request specification
     * @return Authenticated request specification
     */
    public RequestSpecification authenticate(RequestSpecification request) {
        if (authProvider == null) {
            throw new IllegalStateException("Authentication provider not set");
        }
        return authProvider.authenticate(request);
    }

    /**
     * Gets the current authentication provider
     * 
     * @return The authentication provider
     */
    public AuthenticationProvider getProvider() {
        return authProvider;
    }

    /**
     * Factory method to create authentication providers
     */
    private static AuthenticationProvider createProvider(AuthType authType, Map<String, String> config) {
        switch (authType) {
            case OAUTH2_PASSWORD_GRANT:
                return new OAuth2PasswordGrantProvider(
                    config.get("tokenUrl"),
                    config.get("tokenUri"),
                    config.get("clientId"),
                    config.get("clientSecret"),
                    config.get("username"),
                    config.get("password")
                );

            case OAUTH2_CLIENT_CREDENTIALS:
                return new OAuth2ClientCredentialsProvider(
                    config.get("tokenUrl"),
                    config.get("tokenUri"),
                    config.get("clientId"),
                    config.get("clientSecret")
                );

            case BASIC_AUTH:
                return new BasicAuthProvider(
                    config.get("username"),
                    config.get("password")
                );

            case API_KEY:
                String apiKey = config.get("apiKey");
                if (config.containsKey("headerName")) {
                    return new ApiKeyProvider(apiKey, config.get("headerName"));
                } else if (config.containsKey("queryParamName")) {
                    return new ApiKeyProvider(apiKey, config.get("queryParamName"), true);
                } else {
                    throw new IllegalArgumentException("API Key requires either 'headerName' or 'queryParamName'");
                }

            case BEARER_TOKEN:
                return new BearerTokenProvider(config.get("token"));

            case CUSTOM_HEADERS:
                Map<String, String> headers = new HashMap<>();
                for (Map.Entry<String, String> entry : config.entrySet()) {
                    if (!entry.getKey().equals("type")) {
                        headers.put(entry.getKey(), entry.getValue());
                    }
                }
                return new CustomHeadersProvider(headers);

            case NO_AUTH:
                return new NoAuthProvider();

            default:
                throw new IllegalArgumentException("Unsupported authentication type: " + authType);
        }
    }
}

