package V0;

import a.C0073a;
import f1.g;
import i1.a;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class e implements Map, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public Object[] f1825c = new Object[8];

    /* renamed from: d  reason: collision with root package name */
    public Object[] f1826d = null;

    /* renamed from: f  reason: collision with root package name */
    public int[] f1827f = new int[8];
    public int[] g;

    /* renamed from: i  reason: collision with root package name */
    public int f1828i;

    /* renamed from: j  reason: collision with root package name */
    public int f1829j;

    /* renamed from: o  reason: collision with root package name */
    public int f1830o;

    /* renamed from: p  reason: collision with root package name */
    public int f1831p;

    /* renamed from: q  reason: collision with root package name */
    public f f1832q;

    /* renamed from: r  reason: collision with root package name */
    public g f1833r;

    /* renamed from: s  reason: collision with root package name */
    public f f1834s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1835t;

    public e() {
        int highestOneBit = Integer.highestOneBit(24);
        this.g = new int[highestOneBit];
        this.f1828i = 2;
        this.f1829j = 0;
        this.f1830o = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }

    public final int a(Object obj) {
        b();
        while (true) {
            int h2 = h(obj);
            int i2 = this.f1828i * 2;
            int length = this.g.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.g;
                int i4 = iArr[h2];
                if (i4 <= 0) {
                    int i5 = this.f1829j;
                    Object[] objArr = this.f1825c;
                    if (i5 >= objArr.length) {
                        e(1);
                    } else {
                        int i6 = i5 + 1;
                        this.f1829j = i6;
                        objArr[i5] = obj;
                        this.f1827f[i5] = h2;
                        iArr[h2] = i6;
                        this.f1831p++;
                        if (i3 > this.f1828i) {
                            this.f1828i = i3;
                        }
                        return i5;
                    }
                } else if (g.a(this.f1825c[i4 - 1], obj)) {
                    return -i4;
                } else {
                    i3++;
                    if (i3 > i2) {
                        i(this.g.length * 2);
                        break;
                    }
                    int i7 = h2 - 1;
                    if (h2 == 0) {
                        h2 = this.g.length - 1;
                    } else {
                        h2 = i7;
                    }
                }
            }
        }
    }

    public final void b() {
        if (this.f1835t) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean c(Collection collection) {
        g.e(collection, "m");
        for (Object next : collection) {
            if (next != null) {
                try {
                    if (!d((Map.Entry) next)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final void clear() {
        int i2;
        int i3;
        b();
        boolean z2 = true;
        int i4 = new a(0, this.f1829j - 1, 1).f5102d;
        if (i4 < 0) {
            z2 = false;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = i4;
        }
        while (z2) {
            if (i2 != i4) {
                i3 = i2 + 1;
            } else if (z2) {
                i3 = i2;
                z2 = false;
            } else {
                throw new NoSuchElementException();
            }
            int[] iArr = this.f1827f;
            int i5 = iArr[i2];
            if (i5 >= 0) {
                this.g[i5] = 0;
                iArr[i2] = -1;
            }
            i2 = i3;
        }
        C0073a.x(this.f1825c, 0, this.f1829j);
        Object[] objArr = this.f1826d;
        if (objArr != null) {
            C0073a.x(objArr, 0, this.f1829j);
        }
        this.f1831p = 0;
        this.f1829j = 0;
    }

    public final boolean containsKey(Object obj) {
        if (f(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsValue(Object obj) {
        if (g(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean d(Map.Entry entry) {
        g.e(entry, "entry");
        int f2 = f(entry.getKey());
        if (f2 < 0) {
            return false;
        }
        Object[] objArr = this.f1826d;
        g.b(objArr);
        return g.a(objArr[f2], entry.getValue());
    }

    public final void e(int i2) {
        Object[] objArr;
        Object[] objArr2 = this.f1825c;
        int length = objArr2.length;
        int i3 = this.f1829j;
        int i4 = length - i3;
        int i5 = i3 - this.f1831p;
        if (i4 >= i2 || i4 + i5 < i2 || i5 < objArr2.length / 4) {
            int i6 = i3 + i2;
            if (i6 < 0) {
                throw new OutOfMemoryError();
            } else if (i6 > objArr2.length) {
                int length2 = (objArr2.length * 3) / 2;
                if (i6 <= length2) {
                    i6 = length2;
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i6);
                g.d(copyOf, "copyOf(this, newSize)");
                this.f1825c = copyOf;
                Object[] objArr3 = this.f1826d;
                if (objArr3 != null) {
                    objArr = Arrays.copyOf(objArr3, i6);
                    g.d(objArr, "copyOf(this, newSize)");
                } else {
                    objArr = null;
                }
                this.f1826d = objArr;
                int[] copyOf2 = Arrays.copyOf(this.f1827f, i6);
                g.d(copyOf2, "copyOf(this, newSize)");
                this.f1827f = copyOf2;
                if (i6 < 1) {
                    i6 = 1;
                }
                int highestOneBit = Integer.highestOneBit(i6 * 3);
                if (highestOneBit > this.g.length) {
                    i(highestOneBit);
                }
            }
        } else {
            i(this.g.length);
        }
    }

    public final Set entrySet() {
        f fVar = this.f1834s;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 0);
        this.f1834s = fVar2;
        return fVar2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f1831p != map.size() || !c(map.entrySet())) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final int f(Object obj) {
        int h2 = h(obj);
        int i2 = this.f1828i;
        while (true) {
            int i3 = this.g[h2];
            if (i3 == 0) {
                return -1;
            }
            if (i3 > 0) {
                int i4 = i3 - 1;
                if (g.a(this.f1825c[i4], obj)) {
                    return i4;
                }
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            int i5 = h2 - 1;
            if (h2 == 0) {
                h2 = this.g.length - 1;
            } else {
                h2 = i5;
            }
        }
    }

    public final int g(Object obj) {
        int i2 = this.f1829j;
        while (true) {
            i2--;
            if (i2 < 0) {
                return -1;
            }
            if (this.f1827f[i2] >= 0) {
                Object[] objArr = this.f1826d;
                g.b(objArr);
                if (g.a(objArr[i2], obj)) {
                    return i2;
                }
            }
        }
    }

    public final Object get(Object obj) {
        int f2 = f(obj);
        if (f2 < 0) {
            return null;
        }
        Object[] objArr = this.f1826d;
        g.b(objArr);
        return objArr[f2];
    }

    public final int h(Object obj) {
        int i2;
        if (obj != null) {
            i2 = obj.hashCode();
        } else {
            i2 = 0;
        }
        return (i2 * -1640531527) >>> this.f1830o;
    }

    public final int hashCode() {
        int i2;
        int i3;
        c cVar = new c(this, 0);
        int i4 = 0;
        while (cVar.hasNext()) {
            int i5 = cVar.f1821d;
            e eVar = cVar.f1820c;
            if (i5 < eVar.f1829j) {
                cVar.f1821d = i5 + 1;
                cVar.f1822f = i5;
                Object obj = eVar.f1825c[i5];
                if (obj != null) {
                    i2 = obj.hashCode();
                } else {
                    i2 = 0;
                }
                Object[] objArr = eVar.f1826d;
                g.b(objArr);
                Object obj2 = objArr[cVar.f1822f];
                if (obj2 != null) {
                    i3 = obj2.hashCode();
                } else {
                    i3 = 0;
                }
                cVar.a();
                i4 += i2 ^ i3;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0065, code lost:
        r3[r0] = r7;
        r6.f1827f[r2] = r0;
        r2 = r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(int r7) {
        /*
            r6 = this;
            int r0 = r6.f1829j
            int r1 = r6.f1831p
            r2 = 0
            if (r0 <= r1) goto L_0x0034
            java.lang.Object[] r0 = r6.f1826d
            r1 = r2
            r3 = r1
        L_0x000b:
            int r4 = r6.f1829j
            if (r1 >= r4) goto L_0x0026
            int[] r4 = r6.f1827f
            r4 = r4[r1]
            if (r4 < 0) goto L_0x0023
            java.lang.Object[] r4 = r6.f1825c
            r5 = r4[r1]
            r4[r3] = r5
            if (r0 == 0) goto L_0x0021
            r4 = r0[r1]
            r0[r3] = r4
        L_0x0021:
            int r3 = r3 + 1
        L_0x0023:
            int r1 = r1 + 1
            goto L_0x000b
        L_0x0026:
            java.lang.Object[] r1 = r6.f1825c
            a.C0073a.x(r1, r3, r4)
            if (r0 == 0) goto L_0x0032
            int r1 = r6.f1829j
            a.C0073a.x(r0, r3, r1)
        L_0x0032:
            r6.f1829j = r3
        L_0x0034:
            int[] r0 = r6.g
            int r1 = r0.length
            if (r7 == r1) goto L_0x0046
            int[] r0 = new int[r7]
            r6.g = r0
            int r7 = java.lang.Integer.numberOfLeadingZeros(r7)
            int r7 = r7 + 1
            r6.f1830o = r7
            goto L_0x004f
        L_0x0046:
            int r7 = r0.length
            java.lang.String r1 = "<this>"
            f1.g.e(r0, r1)
            java.util.Arrays.fill(r0, r2, r7, r2)
        L_0x004f:
            int r7 = r6.f1829j
            if (r2 >= r7) goto L_0x0083
            int r7 = r2 + 1
            java.lang.Object[] r0 = r6.f1825c
            r0 = r0[r2]
            int r0 = r6.h(r0)
            int r1 = r6.f1828i
        L_0x005f:
            int[] r3 = r6.g
            r4 = r3[r0]
            if (r4 != 0) goto L_0x006d
            r3[r0] = r7
            int[] r1 = r6.f1827f
            r1[r2] = r0
            r2 = r7
            goto L_0x004f
        L_0x006d:
            int r1 = r1 + -1
            if (r1 < 0) goto L_0x007b
            int r4 = r0 + -1
            if (r0 != 0) goto L_0x0079
            int r0 = r3.length
            int r0 = r0 + -1
            goto L_0x005f
        L_0x0079:
            r0 = r4
            goto L_0x005f
        L_0x007b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r7.<init>(r0)
            throw r7
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: V0.e.i(int):void");
    }

    public final boolean isEmpty() {
        if (this.f1831p == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0062 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f1825c
            java.lang.String r1 = "<this>"
            f1.g.e(r0, r1)
            r1 = 0
            r0[r12] = r1
            int[] r0 = r11.f1827f
            r0 = r0[r12]
            int r1 = r11.f1828i
            int r1 = r1 * 2
            int[] r2 = r11.g
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L_0x001a
            r1 = r2
        L_0x001a:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L_0x001e:
            int r5 = r0 + -1
            if (r0 != 0) goto L_0x0028
            int[] r0 = r11.g
            int r0 = r0.length
            int r0 = r0 + -1
            goto L_0x0029
        L_0x0028:
            r0 = r5
        L_0x0029:
            int r4 = r4 + 1
            int r5 = r11.f1828i
            r6 = -1
            if (r4 <= r5) goto L_0x0035
            int[] r0 = r11.g
            r0[r1] = r2
            goto L_0x0066
        L_0x0035:
            int[] r5 = r11.g
            r7 = r5[r0]
            if (r7 != 0) goto L_0x003e
            r5[r1] = r2
            goto L_0x0066
        L_0x003e:
            if (r7 >= 0) goto L_0x0045
            r5[r1] = r6
        L_0x0042:
            r1 = r0
            r4 = r2
            goto L_0x005f
        L_0x0045:
            java.lang.Object[] r5 = r11.f1825c
            int r8 = r7 + -1
            r5 = r5[r8]
            int r5 = r11.h(r5)
            int r5 = r5 - r0
            int[] r9 = r11.g
            int r10 = r9.length
            int r10 = r10 + -1
            r5 = r5 & r10
            if (r5 < r4) goto L_0x005f
            r9[r1] = r7
            int[] r4 = r11.f1827f
            r4[r8] = r1
            goto L_0x0042
        L_0x005f:
            int r3 = r3 + r6
            if (r3 >= 0) goto L_0x001e
            int[] r0 = r11.g
            r0[r1] = r6
        L_0x0066:
            int[] r0 = r11.f1827f
            r0[r12] = r6
            int r12 = r11.f1831p
            int r12 = r12 + r6
            r11.f1831p = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: V0.e.j(int):void");
    }

    public final Set keySet() {
        f fVar = this.f1832q;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 1);
        this.f1832q = fVar2;
        return fVar2;
    }

    public final Object put(Object obj, Object obj2) {
        b();
        int a3 = a(obj);
        Object[] objArr = this.f1826d;
        if (objArr == null) {
            int length = this.f1825c.length;
            if (length >= 0) {
                objArr = new Object[length];
                this.f1826d = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
        }
        if (a3 < 0) {
            int i2 = (-a3) - 1;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        objArr[a3] = obj2;
        return null;
    }

    public final void putAll(Map map) {
        g.e(map, "from");
        b();
        Set<Map.Entry> entrySet = map.entrySet();
        if (!entrySet.isEmpty()) {
            e(entrySet.size());
            for (Map.Entry entry : entrySet) {
                int a3 = a(entry.getKey());
                Object[] objArr = this.f1826d;
                if (objArr == null) {
                    int length = this.f1825c.length;
                    if (length >= 0) {
                        objArr = new Object[length];
                        this.f1826d = objArr;
                    } else {
                        throw new IllegalArgumentException("capacity must be non-negative.".toString());
                    }
                }
                if (a3 >= 0) {
                    objArr[a3] = entry.getValue();
                } else {
                    int i2 = (-a3) - 1;
                    if (!g.a(entry.getValue(), objArr[i2])) {
                        objArr[i2] = entry.getValue();
                    }
                }
            }
        }
    }

    public final Object remove(Object obj) {
        b();
        int f2 = f(obj);
        if (f2 < 0) {
            f2 = -1;
        } else {
            j(f2);
        }
        if (f2 < 0) {
            return null;
        }
        Object[] objArr = this.f1826d;
        g.b(objArr);
        Object obj2 = objArr[f2];
        objArr[f2] = null;
        return obj2;
    }

    public final int size() {
        return this.f1831p;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f1831p * 3) + 2);
        sb.append("{");
        c cVar = new c(this, 0);
        int i2 = 0;
        while (cVar.hasNext()) {
            if (i2 > 0) {
                sb.append(", ");
            }
            int i3 = cVar.f1821d;
            e eVar = cVar.f1820c;
            if (i3 < eVar.f1829j) {
                cVar.f1821d = i3 + 1;
                cVar.f1822f = i3;
                Object obj = eVar.f1825c[i3];
                if (g.a(obj, eVar)) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj);
                }
                sb.append('=');
                Object[] objArr = eVar.f1826d;
                g.b(objArr);
                Object obj2 = objArr[cVar.f1822f];
                if (g.a(obj2, eVar)) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj2);
                }
                cVar.a();
                i2++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb.append("}");
        String sb2 = sb.toString();
        g.d(sb2, "sb.toString()");
        return sb2;
    }

    public final Collection values() {
        g gVar = this.f1833r;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f1833r = gVar2;
        return gVar2;
    }
}
