package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzc;

final class zzbf implements ServiceConnection {
    public final void onBindingDied(ComponentName componentName) {
        zzc.zzn("BillingClient", "Billing service died.");
        try {
            throw null;
        } catch (Throwable th) {
            zzc.zzo("BillingClient", "Unable to log.", th);
            throw null;
        }
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzc.zzm("BillingClient", "Billing service connected.");
        throw null;
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        zzc.zzn("BillingClient", "Billing service disconnected.");
        try {
            throw null;
        } catch (Throwable th) {
            zzc.zzo("BillingClient", "Unable to log.", th);
            throw null;
        }
    }
}
