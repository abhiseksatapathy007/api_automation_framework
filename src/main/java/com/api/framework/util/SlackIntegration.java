package com.api.framework.util;

import java.io.IOException;

import com.github.seratch.jslack.Slack;
import com.github.seratch.jslack.api.webhook.Payload;

/**
 * Slack integration utility for test notifications
 */
public class SlackIntegration {
    private String slackWebHook;
    private String channelName;

    public SlackIntegration() {
        // Default constructor - webhook and channel should be set via setters or config
    }

    public SlackIntegration(String webhookUrl, String channel) {
        this.slackWebHook = webhookUrl;
        this.channelName = channel;
    }

    public void setWebhookUrl(String webhookUrl) {
        this.slackWebHook = webhookUrl;
    }

    public void setChannel(String channel) {
        this.channelName = channel;
    }

    public void sendMessagetoSlack(String message) throws IOException {
        if (slackWebHook == null || slackWebHook.isEmpty()) {
            System.out.println("Slack webhook URL not configured. Skipping notification.");
            return;
        }
        @SuppressWarnings("deprecation")
        Payload payload = Payload.builder().channel(channelName).text(message).build();
        Slack.getInstance().send(slackWebHook, payload);
    }

    public String SlackMessagetosend(int totaltest, int passed, int failed, int skipped) {
        String message = "API Automation Results \n" + "============================= \n"
                + "Please find below the automation execution result:\n" + "Total TestCases: " + totaltest + "\n"
                + "Passed: " + passed + "\n" + "Failed: " + failed + "\n" + "Skipped: " + skipped + "\n";
        return message;
    }
}

