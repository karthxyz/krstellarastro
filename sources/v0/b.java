package V0;

import U0.a;
import U0.e;
import a.C0073a;
import f1.g;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class b extends a implements RandomAccess, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public Object[] f1815c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1816d;

    /* renamed from: f  reason: collision with root package name */
    public int f1817f;
    public boolean g;

    /* renamed from: i  reason: collision with root package name */
    public final b f1818i;

    /* renamed from: j  reason: collision with root package name */
    public final b f1819j;

    public b() {
        this(new Object[10], 0, 0, false, (b) null, (b) null);
    }

    public final int a() {
        return this.f1817f;
    }

    public final void add(int i2, Object obj) {
        e();
        int i3 = this.f1817f;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(com.google.common.math.a.f("index: ", i2, i3, ", size: "));
        }
        d(this.f1816d + i2, obj);
    }

    public final boolean addAll(int i2, Collection collection) {
        g.e(collection, "elements");
        e();
        int i3 = this.f1817f;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(com.google.common.math.a.f("index: ", i2, i3, ", size: "));
        }
        int size = collection.size();
        c(this.f1816d + i2, collection, size);
        return size > 0;
    }

    public final Object b(int i2) {
        e();
        int i3 = this.f1817f;
        if (i2 >= 0 && i2 < i3) {
            return g(this.f1816d + i2);
        }
        throw new IndexOutOfBoundsException(com.google.common.math.a.f("index: ", i2, i3, ", size: "));
    }

    public final void c(int i2, Collection collection, int i3) {
        b bVar = this.f1818i;
        if (bVar != null) {
            bVar.c(i2, collection, i3);
            this.f1815c = bVar.f1815c;
            this.f1817f += i3;
            return;
        }
        f(i2, i3);
        Iterator it = collection.iterator();
        for (int i4 = 0; i4 < i3; i4++) {
            this.f1815c[i2 + i4] = it.next();
        }
    }

    public final void clear() {
        e();
        h(this.f1816d, this.f1817f);
    }

    public final void d(int i2, Object obj) {
        b bVar = this.f1818i;
        if (bVar != null) {
            bVar.d(i2, obj);
            this.f1815c = bVar.f1815c;
            this.f1817f++;
            return;
        }
        f(i2, 1);
        this.f1815c[i2] = obj;
    }

    public final void e() {
        b bVar;
        if (this.g || ((bVar = this.f1819j) != null && bVar.g)) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            Object[] objArr = this.f1815c;
            int i2 = this.f1817f;
            if (i2 != list.size()) {
                return false;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                if (!g.a(objArr[this.f1816d + i3], list.get(i3))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void f(int i2, int i3) {
        int i4 = this.f1817f + i3;
        if (this.f1818i != null) {
            throw new IllegalStateException();
        } else if (i4 >= 0) {
            Object[] objArr = this.f1815c;
            if (i4 > objArr.length) {
                int length = objArr.length;
                int i5 = length + (length >> 1);
                if (i5 - i4 < 0) {
                    i5 = i4;
                }
                if (i5 - 2147483639 > 0) {
                    if (i4 > 2147483639) {
                        i5 = Integer.MAX_VALUE;
                    } else {
                        i5 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr, i5);
                g.d(copyOf, "copyOf(this, newSize)");
                this.f1815c = copyOf;
            }
            Object[] objArr2 = this.f1815c;
            e.H(objArr2, i2 + i3, objArr2, i2, this.f1816d + this.f1817f);
            this.f1817f += i3;
        } else {
            throw new OutOfMemoryError();
        }
    }

    public final Object g(int i2) {
        b bVar = this.f1818i;
        if (bVar != null) {
            this.f1817f--;
            return bVar.g(i2);
        }
        Object[] objArr = this.f1815c;
        Object obj = objArr[i2];
        int i3 = this.f1817f;
        int i4 = this.f1816d;
        e.H(objArr, i2, objArr, i2 + 1, i3 + i4);
        Object[] objArr2 = this.f1815c;
        g.e(objArr2, "<this>");
        objArr2[(i4 + this.f1817f) - 1] = null;
        this.f1817f--;
        return obj;
    }

    public final Object get(int i2) {
        int i3 = this.f1817f;
        if (i2 >= 0 && i2 < i3) {
            return this.f1815c[this.f1816d + i2];
        }
        throw new IndexOutOfBoundsException(com.google.common.math.a.f("index: ", i2, i3, ", size: "));
    }

    public final void h(int i2, int i3) {
        b bVar = this.f1818i;
        if (bVar != null) {
            bVar.h(i2, i3);
        } else {
            Object[] objArr = this.f1815c;
            e.H(objArr, i2, objArr, i2 + i3, this.f1817f);
            Object[] objArr2 = this.f1815c;
            int i4 = this.f1817f;
            C0073a.x(objArr2, i4 - i3, i4);
        }
        this.f1817f -= i3;
    }

    public final int hashCode() {
        int i2;
        Object[] objArr = this.f1815c;
        int i3 = this.f1817f;
        int i4 = 1;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = objArr[this.f1816d + i5];
            int i6 = i4 * 31;
            if (obj != null) {
                i2 = obj.hashCode();
            } else {
                i2 = 0;
            }
            i4 = i6 + i2;
        }
        return i4;
    }

    public final int i(int i2, int i3, Collection collection, boolean z2) {
        b bVar = this.f1818i;
        if (bVar != null) {
            int i4 = bVar.i(i2, i3, collection, z2);
            this.f1817f -= i4;
            return i4;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            int i7 = i2 + i5;
            if (collection.contains(this.f1815c[i7]) == z2) {
                Object[] objArr = this.f1815c;
                i5++;
                objArr[i6 + i2] = objArr[i7];
                i6++;
            } else {
                i5++;
            }
        }
        int i8 = i3 - i6;
        Object[] objArr2 = this.f1815c;
        e.H(objArr2, i2 + i6, objArr2, i3 + i2, this.f1817f);
        Object[] objArr3 = this.f1815c;
        int i9 = this.f1817f;
        C0073a.x(objArr3, i9 - i8, i9);
        this.f1817f -= i8;
        return i8;
    }

    public final int indexOf(Object obj) {
        for (int i2 = 0; i2 < this.f1817f; i2++) {
            if (g.a(this.f1815c[this.f1816d + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        if (this.f1817f == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return new a(this, 0);
    }

    public final int lastIndexOf(Object obj) {
        for (int i2 = this.f1817f - 1; i2 >= 0; i2--) {
            if (g.a(this.f1815c[this.f1816d + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    public final ListIterator listIterator() {
        return new a(this, 0);
    }

    public final boolean remove(Object obj) {
        e();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            b(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    public final boolean removeAll(Collection collection) {
        g.e(collection, "elements");
        e();
        if (i(this.f1816d, this.f1817f, collection, false) > 0) {
            return true;
        }
        return false;
    }

    public final boolean retainAll(Collection collection) {
        g.e(collection, "elements");
        e();
        if (i(this.f1816d, this.f1817f, collection, true) > 0) {
            return true;
        }
        return false;
    }

    public final Object set(int i2, Object obj) {
        e();
        int i3 = this.f1817f;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(com.google.common.math.a.f("index: ", i2, i3, ", size: "));
        }
        Object[] objArr = this.f1815c;
        int i4 = this.f1816d;
        Object obj2 = objArr[i4 + i2];
        objArr[i4 + i2] = obj;
        return obj2;
    }

    public final List subList(int i2, int i3) {
        b bVar;
        int i4 = this.f1817f;
        if (i2 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        } else if (i2 <= i3) {
            Object[] objArr = this.f1815c;
            int i5 = this.f1816d + i2;
            int i6 = i3 - i2;
            boolean z2 = this.g;
            b bVar2 = this.f1819j;
            if (bVar2 == null) {
                bVar = this;
            } else {
                bVar = bVar2;
            }
            return new b(objArr, i5, i6, z2, this, bVar);
        } else {
            throw new IllegalArgumentException(com.google.common.math.a.f("fromIndex: ", i2, i3, " > toIndex: "));
        }
    }

    public final Object[] toArray() {
        Object[] objArr = this.f1815c;
        int i2 = this.f1817f;
        int i3 = this.f1816d;
        return e.J(objArr, i3, i2 + i3);
    }

    public final String toString() {
        Object[] objArr = this.f1815c;
        int i2 = this.f1817f;
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(objArr[this.f1816d + i3]);
        }
        sb.append("]");
        String sb2 = sb.toString();
        g.d(sb2, "sb.toString()");
        return sb2;
    }

    public final ListIterator listIterator(int i2) {
        int i3 = this.f1817f;
        if (i2 >= 0 && i2 <= i3) {
            return new a(this, i2);
        }
        throw new IndexOutOfBoundsException(com.google.common.math.a.f("index: ", i2, i3, ", size: "));
    }

    public final Object[] toArray(Object[] objArr) {
        g.e(objArr, "destination");
        int length = objArr.length;
        int i2 = this.f1817f;
        int i3 = this.f1816d;
        if (length < i2) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f1815c, i3, i2 + i3, objArr.getClass());
            g.d(copyOfRange, "copyOfRange(array, offse…h, destination.javaClass)");
            return copyOfRange;
        }
        e.H(this.f1815c, 0, objArr, i3, i2 + i3);
        int length2 = objArr.length;
        int i4 = this.f1817f;
        if (length2 > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }

    public b(Object[] objArr, int i2, int i3, boolean z2, b bVar, b bVar2) {
        this.f1815c = objArr;
        this.f1816d = i2;
        this.f1817f = i3;
        this.g = z2;
        this.f1818i = bVar;
        this.f1819j = bVar2;
    }

    public final boolean add(Object obj) {
        e();
        d(this.f1816d + this.f1817f, obj);
        return true;
    }

    public final boolean addAll(Collection collection) {
        g.e(collection, "elements");
        e();
        int size = collection.size();
        c(this.f1816d + this.f1817f, collection, size);
        return size > 0;
    }
}
