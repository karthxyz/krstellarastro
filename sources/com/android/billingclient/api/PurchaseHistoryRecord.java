package com.android.billingclient.api;

import android.text.TextUtils;

public class PurchaseHistoryRecord {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseHistoryRecord)) {
            return false;
        }
        ((PurchaseHistoryRecord) obj).getClass();
        return TextUtils.equals((CharSequence) null, (CharSequence) null) && TextUtils.equals((CharSequence) null, (CharSequence) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "PurchaseHistoryRecord. Json: ".concat("null");
    }
}
