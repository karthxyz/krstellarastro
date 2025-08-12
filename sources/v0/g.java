package V0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public final class g extends AbstractCollection implements Collection {

    /* renamed from: c  reason: collision with root package name */
    public final e f1838c;

    public g(e eVar) {
        f1.g.e(eVar, "backing");
        this.f1838c = eVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        f1.g.e(collection, "elements");
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.f1838c.clear();
    }

    public final boolean contains(Object obj) {
        return this.f1838c.containsValue(obj);
    }

    public final boolean isEmpty() {
        return this.f1838c.isEmpty();
    }

    public final Iterator iterator() {
        e eVar = this.f1838c;
        eVar.getClass();
        return new c(eVar, 2);
    }

    public final boolean remove(Object obj) {
        e eVar = this.f1838c;
        eVar.b();
        int g = eVar.g(obj);
        if (g < 0) {
            return false;
        }
        eVar.j(g);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        f1.g.e(collection, "elements");
        this.f1838c.b();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        f1.g.e(collection, "elements");
        this.f1838c.b();
        return super.retainAll(collection);
    }

    public final int size() {
        return this.f1838c.f1831p;
    }
}
