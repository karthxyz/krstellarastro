package com.android.billingclient.api;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzaa;
import com.google.android.gms.internal.play_billing.zzbj;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzie;

final class zzbi extends zzaa {
    public final void zza(Bundle bundle) {
        bundle.getClass();
        if (bundle.containsKey("RESPONSE_CODE")) {
            int zzb = zzc.zzb(bundle, "BillingClient");
            if (zzb != 0) {
                zzc.zzn("BillingClient", "Unable to launch intent for alternative billing only dialog" + zzb);
                throw null;
            } else if (((PendingIntent) bundle.getParcelable("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) == null) {
                zzc.zzm("BillingClient", "User has acknowledged the alternative billing only dialog before.");
                throw null;
            } else {
                try {
                    throw null;
                } catch (RuntimeException e2) {
                    zzc.zzo("BillingClient", "Runtime error while launching intent for alternative billing only dialog.", e2);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("RESPONSE_CODE", 6);
                    bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
                    bundle2.putInt("INTERNAL_LOG_ERROR_REASON", zzie.RUNTIME_EXCEPTION_ON_LAUNCHING_ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT.zza());
                    String name = e2.getClass().getName();
                    String zzb2 = zzbj.zzb(e2.getMessage());
                    bundle2.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", name + ": " + zzb2);
                    throw null;
                }
            }
        } else {
            zzc.zzn("BillingClient", "Response bundle doesn't contain a response code");
            throw null;
        }
    }
}
