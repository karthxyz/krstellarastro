package V0;

import U0.b;
import f1.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public final class f extends b {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1836c;

    /* renamed from: d  reason: collision with root package name */
    public final e f1837d;

    public f(e eVar, int i2) {
        this.f1836c = i2;
        switch (i2) {
            case 1:
                g.e(eVar, "backing");
                this.f1837d = eVar;
                return;
            default:
                g.e(eVar, "backing");
                this.f1837d = eVar;
                return;
        }
    }

    public final int a() {
        switch (this.f1836c) {
            case 0:
                return this.f1837d.f1831p;
            default:
                return this.f1837d.f1831p;
        }
    }

    public final boolean add(Object obj) {
        switch (this.f1836c) {
            case 0:
                g.e((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean addAll(Collection collection) {
        switch (this.f1836c) {
            case 0:
                g.e(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                g.e(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        switch (this.f1836c) {
            case 0:
                this.f1837d.clear();
                return;
            default:
                this.f1837d.clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.f1836c) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                g.e(entry, "element");
                return this.f1837d.d(entry);
            default:
                return this.f1837d.containsKey(obj);
        }
    }

    public boolean containsAll(Collection collection) {
        switch (this.f1836c) {
            case 0:
                g.e(collection, "elements");
                return this.f1837d.c(collection);
            default:
                return super.containsAll(collection);
        }
    }

    public final boolean isEmpty() {
        switch (this.f1836c) {
            case 0:
                return this.f1837d.isEmpty();
            default:
                return this.f1837d.isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.f1836c) {
            case 0:
                e eVar = this.f1837d;
                eVar.getClass();
                return new c(eVar, 0);
            default:
                e eVar2 = this.f1837d;
                eVar2.getClass();
                return new c(eVar2, 1);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.f1836c) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                g.e(entry, "element");
                e eVar = this.f1837d;
                eVar.getClass();
                eVar.b();
                int f2 = eVar.f(entry.getKey());
                if (f2 < 0) {
                    return false;
                }
                Object[] objArr = eVar.f1826d;
                g.b(objArr);
                if (!g.a(objArr[f2], entry.getValue())) {
                    return false;
                }
                eVar.j(f2);
                return true;
            default:
                e eVar2 = this.f1837d;
                eVar2.b();
                int f3 = eVar2.f(obj);
                if (f3 >= 0) {
                    eVar2.j(f3);
                    if (f3 >= 0) {
                        return true;
                    }
                }
                return false;
        }
    }

    public final boolean removeAll(Collection collection) {
        switch (this.f1836c) {
            case 0:
                g.e(collection, "elements");
                this.f1837d.b();
                return super.removeAll(collection);
            default:
                g.e(collection, "elements");
                this.f1837d.b();
                return super.removeAll(collection);
        }
    }

    public final boolean retainAll(Collection collection) {
        switch (this.f1836c) {
            case 0:
                g.e(collection, "elements");
                this.f1837d.b();
                return super.retainAll(collection);
            default:
                g.e(collection, "elements");
                this.f1837d.b();
                return super.retainAll(collection);
        }
    }
}
