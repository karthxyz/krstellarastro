package p;

import A.a;
import U0.e;
import f1.g;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import q.C0387a;

/* renamed from: p.k  reason: case insensitive filesystem */
public class C0384k {

    /* renamed from: c  reason: collision with root package name */
    public int[] f5280c;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f5281d;

    /* renamed from: f  reason: collision with root package name */
    public int f5282f;

    public C0384k() {
        this(0);
    }

    public final int a(Object obj) {
        int i2 = this.f5282f * 2;
        Object[] objArr = this.f5281d;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (g.a(obj, objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i2) {
        int i3 = this.f5282f;
        int[] iArr = this.f5280c;
        if (iArr.length < i2) {
            int[] copyOf = Arrays.copyOf(iArr, i2);
            g.d(copyOf, "copyOf(this, newSize)");
            this.f5280c = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5281d, i2 * 2);
            g.d(copyOf2, "copyOf(this, newSize)");
            this.f5281d = copyOf2;
        }
        if (this.f5282f != i3) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i2, Object obj) {
        int i3 = this.f5282f;
        if (i3 == 0) {
            return -1;
        }
        int a3 = C0387a.a(i3, i2, this.f5280c);
        if (a3 < 0 || g.a(obj, this.f5281d[a3 << 1])) {
            return a3;
        }
        int i4 = a3 + 1;
        while (i4 < i3 && this.f5280c[i4] == i2) {
            if (g.a(obj, this.f5281d[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        int i5 = a3 - 1;
        while (i5 >= 0 && this.f5280c[i5] == i2) {
            if (g.a(obj, this.f5281d[i5 << 1])) {
                return i5;
            }
            i5--;
        }
        return ~i4;
    }

    public final void clear() {
        if (this.f5282f > 0) {
            this.f5280c = C0387a.f5296a;
            this.f5281d = C0387a.f5297b;
            this.f5282f = 0;
        }
        if (this.f5282f > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        if (d(obj) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        if (a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d(Object obj) {
        if (obj == null) {
            return e();
        }
        return c(obj.hashCode(), obj);
    }

    public final int e() {
        int i2 = this.f5282f;
        if (i2 == 0) {
            return -1;
        }
        int a3 = C0387a.a(i2, 0, this.f5280c);
        if (a3 < 0 || this.f5281d[a3 << 1] == null) {
            return a3;
        }
        int i3 = a3 + 1;
        while (i3 < i2 && this.f5280c[i3] == 0) {
            if (this.f5281d[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        int i4 = a3 - 1;
        while (i4 >= 0 && this.f5280c[i4] == 0) {
            if (this.f5281d[i4 << 1] == null) {
                return i4;
            }
            i4--;
        }
        return ~i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C0384k) {
                int i2 = this.f5282f;
                if (i2 != ((C0384k) obj).f5282f) {
                    return false;
                }
                C0384k kVar = (C0384k) obj;
                for (int i3 = 0; i3 < i2; i3++) {
                    Object f2 = f(i3);
                    Object i4 = i(i3);
                    Object obj2 = kVar.get(f2);
                    if (i4 == null) {
                        if (obj2 != null || !kVar.containsKey(f2)) {
                            return false;
                        }
                    } else if (!g.a(i4, obj2)) {
                        return false;
                    }
                }
                return true;
            } else if (!(obj instanceof Map) || this.f5282f != ((Map) obj).size()) {
                return false;
            } else {
                int i5 = this.f5282f;
                for (int i6 = 0; i6 < i5; i6++) {
                    Object f3 = f(i6);
                    Object i7 = i(i6);
                    Object obj3 = ((Map) obj).get(f3);
                    if (i7 == null) {
                        if (obj3 != null || !((Map) obj).containsKey(f3)) {
                            return false;
                        }
                    } else if (!g.a(i7, obj3)) {
                        return false;
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i2) {
        if (i2 >= 0 && i2 < this.f5282f) {
            return this.f5281d[i2 << 1];
        }
        throw new IllegalArgumentException(a.n(i2, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final Object g(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f5282f)) {
            throw new IllegalArgumentException(a.n(i2, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.f5281d;
        int i4 = i2 << 1;
        Object obj = objArr[i4 + 1];
        if (i3 <= 1) {
            clear();
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f5280c;
            int i6 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i2 < i5) {
                    int i7 = i2 + 1;
                    e.G(i2, i7, iArr, iArr, i3);
                    Object[] objArr2 = this.f5281d;
                    e.H(objArr2, i4, objArr2, i7 << 1, i3 << 1);
                }
                Object[] objArr3 = this.f5281d;
                int i8 = i5 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                if (i3 > 8) {
                    i6 = i3 + (i3 >> 1);
                }
                int[] copyOf = Arrays.copyOf(iArr, i6);
                g.d(copyOf, "copyOf(this, newSize)");
                this.f5280c = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f5281d, i6 << 1);
                g.d(copyOf2, "copyOf(this, newSize)");
                this.f5281d = copyOf2;
                if (i3 == this.f5282f) {
                    if (i2 > 0) {
                        e.G(0, 0, iArr, this.f5280c, i2);
                        e.H(objArr, 0, this.f5281d, 0, i4);
                    }
                    if (i2 < i5) {
                        int i9 = i2 + 1;
                        e.G(i2, i9, iArr, this.f5280c, i3);
                        e.H(objArr, i4, this.f5281d, i9 << 1, i3 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            if (i3 == this.f5282f) {
                this.f5282f = i5;
            } else {
                throw new ConcurrentModificationException();
            }
        }
        return obj;
    }

    public Object get(Object obj) {
        int d2 = d(obj);
        if (d2 >= 0) {
            return this.f5281d[(d2 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d2 = d(obj);
        if (d2 >= 0) {
            return this.f5281d[(d2 << 1) + 1];
        }
        return obj2;
    }

    public final Object h(int i2, Object obj) {
        if (i2 < 0 || i2 >= this.f5282f) {
            throw new IllegalArgumentException(a.n(i2, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i3 = (i2 << 1) + 1;
        Object[] objArr = this.f5281d;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    public final int hashCode() {
        int i2;
        int[] iArr = this.f5280c;
        Object[] objArr = this.f5281d;
        int i3 = this.f5282f;
        int i4 = 1;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            Object obj = objArr[i4];
            int i7 = iArr[i5];
            if (obj != null) {
                i2 = obj.hashCode();
            } else {
                i2 = 0;
            }
            i6 += i2 ^ i7;
            i5++;
            i4 += 2;
        }
        return i6;
    }

    public final Object i(int i2) {
        if (i2 >= 0 && i2 < this.f5282f) {
            return this.f5281d[(i2 << 1) + 1];
        }
        throw new IllegalArgumentException(a.n(i2, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final boolean isEmpty() {
        if (this.f5282f <= 0) {
            return true;
        }
        return false;
    }

    public final Object put(Object obj, Object obj2) {
        int i2;
        int i3;
        int i4 = this.f5282f;
        if (obj != null) {
            i2 = obj.hashCode();
        } else {
            i2 = 0;
        }
        if (obj != null) {
            i3 = c(i2, obj);
        } else {
            i3 = e();
        }
        if (i3 >= 0) {
            int i5 = (i3 << 1) + 1;
            Object[] objArr = this.f5281d;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        int i6 = ~i3;
        int[] iArr = this.f5280c;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i7);
            g.d(copyOf, "copyOf(this, newSize)");
            this.f5280c = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5281d, i7 << 1);
            g.d(copyOf2, "copyOf(this, newSize)");
            this.f5281d = copyOf2;
            if (i4 != this.f5282f) {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr2 = this.f5280c;
            int i8 = i6 + 1;
            e.G(i8, i6, iArr2, iArr2, i4);
            Object[] objArr2 = this.f5281d;
            e.H(objArr2, i8 << 1, objArr2, i6 << 1, this.f5282f << 1);
        }
        int i9 = this.f5282f;
        if (i4 == i9) {
            int[] iArr3 = this.f5280c;
            if (i6 < iArr3.length) {
                iArr3[i6] = i2;
                Object[] objArr3 = this.f5281d;
                int i10 = i6 << 1;
                objArr3[i10] = obj;
                objArr3[i10 + 1] = obj2;
                this.f5282f = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 == null) {
            return put(obj, obj2);
        }
        return obj3;
    }

    public Object remove(Object obj) {
        int d2 = d(obj);
        if (d2 >= 0) {
            return g(d2);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d2 = d(obj);
        if (d2 >= 0) {
            return h(d2, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f5282f;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5282f * 28);
        sb.append('{');
        int i2 = this.f5282f;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object f2 = f(i3);
            if (f2 != sb) {
                sb.append(f2);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object i4 = i(i3);
            if (i4 != sb) {
                sb.append(i4);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        g.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public C0384k(int i2) {
        this.f5280c = i2 == 0 ? C0387a.f5296a : new int[i2];
        this.f5281d = i2 == 0 ? C0387a.f5297b : new Object[(i2 << 1)];
    }

    public final boolean remove(Object obj, Object obj2) {
        int d2 = d(obj);
        if (d2 < 0 || !g.a(obj2, i(d2))) {
            return false;
        }
        g(d2);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d2 = d(obj);
        if (d2 < 0 || !g.a(obj2, i(d2))) {
            return false;
        }
        h(d2, obj3);
        return true;
    }
}
