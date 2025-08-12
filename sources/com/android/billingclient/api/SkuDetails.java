package com.android.billingclient.api;

import android.text.TextUtils;

@Deprecated
public class SkuDetails {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuDetails)) {
            return false;
        }
        ((SkuDetails) obj).getClass();
        return TextUtils.equals((CharSequence) null, (CharSequence) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "SkuDetails: ".concat("null");
    }
}
