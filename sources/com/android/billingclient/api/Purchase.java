package com.android.billingclient.api;

import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.json.JSONObject;

public class Purchase {

    /* renamed from: a  reason: collision with root package name */
    public final String f4128a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4129b;

    @zzn
    public static final class PendingPurchaseUpdate {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PurchaseState {
    }

    public Purchase(String str, String str2) {
        this.f4128a = str;
        this.f4129b = str2;
        new JSONObject(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        if (!TextUtils.equals(this.f4128a, purchase.f4128a) || !TextUtils.equals(this.f4129b, purchase.f4129b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f4128a.hashCode();
    }

    public final String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f4128a));
    }
}
