package com.google.api.client.auth.openidconnect;

import com.google.api.client.util.Beta;
import com.google.api.client.util.Clock;
import com.google.api.client.util.Preconditions;
import java.util.Collection;
import java.util.Collections;

@Beta
public class IdTokenVerifier {
    public static final long DEFAULT_TIME_SKEW_SECONDS = 300;
    private final long acceptableTimeSkewSeconds;
    private final Collection<String> audience;
    private final Clock clock;
    private final Collection<String> issuers;

    @Beta
    public static class Builder {
        long acceptableTimeSkewSeconds = 300;
        Collection<String> audience;
        Clock clock = Clock.SYSTEM;
        Collection<String> issuers;

        public IdTokenVerifier build() {
            return new IdTokenVerifier(this);
        }

        public final long getAcceptableTimeSkewSeconds() {
            return this.acceptableTimeSkewSeconds;
        }

        public final Collection<String> getAudience() {
            return this.audience;
        }

        public final Clock getClock() {
            return this.clock;
        }

        public final String getIssuer() {
            Collection<String> collection = this.issuers;
            if (collection == null) {
                return null;
            }
            return collection.iterator().next();
        }

        public final Collection<String> getIssuers() {
            return this.issuers;
        }

        public Builder setAcceptableTimeSkewSeconds(long j2) {
            Preconditions.checkArgument(j2 >= 0);
            this.acceptableTimeSkewSeconds = j2;
            return this;
        }

        public Builder setAudience(Collection<String> collection) {
            this.audience = collection;
            return this;
        }

        public Builder setClock(Clock clock2) {
            this.clock = (Clock) Preconditions.checkNotNull(clock2);
            return this;
        }

        public Builder setIssuer(String str) {
            return setIssuers(str == null ? null : Collections.singleton(str));
        }

        public Builder setIssuers(Collection<String> collection) {
            Preconditions.checkArgument(collection == null || !collection.isEmpty(), "Issuers must not be empty");
            this.issuers = collection;
            return this;
        }
    }

    public IdTokenVerifier() {
        this(new Builder());
    }

    public final long getAcceptableTimeSkewSeconds() {
        return this.acceptableTimeSkewSeconds;
    }

    public final Collection<String> getAudience() {
        return this.audience;
    }

    public final Clock getClock() {
        return this.clock;
    }

    public final String getIssuer() {
        Collection<String> collection = this.issuers;
        if (collection == null) {
            return null;
        }
        return collection.iterator().next();
    }

    public final Collection<String> getIssuers() {
        return this.issuers;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r4.audience;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean verify(com.google.api.client.auth.openidconnect.IdToken r5) {
        /*
            r4 = this;
            java.util.Collection<java.lang.String> r0 = r4.issuers
            if (r0 == 0) goto L_0x000a
            boolean r0 = r5.verifyIssuer((java.util.Collection<java.lang.String>) r0)
            if (r0 == 0) goto L_0x0024
        L_0x000a:
            java.util.Collection<java.lang.String> r0 = r4.audience
            if (r0 == 0) goto L_0x0014
            boolean r0 = r5.verifyAudience(r0)
            if (r0 == 0) goto L_0x0024
        L_0x0014:
            com.google.api.client.util.Clock r0 = r4.clock
            long r0 = r0.currentTimeMillis()
            long r2 = r4.acceptableTimeSkewSeconds
            boolean r5 = r5.verifyTime(r0, r2)
            if (r5 == 0) goto L_0x0024
            r5 = 1
            goto L_0x0025
        L_0x0024:
            r5 = 0
        L_0x0025:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.auth.openidconnect.IdTokenVerifier.verify(com.google.api.client.auth.openidconnect.IdToken):boolean");
    }

    public IdTokenVerifier(Builder builder) {
        this.clock = builder.clock;
        this.acceptableTimeSkewSeconds = builder.acceptableTimeSkewSeconds;
        Collection<String> collection = builder.issuers;
        Collection<String> collection2 = null;
        this.issuers = collection == null ? null : Collections.unmodifiableCollection(collection);
        Collection<String> collection3 = builder.audience;
        this.audience = collection3 != null ? Collections.unmodifiableCollection(collection3) : collection2;
    }
}
