package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzcs;
import com.google.android.gms.internal.play_billing.zzie;
import java.util.concurrent.TimeoutException;

final class zzca implements zzcs {
    public final void zza(Throwable th) {
        if (th instanceof TimeoutException) {
            zzie zzie = zzie.REASON_UNSPECIFIED;
            BillingResult billingResult = zzcj.f4134a;
            throw null;
        }
        zzie zzie2 = zzie.REASON_UNSPECIFIED;
        BillingResult billingResult2 = zzcj.f4134a;
        throw null;
    }

    public final void zzb(Object obj) {
        if (((Integer) obj).intValue() > 0) {
            throw null;
        }
        throw null;
    }
}
