package b0;

import android.os.Bundle;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.C0225t;
import c0.C0300d;
import c0.C0301e;

/* renamed from: b0.c  reason: case insensitive filesystem */
public final class C0291c extends B implements C0300d {

    /* renamed from: l  reason: collision with root package name */
    public final int f4088l = 0;

    /* renamed from: m  reason: collision with root package name */
    public final Bundle f4089m = null;
    public final C0301e n;

    /* renamed from: o  reason: collision with root package name */
    public C0225t f4090o;

    /* renamed from: p  reason: collision with root package name */
    public C0292d f4091p;

    /* renamed from: q  reason: collision with root package name */
    public C0301e f4092q;

    public C0291c(C0301e eVar) {
        this.n = eVar;
        this.f4092q = null;
        eVar.registerListener(0, this);
    }

    public final void f() {
        this.n.startLoading();
    }

    public final void g() {
        this.n.stopLoading();
    }

    public final void h(C c3) {
        super.h(c3);
        this.f4090o = null;
        this.f4091p = null;
    }

    public final void i(Object obj) {
        super.i(obj);
        C0301e eVar = this.f4092q;
        if (eVar != null) {
            eVar.reset();
            this.f4092q = null;
        }
    }

    public final void k() {
        C0225t tVar = this.f4090o;
        C0292d dVar = this.f4091p;
        if (tVar != null && dVar != null) {
            super.h(dVar);
            d(tVar, dVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #");
        sb.append(this.f4088l);
        sb.append(" : ");
        Class<?> cls = this.n.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
