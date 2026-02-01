package com.api.framework.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Sources;

/**
 * Environment configuration interface
 * Create a properties file (e.g., dev.properties) in src/main/resources
 * and configure the properties as needed
 */
@Sources({ "classpath:${env}.properties", "classpath:dev.properties" })
public interface Environment extends Config {

    // General Properties
    @Key("product.name")
    @DefaultValue("API Automation Framework")
    String productName();

    @Key("environment")
    @DefaultValue("dev")
    String environment();

    @Key("user.name")
    @DefaultValue("API Automation Team")
    String userName();

    @Key("base.url")
    String baseUrl();

    // Authentication Properties - OAuth2 Password Grant
    @Key("auth.type")
    @DefaultValue("NO_AUTH")
    String authType();

    @Key("oauth2.token.url")
    String oauth2TokenUrl();

    @Key("oauth2.token.uri")
    String oauth2TokenUri();

    @Key("oauth2.client.id")
    String oauth2ClientId();

    @Key("oauth2.client.secret")
    String oauth2ClientSecret();

    @Key("oauth2.username")
    String oauth2Username();

    @Key("oauth2.password")
    String oauth2Password();

    // Basic Auth
    @Key("basic.auth.username")
    String basicAuthUsername();

    @Key("basic.auth.password")
    String basicAuthPassword();

    // API Key
    @Key("api.key")
    String apiKey();

    @Key("api.key.header.name")
    @DefaultValue("X-API-Key")
    String apiKeyHeaderName();

    // Bearer Token
    @Key("bearer.token")
    String bearerToken();

    // Database (Optional)
    @Key("db.url")
    String dbUrl();

    @Key("db.username")
    String dbUsername();

    @Key("db.password")
    String dbPassword();

    // Slack Integration (Optional)
    @Key("slack.enabled")
    @DefaultValue("false")
    boolean enableSlackNotifications();

    @Key("slack.webhook.url")
    String slackWebhookUrl();

    @Key("slack.channel")
    @DefaultValue("automation")
    String slackChannel();
}

