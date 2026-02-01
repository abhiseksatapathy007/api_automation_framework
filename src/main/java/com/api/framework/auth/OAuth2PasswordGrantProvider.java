package com.api.framework.auth;

import static io.restassured.RestAssured.given;

import io.restassured.specification.RequestSpecification;

/**
 * OAuth2 Password Grant authentication provider
 */
public class OAuth2PasswordGrantProvider implements AuthenticationProvider {
    private final String tokenUrl;
    private final String tokenUri;
    private final String clientId;
    private final String clientSecret;
    private final String username;
    private final String password;
    private String cachedToken;
    private long tokenExpiryTime;

    public OAuth2PasswordGrantProvider(String tokenUrl, String tokenUri, String clientId, 
                                      String clientSecret, String username, String password) {
        this.tokenUrl = tokenUrl;
        this.tokenUri = tokenUri;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.username = username;
        this.password = password;
    }

    @Override
    public RequestSpecification authenticate(RequestSpecification request) {
        String token = getToken();
        return request.header("Authorization", "Bearer " + token);
    }

    @Override
    public AuthType getAuthType() {
        return AuthType.OAUTH2_PASSWORD_GRANT;
    }

    /**
     * Fetches OAuth2 access token using password grant
     */
    private String getToken() {
        // Check if token is still valid (cache for 1 hour by default)
        if (cachedToken != null && System.currentTimeMillis() < tokenExpiryTime) {
            return cachedToken;
        }

        try {
            String token = given()
                .baseUri(tokenUrl)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .param("grant_type", "password")
                .param("client_id", clientId)
                .param("client_secret", clientSecret)
                .param("username", username)
                .param("password", password)
                .post(tokenUri)
                .then()
                .statusCode(200)
                .extract()
                .path("access_token");

            cachedToken = token;
            // Cache token for 1 hour (3600000 ms) - adjust based on actual token expiry
            tokenExpiryTime = System.currentTimeMillis() + 3600000;
            return token;
        } catch (Exception e) {
            throw new RuntimeException("Failed to obtain OAuth2 token: " + e.getMessage(), e);
        }
    }

    /**
     * Clears the cached token
     */
    public void clearToken() {
        cachedToken = null;
        tokenExpiryTime = 0;
    }
}

