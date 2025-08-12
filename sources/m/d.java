package m;

import java.util.Iterator;

public final class d extends e implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public c f5243c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5244d = true;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ f f5245f;

    public d(f fVar) {
        this.f5245f = fVar;
    }

    public final void a(c cVar) {
        boolean z2;
        c cVar2 = this.f5243c;
        if (cVar == cVar2) {
            c cVar3 = cVar2.g;
            this.f5243c = cVar3;
            if (cVar3 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f5244d = z2;
        }
    }

    public final boolean hasNext() {
        if (!this.f5244d) {
            c cVar = this.f5243c;
            if (cVar == null || cVar.f5242f == null) {
                return false;
            }
            return true;
        } else if (this.f5245f.f5246c != null) {
            return true;
        } else {
            return false;
        }
    }

    public final Object next() {
        c cVar;
        if (this.f5244d) {
            this.f5244d = false;
            cVar = this.f5245f.f5246c;
        } else {
            c cVar2 = this.f5243c;
            if (cVar2 != null) {
                cVar = cVar2.f5242f;
            } else {
                cVar = null;
            }
        }
        this.f5243c = cVar;
        return this.f5243c;
    }
}
