package com.android.billingclient.api;

import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzac;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;
import org.json.JSONException;
import org.json.JSONObject;

final class zzbj extends zzac {
    public final void zza(Bundle bundle) {
        if (bundle != null) {
            int zzb = zzc.zzb(bundle, "BillingClient");
            String zzj = zzc.zzj(bundle, "BillingClient");
            BillingResult.Builder a3 = BillingResult.a();
            a3.f4115a = zzb;
            a3.f4117c = zzj;
            if (zzb != 0) {
                zzc.zzn("BillingClient", "getBillingConfig() failed. Response code: " + zzb);
                BillingResult a4 = a3.a();
                zzie zzie = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                int i2 = zzcg.f4132a;
                zzcg.a(zzie, 13, a4, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
                throw null;
            } else if (!bundle.containsKey("BILLING_CONFIG")) {
                zzc.zzn("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
                a3.f4115a = 6;
                BillingResult a5 = a3.a();
                zzie zzie2 = zzie.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
                int i3 = zzcg.f4132a;
                zzcg.a(zzie2, 13, a5, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
                throw null;
            } else {
                try {
                    new JSONObject(bundle.getString("BILLING_CONFIG")).optString("countryCode");
                    a3.a();
                    throw null;
                } catch (JSONException e2) {
                    zzc.zzo("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e2);
                    zzie zzie3 = zzie.ERROR_DECODING_BILLING_CONFIG_DATA;
                    BillingResult billingResult = zzcj.f4134a;
                    int i4 = zzcg.f4132a;
                    zzcg.a(zzie3, 13, billingResult, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
                    throw null;
                }
            }
        } else {
            zzie zzie4 = zzie.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            BillingResult billingResult2 = zzcj.f4134a;
            int i5 = zzcg.f4132a;
            zzcg.a(zzie4, 13, billingResult2, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
            throw null;
        }
    }
}
