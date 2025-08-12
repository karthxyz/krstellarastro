package p;

import U0.e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: p.f  reason: case insensitive filesystem */
public final class C0379f extends C0384k implements Map {
    public C0374a g;

    /* renamed from: i  reason: collision with root package name */
    public C0376c f5270i;

    /* renamed from: j  reason: collision with root package name */
    public C0378e f5271j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0379f(C0379f fVar) {
        super(0);
        if (fVar != null) {
            int i2 = fVar.f5282f;
            b(this.f5282f + i2);
            if (this.f5282f != 0) {
                for (int i3 = 0; i3 < i2; i3++) {
                    put(fVar.f(i3), fVar.i(i3));
                }
            } else if (i2 > 0) {
                e.G(0, 0, fVar.f5280c, this.f5280c, i2);
                e.H(fVar.f5281d, 0, this.f5281d, 0, i2 << 1);
                this.f5282f = i2;
            }
        }
    }

    public final boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    public final boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    public final Set entrySet() {
        C0374a aVar = this.g;
        if (aVar != null) {
            return aVar;
        }
        C0374a aVar2 = new C0374a(this);
        this.g = aVar2;
        return aVar2;
    }

    public final Object get(Object obj) {
        return super.get(obj);
    }

    public final boolean j(Collection collection) {
        for (Object containsKey : collection) {
            if (!super.containsKey(containsKey)) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i2 = this.f5282f;
        for (Object remove : collection) {
            super.remove(remove);
        }
        if (i2 != this.f5282f) {
            return true;
        }
        return false;
    }

    public final Set keySet() {
        C0376c cVar = this.f5270i;
        if (cVar != null) {
            return cVar;
        }
        C0376c cVar2 = new C0376c(this);
        this.f5270i = cVar2;
        return cVar2;
    }

    public final boolean l(Collection collection) {
        int i2 = this.f5282f;
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            if (!collection.contains(f(i3))) {
                g(i3);
            }
        }
        if (i2 != this.f5282f) {
            return true;
        }
        return false;
    }

    public final void putAll(Map map) {
        b(map.size() + this.f5282f);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final Object remove(Object obj) {
        return super.remove(obj);
    }

    public final Collection values() {
        C0378e eVar = this.f5271j;
        if (eVar != null) {
            return eVar;
        }
        C0378e eVar2 = new C0378e(this);
        this.f5271j = eVar2;
        return eVar2;
    }
}
