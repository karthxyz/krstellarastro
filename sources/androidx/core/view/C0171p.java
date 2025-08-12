package androidx.core.view;

import android.view.MenuItem;
import androidx.fragment.app.P;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.core.view.p  reason: case insensitive filesystem */
public final class C0171p {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f2957a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f2958b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f2959c = new HashMap();

    public C0171p(Runnable runnable) {
        this.f2957a = runnable;
    }

    public final void a(r rVar, C0225t tVar) {
        this.f2958b.add(rVar);
        this.f2957a.run();
        C0221o lifecycle = tVar.getLifecycle();
        HashMap hashMap = this.f2959c;
        C0169o oVar = (C0169o) hashMap.remove(rVar);
        if (oVar != null) {
            oVar.f2953a.b(oVar.f2954b);
            oVar.f2954b = null;
        }
        hashMap.put(rVar, new C0169o(lifecycle, new C0167n(this, rVar)));
    }

    public final void b(r rVar, C0225t tVar, C0220n nVar) {
        C0221o lifecycle = tVar.getLifecycle();
        HashMap hashMap = this.f2959c;
        C0169o oVar = (C0169o) hashMap.remove(rVar);
        if (oVar != null) {
            oVar.f2953a.b(oVar.f2954b);
            oVar.f2954b = null;
        }
        hashMap.put(rVar, new C0169o(lifecycle, new C0165m(this, nVar, rVar)));
    }

    public final boolean c(MenuItem menuItem) {
        Iterator it = this.f2958b.iterator();
        while (it.hasNext()) {
            if (((P) ((r) it.next())).f3174a.o(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void d(r rVar) {
        this.f2958b.remove(rVar);
        C0169o oVar = (C0169o) this.f2959c.remove(rVar);
        if (oVar != null) {
            oVar.f2953a.b(oVar.f2954b);
            oVar.f2954b = null;
        }
        this.f2957a.run();
    }
}
