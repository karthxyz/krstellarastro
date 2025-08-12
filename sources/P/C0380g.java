package p;

import U0.e;
import U0.f;
import f1.g;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import q.C0387a;

/* renamed from: p.g  reason: case insensitive filesystem */
public final class C0380g implements Collection, Set {

    /* renamed from: c  reason: collision with root package name */
    public int[] f5272c = C0387a.f5296a;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f5273d = C0387a.f5297b;

    /* renamed from: f  reason: collision with root package name */
    public int f5274f;

    public C0380g(int i2) {
        if (i2 > 0) {
            C0382i.a(this, i2);
        }
    }

    public final void a(int i2) {
        int i3 = this.f5274f;
        Object[] objArr = this.f5273d;
        Object obj = objArr[i2];
        if (i3 <= 1) {
            clear();
            return;
        }
        int i4 = i3 - 1;
        int[] iArr = this.f5272c;
        int i5 = 8;
        if (iArr.length <= 8 || i3 >= iArr.length / 3) {
            if (i2 < i4) {
                int i6 = i2 + 1;
                e.G(i2, i6, iArr, iArr, i3);
                Object[] objArr2 = this.f5273d;
                e.H(objArr2, i2, objArr2, i6, i3);
            }
            this.f5273d[i4] = null;
        } else {
            if (i3 > 8) {
                i5 = i3 + (i3 >> 1);
            }
            C0382i.a(this, i5);
            if (i2 > 0) {
                e.G(0, 0, iArr, this.f5272c, i2);
                e.I(objArr, 0, this.f5273d, i2, 6);
            }
            if (i2 < i4) {
                int i7 = i2 + 1;
                e.G(i2, i7, iArr, this.f5272c, i3);
                e.H(objArr, i2, this.f5273d, i7, i3);
            }
        }
        if (i3 == this.f5274f) {
            this.f5274f = i4;
            return;
        }
        throw new ConcurrentModificationException();
    }

    public final boolean add(Object obj) {
        int i2;
        int i3;
        boolean z2;
        int i4 = this.f5274f;
        if (obj == null) {
            i3 = C0382i.b(this, (Object) null, 0);
            i2 = 0;
        } else {
            int hashCode = obj.hashCode();
            i2 = hashCode;
            i3 = C0382i.b(this, obj, hashCode);
        }
        if (i3 >= 0) {
            return false;
        }
        int i5 = ~i3;
        int[] iArr = this.f5272c;
        if (i4 >= iArr.length) {
            int i6 = 8;
            if (i4 >= 8) {
                i6 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i6 = 4;
            }
            Object[] objArr = this.f5273d;
            C0382i.a(this, i6);
            if (i4 == this.f5274f) {
                int[] iArr2 = this.f5272c;
                if (iArr2.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    e.G(0, 0, iArr, iArr2, iArr.length);
                    e.I(objArr, 0, this.f5273d, objArr.length, 6);
                }
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i4) {
            int[] iArr3 = this.f5272c;
            int i7 = i5 + 1;
            e.G(i7, i5, iArr3, iArr3, i4);
            Object[] objArr2 = this.f5273d;
            e.H(objArr2, i7, objArr2, i5, i4);
        }
        int i8 = this.f5274f;
        if (i4 == i8) {
            int[] iArr4 = this.f5272c;
            if (i5 < iArr4.length) {
                iArr4[i5] = i2;
                this.f5273d[i5] = obj;
                this.f5274f = i8 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean addAll(Collection collection) {
        g.e(collection, "elements");
        int size = collection.size() + this.f5274f;
        int i2 = this.f5274f;
        int[] iArr = this.f5272c;
        boolean z2 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f5273d;
            C0382i.a(this, size);
            int i3 = this.f5274f;
            if (i3 > 0) {
                e.G(0, 0, iArr, this.f5272c, i3);
                e.I(objArr, 0, this.f5273d, this.f5274f, 6);
            }
        }
        if (this.f5274f == i2) {
            for (Object add : collection) {
                z2 |= add(add);
            }
            return z2;
        }
        throw new ConcurrentModificationException();
    }

    public final void clear() {
        if (this.f5274f != 0) {
            this.f5272c = C0387a.f5296a;
            this.f5273d = C0387a.f5297b;
            this.f5274f = 0;
        }
        if (this.f5274f != 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean contains(Object obj) {
        int i2;
        if (obj == null) {
            i2 = C0382i.b(this, (Object) null, 0);
        } else {
            i2 = C0382i.b(this, obj, obj.hashCode());
        }
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        g.e(collection, "elements");
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f5274f == ((Set) obj).size()) {
            try {
                int i2 = this.f5274f;
                int i3 = 0;
                while (i3 < i2) {
                    if (((Set) obj).contains(this.f5273d[i3])) {
                        i3++;
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f5272c;
        int i2 = this.f5274f;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    public final boolean isEmpty() {
        if (this.f5274f <= 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return new C0375b(this);
    }

    public final boolean remove(Object obj) {
        int i2;
        if (obj == null) {
            i2 = C0382i.b(this, (Object) null, 0);
        } else {
            i2 = C0382i.b(this, obj, obj.hashCode());
        }
        if (i2 < 0) {
            return false;
        }
        a(i2);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        g.e(collection, "elements");
        boolean z2 = false;
        for (Object remove : collection) {
            z2 |= remove(remove);
        }
        return z2;
    }

    public final boolean retainAll(Collection collection) {
        g.e(collection, "elements");
        boolean z2 = false;
        for (int i2 = this.f5274f - 1; -1 < i2; i2--) {
            if (!f.M(collection, this.f5273d[i2])) {
                a(i2);
                z2 = true;
            }
        }
        return z2;
    }

    public final int size() {
        return this.f5274f;
    }

    public final Object[] toArray() {
        return e.J(this.f5273d, 0, this.f5274f);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f5274f * 14);
        sb.append('{');
        int i2 = this.f5274f;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f5273d[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        g.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final Object[] toArray(Object[] objArr) {
        g.e(objArr, "array");
        int i2 = this.f5274f;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        } else if (objArr.length > i2) {
            objArr[i2] = null;
        }
        e.H(this.f5273d, 0, objArr, 0, this.f5274f);
        return objArr;
    }
}
