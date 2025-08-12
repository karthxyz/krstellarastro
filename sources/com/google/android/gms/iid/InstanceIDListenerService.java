package com.google.android.gms.iid;

import A.a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.api.client.googleapis.notifications.ResourceStates;

@Deprecated
public class InstanceIDListenerService extends zze {
    public static void zzd(Context context, zzak zzak) {
        zzak.zzz();
        Intent intent = new Intent("com.google.android.gms.iid.InstanceID");
        intent.putExtra("CMD", "RST");
        intent.setClassName(context, "com.google.android.gms.gcm.GcmReceiver");
        context.sendBroadcast(intent);
    }

    public void handleIntent(Intent intent) {
        Bundle bundle;
        String str;
        String str2;
        if ("com.google.android.gms.iid.InstanceID".equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra("subtype");
            if (stringExtra != null) {
                bundle = new Bundle();
                bundle.putString("subtype", stringExtra);
            } else {
                bundle = null;
            }
            InstanceID instance = InstanceID.getInstance(this, bundle);
            String stringExtra2 = intent.getStringExtra("CMD");
            if (Log.isLoggable("InstanceID", 3)) {
                StringBuilder sb = new StringBuilder(a.k(a.k(34, stringExtra), stringExtra2));
                sb.append("Service command. subtype:");
                sb.append(stringExtra);
                sb.append(" command:");
                sb.append(stringExtra2);
                Log.d("InstanceID", sb.toString());
            }
            if ("RST".equals(stringExtra2)) {
                instance.zzo();
            } else if ("RST_FULL".equals(stringExtra2)) {
                if (!InstanceID.zzp().isEmpty()) {
                    InstanceID.zzp().zzz();
                } else {
                    return;
                }
            } else if (ResourceStates.SYNC.equals(stringExtra2)) {
                zzak zzp = InstanceID.zzp();
                String valueOf = String.valueOf(stringExtra);
                if ("|T|".length() != 0) {
                    str = valueOf.concat("|T|");
                } else {
                    str = new String(valueOf);
                }
                zzp.zzi(str);
                String valueOf2 = String.valueOf(stringExtra);
                if ("|T-timestamp|".length() != 0) {
                    str2 = valueOf2.concat("|T-timestamp|");
                } else {
                    str2 = new String(valueOf2);
                }
                zzp.zzi(str2);
                onTokenRefresh();
                return;
            } else {
                return;
            }
            onTokenRefresh();
        }
    }

    public void onTokenRefresh() {
    }
}
