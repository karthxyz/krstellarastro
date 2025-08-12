package com.android.billingclient.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class BillingFlowParams {

    public static class Builder {
        private Builder() {
        }
    }

    public static final class ProductDetailsParams {

        public static class Builder {
            private Builder() {
                throw null;
            }
        }
    }

    public static class SubscriptionUpdateParams {

        public static class Builder {
            private Builder() {
            }
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface ReplacementMode {
        }

        private SubscriptionUpdateParams() {
        }
    }

    private BillingFlowParams() {
        throw null;
    }
}
