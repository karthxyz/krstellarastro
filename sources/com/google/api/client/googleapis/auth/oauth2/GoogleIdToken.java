package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.openidconnect.IdToken;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.webtoken.JsonWebSignature;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Key;
import java.util.List;

@Beta
public class GoogleIdToken extends IdToken {

    @Beta
    public static class Payload extends IdToken.Payload {
        @Key("email")
        private String email;
        @Key("email_verified")
        private Object emailVerified;
        @Key("hd")
        private String hostedDomain;

        public String getEmail() {
            return this.email;
        }

        public Boolean getEmailVerified() {
            Object obj = this.emailVerified;
            if (obj == null) {
                return null;
            }
            return obj instanceof Boolean ? (Boolean) obj : Boolean.valueOf((String) obj);
        }

        public String getHostedDomain() {
            return this.hostedDomain;
        }

        @Deprecated
        public String getIssuee() {
            return getAuthorizedParty();
        }

        @Deprecated
        public String getUserId() {
            return getSubject();
        }

        public Payload setEmail(String str) {
            this.email = str;
            return this;
        }

        public Payload setEmailVerified(Boolean bool) {
            this.emailVerified = bool;
            return this;
        }

        public Payload setHostedDomain(String str) {
            this.hostedDomain = str;
            return this;
        }

        @Deprecated
        public Payload setIssuee(String str) {
            return setAuthorizedParty(str);
        }

        @Deprecated
        public Payload setUserId(String str) {
            return setSubject(str);
        }

        public Payload clone() {
            return (Payload) super.clone();
        }

        public Payload set(String str, Object obj) {
            return (Payload) super.set(str, obj);
        }

        public Payload setAccessTokenHash(String str) {
            return (Payload) super.setAccessTokenHash(str);
        }

        public Payload setAudience(Object obj) {
            return (Payload) super.setAudience(obj);
        }

        public Payload setAuthorizationTimeSeconds(Long l2) {
            return (Payload) super.setAuthorizationTimeSeconds(l2);
        }

        public Payload setAuthorizedParty(String str) {
            return (Payload) super.setAuthorizedParty(str);
        }

        public Payload setClassReference(String str) {
            return (Payload) super.setClassReference(str);
        }

        public Payload setExpirationTimeSeconds(Long l2) {
            return (Payload) super.setExpirationTimeSeconds(l2);
        }

        public Payload setIssuedAtTimeSeconds(Long l2) {
            return (Payload) super.setIssuedAtTimeSeconds(l2);
        }

        public Payload setIssuer(String str) {
            return (Payload) super.setIssuer(str);
        }

        public Payload setJwtId(String str) {
            return (Payload) super.setJwtId(str);
        }

        public Payload setMethodsReferences(List<String> list) {
            return (Payload) super.setMethodsReferences(list);
        }

        public Payload setNonce(String str) {
            return (Payload) super.setNonce(str);
        }

        public Payload setNotBeforeTimeSeconds(Long l2) {
            return (Payload) super.setNotBeforeTimeSeconds(l2);
        }

        public Payload setSubject(String str) {
            return (Payload) super.setSubject(str);
        }

        public Payload setType(String str) {
            return (Payload) super.setType(str);
        }
    }

    public GoogleIdToken(JsonWebSignature.Header header, Payload payload, byte[] bArr, byte[] bArr2) {
        super(header, payload, bArr, bArr2);
    }

    public static GoogleIdToken parse(JsonFactory jsonFactory, String str) {
        JsonWebSignature parse = JsonWebSignature.parser(jsonFactory).setPayloadClass(Payload.class).parse(str);
        return new GoogleIdToken(parse.getHeader(), (Payload) parse.getPayload(), parse.getSignatureBytes(), parse.getSignedContentBytes());
    }

    public boolean verify(GoogleIdTokenVerifier googleIdTokenVerifier) {
        return googleIdTokenVerifier.verify(this);
    }

    public Payload getPayload() {
        return (Payload) super.getPayload();
    }
}
