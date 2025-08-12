package com.google.api.client.extensions.java6.auth.oauth2;

public interface VerificationCodeReceiver {
    String getRedirectUri();

    void stop();

    String waitForCode();
}
