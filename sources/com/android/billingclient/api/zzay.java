package com.android.billingclient.api;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;

final class zzay extends ResultReceiver {
    public final void onReceiveResult(int i2, Bundle bundle) {
        zzie zzie;
        BillingResult.Builder a3 = BillingResult.a();
        a3.f4115a = i2;
        if (i2 == 0) {
            a3.a();
            throw null;
        } else if (bundle != null) {
            a3.f4117c = zzc.zzj(bundle, "BillingClient");
            int i3 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            if (i3 != 0) {
                zzie = zzie.zzb(i3);
            } else {
                zzie = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            }
            BillingResult a4 = a3.a();
            String string = bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS");
            int i4 = zzcg.f4132a;
            zzcg.a(zzie, 16, a4, string, zzil.BROADCAST_ACTION_UNSPECIFIED);
            throw null;
        } else {
            BillingResult billingResult = zzcj.f4134a;
            zzie zzie2 = zzie.REASON_UNSPECIFIED;
            throw null;
        }
    }
}
