package j0;

import android.os.Bundle;
import androidx.lifecycle.C0216j;
import androidx.lifecycle.C0221o;
import f.C0323l;
import f1.g;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import m.b;
import m.c;
import m.f;

/* renamed from: j0.d  reason: case insensitive filesystem */
public final class C0351d {

    /* renamed from: a  reason: collision with root package name */
    public final f f5109a = new f();

    /* renamed from: b  reason: collision with root package name */
    public boolean f5110b;

    /* renamed from: c  reason: collision with root package name */
    public Bundle f5111c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5112d;

    /* renamed from: e  reason: collision with root package name */
    public C0323l f5113e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5114f = true;

    public final Bundle a(String str) {
        if (this.f5112d) {
            Bundle bundle = this.f5111c;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            Bundle bundle3 = this.f5111c;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = this.f5111c;
            if (bundle4 == null || bundle4.isEmpty()) {
                this.f5111c = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
    }

    public final C0350c b() {
        Map.Entry entry;
        C0350c cVar;
        Iterator it = this.f5109a.iterator();
        do {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return null;
            }
            entry = (Map.Entry) bVar.next();
            g.d(entry, "components");
            cVar = (C0350c) entry.getValue();
        } while (!g.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return cVar;
    }

    public final void c(C0221o oVar) {
        if (!this.f5110b) {
            oVar.a(new C0348a(this));
            this.f5110b = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
    }

    public final void d(String str, C0350c cVar) {
        Object obj;
        g.e(str, "key");
        g.e(cVar, "provider");
        f fVar = this.f5109a;
        c a3 = fVar.a(str);
        if (a3 != null) {
            obj = a3.f5241d;
        } else {
            c cVar2 = new c(str, cVar);
            fVar.g++;
            c cVar3 = fVar.f5247d;
            if (cVar3 == null) {
                fVar.f5246c = cVar2;
            } else {
                cVar3.f5242f = cVar2;
                cVar2.g = cVar3;
            }
            fVar.f5247d = cVar2;
            obj = null;
        }
        if (((C0350c) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void e() {
        Class<C0216j> cls = C0216j.class;
        if (this.f5114f) {
            C0323l lVar = this.f5113e;
            if (lVar == null) {
                lVar = new C0323l(this);
            }
            this.f5113e = lVar;
            try {
                cls.getDeclaredConstructor((Class[]) null);
                C0323l lVar2 = this.f5113e;
                if (lVar2 != null) {
                    ((LinkedHashSet) lVar2.f4876b).add(cls.getName());
                }
            } catch (NoSuchMethodException e2) {
                throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
    }
}
