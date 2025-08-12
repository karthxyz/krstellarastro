package androidx.fragment.app;

import K.j;
import T0.d;
import U0.e;
import U0.h;
import U0.o;
import U0.r;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.a;
import androidx.activity.result.i;
import d.C0304a;
import f1.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

public final class T extends C0304a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3178a;

    public /* synthetic */ T(int i2) {
        this.f3178a = i2;
    }

    public final Intent a(ComponentActivity componentActivity, Object obj) {
        Bundle bundleExtra;
        switch (this.f3178a) {
            case 0:
                i iVar = (i) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = iVar.f1988d;
                if (!(intent2 == null || (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        IntentSender intentSender = iVar.f1987c;
                        g.e(intentSender, "intentSender");
                        iVar = new i(intentSender, (Intent) null, iVar.f1989f, iVar.g);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", iVar);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String[] strArr = (String[]) obj;
                g.e(componentActivity, "context");
                g.e(strArr, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                g.d(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return putExtra;
            case 2:
                Intent intent3 = (Intent) obj;
                g.e(componentActivity, "context");
                g.e(intent3, "input");
                return intent3;
            default:
                i iVar2 = (i) obj;
                g.e(componentActivity, "context");
                g.e(iVar2, "input");
                Intent putExtra2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", iVar2);
                g.d(putExtra2, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
                return putExtra2;
        }
    }

    public j b(ComponentActivity componentActivity, Object obj) {
        switch (this.f3178a) {
            case 1:
                String[] strArr = (String[]) obj;
                g.e(componentActivity, "context");
                g.e(strArr, "input");
                if (strArr.length == 0) {
                    return new j(o.f1788c);
                }
                for (String checkSelfPermission : strArr) {
                    if (A.i.checkSelfPermission(componentActivity, checkSelfPermission) != 0) {
                        return null;
                    }
                }
                int F = r.F(strArr.length);
                if (F < 16) {
                    F = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(F);
                for (String put : strArr) {
                    linkedHashMap.put(put, Boolean.TRUE);
                }
                return new j(linkedHashMap);
            default:
                return super.b(componentActivity, obj);
        }
    }

    public final Object c(int i2, Intent intent) {
        boolean z2;
        switch (this.f3178a) {
            case 0:
                return new a(i2, intent);
            case 1:
                o oVar = o.f1788c;
                if (i2 != -1 || intent == null) {
                    return oVar;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return oVar;
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i3 : intArrayExtra) {
                    if (i3 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(Boolean.valueOf(z2));
                }
                ArrayList L2 = e.L(stringArrayExtra);
                Iterator it = L2.iterator();
                Iterator it2 = arrayList.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(h.K(L2), h.K(arrayList)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList2.add(new d(it.next(), it2.next()));
                }
                return r.G(arrayList2);
            case 2:
                return new a(i2, intent);
            default:
                return new a(i2, intent);
        }
    }
}
