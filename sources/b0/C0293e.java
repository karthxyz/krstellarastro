package b0;

import T1.g;
import androidx.lifecycle.U;
import c0.C0301e;
import p.C0385l;

/* renamed from: b0.e  reason: case insensitive filesystem */
public final class C0293e extends U {

    /* renamed from: f  reason: collision with root package name */
    public static final g f4096f = new g(15);

    /* renamed from: d  reason: collision with root package name */
    public final C0385l f4097d = new C0385l();

    /* renamed from: e  reason: collision with root package name */
    public boolean f4098e = false;

    public final void b() {
        C0385l lVar = this.f4097d;
        int i2 = lVar.f5285f;
        for (int i3 = 0; i3 < i2; i3++) {
            C0291c cVar = (C0291c) lVar.f5284d[i3];
            C0301e eVar = cVar.n;
            eVar.cancelLoad();
            eVar.abandon();
            C0292d dVar = cVar.f4091p;
            if (dVar != null) {
                cVar.h(dVar);
                if (dVar.f4095f) {
                    dVar.f4094d.onLoaderReset(dVar.f4093c);
                }
            }
            eVar.unregisterListener(cVar);
            if (dVar != null) {
                boolean z2 = dVar.f4095f;
            }
            eVar.reset();
        }
        int i4 = lVar.f5285f;
        Object[] objArr = lVar.f5284d;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = null;
        }
        lVar.f5285f = 0;
    }
}
