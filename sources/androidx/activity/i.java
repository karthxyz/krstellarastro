package androidx.activity;

import K.j;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.g;
import d.C0304a;
import z.C0488f;

public final class i extends g {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f1952h;

    public i(ComponentActivity componentActivity) {
        this.f1952h = componentActivity;
    }

    public final void b(int i2, C0304a aVar, Object obj) {
        Bundle bundle;
        ComponentActivity componentActivity = this.f1952h;
        j b3 = aVar.b(componentActivity, obj);
        if (b3 != null) {
            new Handler(Looper.getMainLooper()).post(new h(this, i2, (Object) b3, 0));
            return;
        }
        Intent a3 = aVar.a(componentActivity, obj);
        if (a3.getExtras() != null && a3.getExtras().getClassLoader() == null) {
            a3.setExtrasClassLoader(componentActivity.getClassLoader());
        }
        if (a3.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = a3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            a3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(a3.getAction())) {
            String[] stringArrayExtra = a3.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            C0488f.a(componentActivity, stringArrayExtra, i2);
        } else if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a3.getAction())) {
            androidx.activity.result.i iVar = (androidx.activity.result.i) a3.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                componentActivity.startIntentSenderForResult(iVar.f1987c, i2, iVar.f1988d, iVar.f1989f, iVar.g, 0, bundle);
            } catch (IntentSender.SendIntentException e2) {
                new Handler(Looper.getMainLooper()).post(new h(this, i2, (Object) e2, 1));
            }
        } else {
            componentActivity.startActivityForResult(a3, i2, bundle);
        }
    }
}
