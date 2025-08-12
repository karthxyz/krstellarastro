package p;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: p.e  reason: case insensitive filesystem */
public final class C0378e implements Collection {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0379f f5269c;

    public C0378e(C0379f fVar) {
        this.f5269c = fVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.f5269c.clear();
    }

    public final boolean contains(Object obj) {
        if (this.f5269c.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        return this.f5269c.isEmpty();
    }

    public final Iterator iterator() {
        return new C0375b(this.f5269c, 1);
    }

    public final boolean remove(Object obj) {
        C0379f fVar = this.f5269c;
        int a3 = fVar.a(obj);
        if (a3 < 0) {
            return false;
        }
        fVar.g(a3);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        C0379f fVar = this.f5269c;
        int i2 = fVar.f5282f;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < i2) {
            if (collection.contains(fVar.i(i3))) {
                fVar.g(i3);
                i3--;
                i2--;
                z2 = true;
            }
            i3++;
        }
        return z2;
    }

    public final boolean retainAll(Collection collection) {
        C0379f fVar = this.f5269c;
        int i2 = fVar.f5282f;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < i2) {
            if (!collection.contains(fVar.i(i3))) {
                fVar.g(i3);
                i3--;
                i2--;
                z2 = true;
            }
            i3++;
        }
        return z2;
    }

    public final int size() {
        return this.f5269c.f5282f;
    }

    public final Object[] toArray() {
        C0379f fVar = this.f5269c;
        int i2 = fVar.f5282f;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = fVar.i(i3);
        }
        return objArr;
    }

    public final Object[] toArray(Object[] objArr) {
        C0379f fVar = this.f5269c;
        int i2 = fVar.f5282f;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = fVar.i(i3);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
