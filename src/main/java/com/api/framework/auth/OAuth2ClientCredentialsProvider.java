package com.api.framework.auth;

import static io.restassured.RestAssured.given;

import io.restassured.specification.RequestSpecification;

/**
 * OAuth2 Client Credentials authentication provider
 */
public class OAuth2ClientCredentialsProvider implements AuthenticationProvider {
    private final String tokenUrl;
    private final String tokenUri;
    private final String clientId;
    private final String clientSecret;
    private String cachedToken;
    private long tokenExpiryTime;

    public OAuth2ClientCredentialsProvider(String tokenUrl, String tokenUri, 
                                         String clientId, String clientSecret) {
        this.tokenUrl = tokenUrl;
        this.tokenUri = tokenUri;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    @Override
    public RequestSpecification authenticate(RequestSpecification request) {
        String token = getToken();
        return request.header("Authorization", "Bearer " + token);
    }

    @Override
    public AuthType getAuthType() {
        return AuthType.OAUTH2_CLIENT_CREDENTIALS;
    }

    /**
     * Fetches OAuth2 access token using client credentials grant
     */
    private String getToken() {
        // Check if token is still valid
        if (cachedToken != null && System.currentTimeMillis() < tokenExpiryTime) {
            return cachedToken;
        }

        try {
            String token = given()
                .baseUri(tokenUrl)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .param("grant_type", "client_credentials")
                .param("client_id", clientId)
                .param("client_secret", clientSecret)
                .post(tokenUri)
                .then()
                .statusCode(200)
                .extract()
                .path("access_token");

            cachedToken = token;
            // Cache token for 1 hour
            tokenExpiryTime = System.currentTimeMillis() + 3600000;
            return token;
        } catch (Exception e) {
            throw new RuntimeException("Failed to obtain OAuth2 client credentials token: " + e.getMessage(), e);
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

