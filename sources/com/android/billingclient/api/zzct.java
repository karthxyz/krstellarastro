package com.android.billingclient.api;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.result.a;
import androidx.activity.result.b;
import com.google.android.gms.internal.play_billing.zzc;

public final /* synthetic */ class zzct implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProxyBillingActivityV2 f4135a;

    public /* synthetic */ zzct(ProxyBillingActivityV2 proxyBillingActivityV2) {
        this.f4135a = proxyBillingActivityV2;
    }

    public final void a(Object obj) {
        Bundle bundle;
        a aVar = (a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = this.f4135a;
        proxyBillingActivityV2.getClass();
        Intent intent = aVar.f1972d;
        int i2 = zzc.zzh(intent, "ProxyBillingActivityV2").f4112a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.g;
        if (resultReceiver != null) {
            if (intent == null) {
                bundle = null;
            } else {
                bundle = intent.getExtras();
            }
            resultReceiver.send(i2, bundle);
        }
        int i3 = aVar.f1971c;
        if (!(i3 == -1 && i2 == 0)) {
            zzc.zzn("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i3 + " and billing's responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }
}
