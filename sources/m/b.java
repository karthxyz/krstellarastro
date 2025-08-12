package m;

import java.util.Iterator;

public final class b extends e implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public c f5237c;

    /* renamed from: d  reason: collision with root package name */
    public c f5238d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f5239f;

    public b(c cVar, c cVar2, int i2) {
        this.f5239f = i2;
        this.f5237c = cVar2;
        this.f5238d = cVar;
    }

    public final void a(c cVar) {
        c cVar2 = null;
        if (this.f5237c == cVar && cVar == this.f5238d) {
            this.f5238d = null;
            this.f5237c = null;
        }
        c cVar3 = this.f5237c;
        if (cVar3 == cVar) {
            this.f5237c = b(cVar3);
        }
        c cVar4 = this.f5238d;
        if (cVar4 == cVar) {
            c cVar5 = this.f5237c;
            if (!(cVar4 == cVar5 || cVar5 == null)) {
                cVar2 = c(cVar4);
            }
            this.f5238d = cVar2;
        }
    }

    public final c b(c cVar) {
        switch (this.f5239f) {
            case 0:
                return cVar.g;
            default:
                return cVar.f5242f;
        }
    }

    public final c c(c cVar) {
        switch (this.f5239f) {
            case 0:
                return cVar.f5242f;
            default:
                return cVar.g;
        }
    }

    public final boolean hasNext() {
        if (this.f5238d != null) {
            return true;
        }
        return false;
    }

    public final Object next() {
        c cVar;
        c cVar2 = this.f5238d;
        c cVar3 = this.f5237c;
        if (cVar2 == cVar3 || cVar3 == null) {
            cVar = null;
        } else {
            cVar = c(cVar2);
        }
        this.f5238d = cVar;
        return cVar2;
    }
}
