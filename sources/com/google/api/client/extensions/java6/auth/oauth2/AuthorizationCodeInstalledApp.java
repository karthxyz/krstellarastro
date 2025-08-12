package com.google.api.client.extensions.java6.auth.oauth2;

import com.google.api.client.auth.oauth2.AuthorizationCodeFlow;
import com.google.api.client.auth.oauth2.AuthorizationCodeRequestUrl;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.util.Preconditions;
import java.awt.Desktop;
import java.io.IOException;
import java.io.PrintStream;
import java.net.URI;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AuthorizationCodeInstalledApp {
    private static final Logger LOGGER = Logger.getLogger(AuthorizationCodeInstalledApp.class.getName());
    private final Browser browser;
    private final AuthorizationCodeFlow flow;
    private final VerificationCodeReceiver receiver;

    public interface Browser {
        void browse(String str);
    }

    public static class DefaultBrowser implements Browser {
        public void browse(String str) {
            AuthorizationCodeInstalledApp.browse(str);
        }
    }

    public AuthorizationCodeInstalledApp(AuthorizationCodeFlow authorizationCodeFlow, VerificationCodeReceiver verificationCodeReceiver) {
        this(authorizationCodeFlow, verificationCodeReceiver, new DefaultBrowser());
    }

    public static void browse(String str) {
        Preconditions.checkNotNull(str);
        PrintStream printStream = System.out;
        printStream.println("Please open the following address in your browser:");
        printStream.println("  " + str);
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();
                if (desktop.isSupported(Desktop.Action.BROWSE)) {
                    printStream.println("Attempting to open that address in the default browser now...");
                    desktop.browse(URI.create(str));
                }
            }
        } catch (IOException | InternalError e2) {
            LOGGER.log(Level.WARNING, "Unable to open browser", e2);
        }
    }

    public Credential authorize(String str) {
        try {
            Credential loadCredential = this.flow.loadCredential(str);
            if (loadCredential == null || (loadCredential.getRefreshToken() == null && loadCredential.getExpiresInSeconds() != null && loadCredential.getExpiresInSeconds().longValue() <= 60)) {
                String redirectUri = this.receiver.getRedirectUri();
                onAuthorization(this.flow.newAuthorizationUrl().setRedirectUri(redirectUri));
                return this.flow.createAndStoreCredential(this.flow.newTokenRequest(this.receiver.waitForCode()).setRedirectUri(redirectUri).execute(), str);
            }
            this.receiver.stop();
            return loadCredential;
        } finally {
            this.receiver.stop();
        }
    }

    public final AuthorizationCodeFlow getFlow() {
        return this.flow;
    }

    public final VerificationCodeReceiver getReceiver() {
        return this.receiver;
    }

    public void onAuthorization(AuthorizationCodeRequestUrl authorizationCodeRequestUrl) {
        String build = authorizationCodeRequestUrl.build();
        Preconditions.checkNotNull(build);
        this.browser.browse(build);
    }

    public AuthorizationCodeInstalledApp(AuthorizationCodeFlow authorizationCodeFlow, VerificationCodeReceiver verificationCodeReceiver, Browser browser2) {
        this.flow = (AuthorizationCodeFlow) Preconditions.checkNotNull(authorizationCodeFlow);
        this.receiver = (VerificationCodeReceiver) Preconditions.checkNotNull(verificationCodeReceiver);
        this.browser = browser2;
    }
}
