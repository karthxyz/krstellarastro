package androidx.activity;

import K.j;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.activity.result.b;
import androidx.activity.result.e;
import w0.C0468i;

public final class h implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1949c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1950d;

    /* renamed from: f  reason: collision with root package name */
    public final Object f1951f;
    public final Object g;

    public /* synthetic */ h(int i2, Object obj, Object obj2, int i3) {
        this.f1949c = i3;
        this.g = obj;
        this.f1951f = obj2;
        this.f1950d = i2;
    }

    public final void run() {
        b bVar;
        switch (this.f1949c) {
            case 0:
                Object obj = ((j) this.g).f1683a;
                i iVar = (i) this.f1951f;
                String str = (String) iVar.f1981a.get(Integer.valueOf(this.f1950d));
                if (str != null) {
                    e eVar = (e) iVar.f1985e.get(str);
                    if (eVar == null || (bVar = eVar.f1977a) == null) {
                        iVar.g.remove(str);
                        iVar.f1986f.put(str, obj);
                        return;
                    } else if (iVar.f1984d.remove(str)) {
                        bVar.a(obj);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                ((i) this.f1951f).a(this.f1950d, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.g));
                return;
            case 2:
                int i2 = this.f1950d;
                ((TextView) this.g).setTypeface((Typeface) this.f1951f, i2);
                return;
            default:
                ((C0468i) this.g).a(this.f1950d, (Intent) this.f1951f);
                return;
        }
    }

    public /* synthetic */ h(i iVar, int i2, Object obj, int i3) {
        this.f1949c = i3;
        this.f1951f = iVar;
        this.f1950d = i2;
        this.g = obj;
    }
}
