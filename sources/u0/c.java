package U0;

import androidx.core.view.C0156h0;
import f1.g;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

public final class c implements Collection {

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f1781c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1782d;

    public c(Object[] objArr, boolean z2) {
        this.f1781c = objArr;
        this.f1782d = z2;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        int i2;
        Object[] objArr = this.f1781c;
        g.e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length;
            i2 = 0;
            while (i2 < length) {
                if (objArr[i2] != null) {
                    i2++;
                }
            }
            return false;
        }
        int length2 = objArr.length;
        int i3 = 0;
        while (i3 < length2) {
            if (g.a(obj, objArr[i3])) {
                i2 = i3;
            } else {
                i3++;
            }
        }
        return false;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        g.e(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        if (this.f1781c.length == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        Object[] objArr = this.f1781c;
        g.e(objArr, "array");
        return new C0156h0(objArr, 1);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.f1781c.length;
    }

    public final Object[] toArray() {
        Object[] objArr = this.f1781c;
        g.e(objArr, "<this>");
        Class<Object[]> cls = Object[].class;
        if (this.f1782d && g.a(objArr.getClass(), cls)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, cls);
        g.d(copyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return copyOf;
    }

    public final Object[] toArray(Object[] objArr) {
        g.e(objArr, "array");
        return g.j(this, objArr);
    }
}
