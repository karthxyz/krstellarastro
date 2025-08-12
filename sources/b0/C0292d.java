package b0;

import androidx.lifecycle.C;
import c0.C0301e;

/* renamed from: b0.d  reason: case insensitive filesystem */
public final class C0292d implements C {

    /* renamed from: c  reason: collision with root package name */
    public final C0301e f4093c;

    /* renamed from: d  reason: collision with root package name */
    public final C0289a f4094d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4095f = false;

    public C0292d(C0301e eVar, C0289a aVar) {
        this.f4093c = eVar;
        this.f4094d = aVar;
    }

    public final void b(Object obj) {
        this.f4095f = true;
        this.f4094d.onLoadFinished(this.f4093c, obj);
    }

    public final String toString() {
        return this.f4094d.toString();
    }
}
