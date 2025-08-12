package androidx.activity.result;

import android.os.Bundle;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.r;
import d.C0304a;
import java.util.HashMap;

class ActivityResultRegistry$1 implements r {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f1968c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f1969d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0304a f1970f;
    public final /* synthetic */ g g;

    public ActivityResultRegistry$1(g gVar, String str, b bVar, C0304a aVar) {
        this.g = gVar;
        this.f1968c = str;
        this.f1969d = bVar;
        this.f1970f = aVar;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        boolean equals = C0219m.ON_START.equals(mVar);
        String str = this.f1968c;
        g gVar = this.g;
        if (equals) {
            HashMap hashMap = gVar.f1985e;
            b bVar = this.f1969d;
            C0304a aVar = this.f1970f;
            hashMap.put(str, new e(aVar, bVar));
            HashMap hashMap2 = gVar.f1986f;
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                bVar.a(obj);
            }
            Bundle bundle = gVar.g;
            a aVar2 = (a) bundle.getParcelable(str);
            if (aVar2 != null) {
                bundle.remove(str);
                bVar.a(aVar.c(aVar2.f1971c, aVar2.f1972d));
            }
        } else if (C0219m.ON_STOP.equals(mVar)) {
            gVar.f1985e.remove(str);
        } else if (C0219m.ON_DESTROY.equals(mVar)) {
            gVar.f(str);
        }
    }
}
