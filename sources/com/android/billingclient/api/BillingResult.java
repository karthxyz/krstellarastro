package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzc;

public final class BillingResult {

    /* renamed from: a  reason: collision with root package name */
    public int f4112a;

    /* renamed from: b  reason: collision with root package name */
    public int f4113b;

    /* renamed from: c  reason: collision with root package name */
    public String f4114c;

    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        public int f4115a;

        /* renamed from: b  reason: collision with root package name */
        public int f4116b = 0;

        /* renamed from: c  reason: collision with root package name */
        public String f4117c = "";

        private Builder() {
        }

        public final BillingResult a() {
            BillingResult billingResult = new BillingResult();
            billingResult.f4112a = this.f4115a;
            billingResult.f4113b = this.f4116b;
            billingResult.f4114c = this.f4117c;
            return billingResult;
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.android.billingclient.api.BillingResult$Builder] */
    public static Builder a() {
        ? obj = new Object();
        obj.f4116b = 0;
        obj.f4117c = "";
        return obj;
    }

    public final String toString() {
        String zzk = zzc.zzk(this.f4112a);
        String str = this.f4114c;
        return "Response Code: " + zzk + ", Debug Message: " + str;
    }
}
