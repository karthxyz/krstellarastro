package com.android.billingclient.api;

import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzag;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;

final class zzbl extends zzag {
    public final void zza(Bundle bundle) {
        if (bundle != null) {
            int zzb = zzc.zzb(bundle, "BillingClient");
            String zzj = zzc.zzj(bundle, "BillingClient");
            BillingResult billingResult = zzcj.f4134a;
            BillingResult.Builder a3 = BillingResult.a();
            a3.f4115a = zzb;
            a3.f4117c = zzj;
            BillingResult a4 = a3.a();
            if (zzb != 0) {
                zzc.zzn("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + zzb);
                zzie zzie = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                int i2 = zzcg.f4132a;
                zzcg.a(zzie, 14, a4, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
                throw null;
            }
            throw null;
        }
        zzie zzie2 = zzie.NULL_BUNDLE_FROM_IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL;
        BillingResult billingResult2 = zzcj.f4134a;
        int i3 = zzcg.f4132a;
        zzcg.a(zzie2, 14, billingResult2, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
        throw null;
    }
}
