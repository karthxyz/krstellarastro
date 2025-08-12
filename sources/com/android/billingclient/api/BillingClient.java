package com.android.billingclient.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class BillingClient {

    @Retention(RetentionPolicy.SOURCE)
    public @interface BillingResponseCode {
    }

    public static final class Builder {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ConnectionState {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FeatureType {
    }

    @zzk
    @Retention(RetentionPolicy.SOURCE)
    public @interface OnPurchasesUpdatedSubResponseCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProductType {
    }

    @Deprecated
    @Retention(RetentionPolicy.SOURCE)
    public @interface SkuType {
    }
}
