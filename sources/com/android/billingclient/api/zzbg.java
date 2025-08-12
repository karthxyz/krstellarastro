package com.android.billingclient.api;

import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;
import com.google.android.gms.internal.play_billing.zzw;
import org.json.JSONException;
import org.json.JSONObject;

final class zzbg extends zzw {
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
                zzc.zzn("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + zzb);
                zzie zzie = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                int i2 = zzcg.f4132a;
                zzcg.a(zzie, 15, a4, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
                throw null;
            }
            try {
                new JSONObject(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")).optString("externalTransactionToken");
                throw null;
            } catch (JSONException e2) {
                zzc.zzo("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e2);
                zzie zzie2 = zzie.ERROR_DECODING_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS;
                BillingResult billingResult2 = zzcj.f4134a;
                int i3 = zzcg.f4132a;
                zzcg.a(zzie2, 15, billingResult2, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
                throw null;
            }
        } else {
            zzie zzie3 = zzie.NULL_BUNDLE_FROM_CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL;
            BillingResult billingResult3 = zzcj.f4134a;
            int i4 = zzcg.f4132a;
            zzcg.a(zzie3, 15, billingResult3, (String) null, zzil.BROADCAST_ACTION_UNSPECIFIED);
            throw null;
        }
    }
}
