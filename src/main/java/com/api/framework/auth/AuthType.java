package com.api.framework.auth;

/**
 * Enumeration of supported authentication types
 */
public enum AuthType {
    OAUTH2_PASSWORD_GRANT,
    OAUTH2_CLIENT_CREDENTIALS,
    BASIC_AUTH,
    API_KEY,
    BEARER_TOKEN,
    CUSTOM_HEADERS,
    NO_AUTH
}

