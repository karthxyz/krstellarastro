package com.android.billingclient.api;

import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@zzo
public final class UnfetchedProduct {

    @Retention(RetentionPolicy.SOURCE)
    public @interface StatusCode {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnfetchedProduct)) {
            return false;
        }
        ((UnfetchedProduct) obj).getClass();
        return TextUtils.equals((CharSequence) null, (CharSequence) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "UnfetchedProduct{productId='null', productType='null', statusCode=0}";
    }
}
