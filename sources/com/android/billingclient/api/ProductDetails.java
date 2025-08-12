package com.android.billingclient.api;

import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class ProductDetails {

    @zzj
    public static final class InstallmentPlanDetails {
    }

    public static final class OneTimePurchaseOfferDetails {

        @zzl
        public static final class DiscountDisplayInfo {

            @zzl
            public static final class DiscountAmount {
            }
        }

        @zzl
        public static final class LimitedQuantityInfo {
        }

        @zzm
        public static final class RentalDetails {
        }

        @zzl
        public static final class ValidTimeWindow {
        }
    }

    public static final class PricingPhase {
    }

    public static class PricingPhases {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
    }

    public static final class SubscriptionOfferDetails {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductDetails)) {
            return false;
        }
        ((ProductDetails) obj).getClass();
        return TextUtils.equals((CharSequence) null, (CharSequence) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        throw null;
    }
}
