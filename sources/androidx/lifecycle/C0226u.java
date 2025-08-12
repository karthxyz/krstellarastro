package androidx.lifecycle;

import f1.g;

/* renamed from: androidx.lifecycle.u  reason: case insensitive filesystem */
public final class C0226u {

    /* renamed from: a  reason: collision with root package name */
    public C0220n f3471a;

    /* renamed from: b  reason: collision with root package name */
    public r f3472b;

    public final void a(C0225t tVar, C0219m mVar) {
        C0220n a3 = mVar.a();
        C0220n nVar = this.f3471a;
        g.e(nVar, "state1");
        if (a3.compareTo(nVar) < 0) {
            nVar = a3;
        }
        this.f3471a = nVar;
        this.f3472b.a(tVar, mVar);
        this.f3471a = a3;
    }
}
