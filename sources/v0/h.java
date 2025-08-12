package V0;

import U0.b;
import f1.g;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

public final class h extends b implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final e f1839c = new e();

    public final int a() {
        return this.f1839c.f1831p;
    }

    public final boolean add(Object obj) {
        if (this.f1839c.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean addAll(Collection collection) {
        g.e(collection, "elements");
        this.f1839c.b();
        return super.addAll(collection);
    }

    public final void clear() {
        this.f1839c.clear();
    }

    public final boolean contains(Object obj) {
        return this.f1839c.containsKey(obj);
    }

    public final boolean isEmpty() {
        return this.f1839c.isEmpty();
    }

    public final Iterator iterator() {
        e eVar = this.f1839c;
        eVar.getClass();
        return new c(eVar, 1);
    }

    public final boolean remove(Object obj) {
        e eVar = this.f1839c;
        eVar.b();
        int f2 = eVar.f(obj);
        if (f2 >= 0) {
            eVar.j(f2);
            if (f2 >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean removeAll(Collection collection) {
        g.e(collection, "elements");
        this.f1839c.b();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        g.e(collection, "elements");
        this.f1839c.b();
        return super.retainAll(collection);
    }
}
