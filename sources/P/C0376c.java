package p;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: p.c  reason: case insensitive filesystem */
public final class C0376c implements Set {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0379f f5265c;

    public C0376c(C0379f fVar) {
        this.f5265c = fVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.f5265c.clear();
    }

    public final boolean contains(Object obj) {
        return this.f5265c.containsKey(obj);
    }

    public final boolean containsAll(Collection collection) {
        return this.f5265c.j(collection);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        C0379f fVar = this.f5265c;
        int i3 = 0;
        for (int i4 = fVar.f5282f - 1; i4 >= 0; i4--) {
            Object f2 = fVar.f(i4);
            if (f2 == null) {
                i2 = 0;
            } else {
                i2 = f2.hashCode();
            }
            i3 += i2;
        }
        return i3;
    }

    public final boolean isEmpty() {
        return this.f5265c.isEmpty();
    }

    public final Iterator iterator() {
        return new C0375b(this.f5265c, 0);
    }

    public final boolean remove(Object obj) {
        C0379f fVar = this.f5265c;
        int d2 = fVar.d(obj);
        if (d2 < 0) {
            return false;
        }
        fVar.g(d2);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        return this.f5265c.k(collection);
    }

    public final boolean retainAll(Collection collection) {
        return this.f5265c.l(collection);
    }

    public final int size() {
        return this.f5265c.f5282f;
    }

    public final Object[] toArray() {
        C0379f fVar = this.f5265c;
        int i2 = fVar.f5282f;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = fVar.f(i3);
        }
        return objArr;
    }

    public final Object[] toArray(Object[] objArr) {
        C0379f fVar = this.f5265c;
        int i2 = fVar.f5282f;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = fVar.f(i3);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
