package com.android.billingclient.api;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.result.a;
import androidx.activity.result.b;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzie;

public final /* synthetic */ class zzcv implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProxyBillingActivityV2 f4137a;

    public /* synthetic */ zzcv(ProxyBillingActivityV2 proxyBillingActivityV2) {
        this.f4137a = proxyBillingActivityV2;
    }

    public final void a(Object obj) {
        Bundle bundle;
        a aVar = (a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = this.f4137a;
        proxyBillingActivityV2.getClass();
        Intent intent = aVar.f1972d;
        if (intent == null) {
            bundle = null;
        } else {
            bundle = intent.getExtras();
        }
        int i2 = aVar.f1971c;
        if (i2 != -1) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            zzc.zzn("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i2);
            bundle.putInt("INTERNAL_LOG_ERROR_REASON", zzie.ERROR_IN_ACTIVITY_RESULT.zza());
            bundle.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i2);
        }
        int i3 = zzc.zzh(intent, "ProxyBillingActivityV2").f4112a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f4127j;
        if (resultReceiver != null) {
            resultReceiver.send(i3, bundle);
        } else {
            zzc.zzn("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i3 != 0) {
            zzc.zzn("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i3);
        }
        proxyBillingActivityV2.finish();
    }
}
