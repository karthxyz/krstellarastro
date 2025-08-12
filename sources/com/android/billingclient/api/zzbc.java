package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzp;
import java.util.Objects;

final class zzbc implements BillingClientStateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zzp f4130a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BillingClientImpl f4131b;

    public zzbc(BillingClientImpl billingClientImpl, zzp zzp) {
        this.f4130a = zzp;
        Objects.requireNonNull(billingClientImpl);
        this.f4131b = billingClientImpl;
    }
}
