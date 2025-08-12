package U0;

import com.google.common.math.a;
import f1.g;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class d extends a {
    public static final Object[] g = new Object[0];

    /* renamed from: c  reason: collision with root package name */
    public int f1783c;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f1784d = g;

    /* renamed from: f  reason: collision with root package name */
    public int f1785f;

    public final int a() {
        return this.f1785f;
    }

    public final void add(int i2, Object obj) {
        int i3;
        int i4 = this.f1785f;
        if (i2 < 0 || i2 > i4) {
            throw new IndexOutOfBoundsException(a.f("index: ", i2, i4, ", size: "));
        } else if (i2 == i4) {
            addLast(obj);
        } else if (i2 == 0) {
            addFirst(obj);
        } else {
            d(i4 + 1);
            int f2 = f(this.f1783c + i2);
            int i5 = this.f1785f;
            if (i2 < ((i5 + 1) >> 1)) {
                if (f2 == 0) {
                    Object[] objArr = this.f1784d;
                    g.e(objArr, "<this>");
                    f2 = objArr.length;
                }
                int i6 = f2 - 1;
                int i7 = this.f1783c;
                if (i7 == 0) {
                    Object[] objArr2 = this.f1784d;
                    g.e(objArr2, "<this>");
                    i3 = objArr2.length - 1;
                } else {
                    i3 = i7 - 1;
                }
                int i8 = this.f1783c;
                Object[] objArr3 = this.f1784d;
                if (i6 >= i8) {
                    objArr3[i3] = objArr3[i8];
                    e.H(objArr3, i8, objArr3, i8 + 1, i6 + 1);
                } else {
                    e.H(objArr3, i8 - 1, objArr3, i8, objArr3.length);
                    Object[] objArr4 = this.f1784d;
                    objArr4[objArr4.length - 1] = objArr4[0];
                    e.H(objArr4, 0, objArr4, 1, i6 + 1);
                }
                this.f1784d[i6] = obj;
                this.f1783c = i3;
            } else {
                int f3 = f(i5 + this.f1783c);
                Object[] objArr5 = this.f1784d;
                if (f2 < f3) {
                    e.H(objArr5, f2 + 1, objArr5, f2, f3);
                } else {
                    e.H(objArr5, 1, objArr5, 0, f3);
                    Object[] objArr6 = this.f1784d;
                    objArr6[0] = objArr6[objArr6.length - 1];
                    e.H(objArr6, f2 + 1, objArr6, f2, objArr6.length - 1);
                }
                this.f1784d[f2] = obj;
            }
            this.f1785f++;
        }
    }

    public final boolean addAll(int i2, Collection collection) {
        g.e(collection, "elements");
        int i3 = this.f1785f;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(a.f("index: ", i2, i3, ", size: "));
        } else if (collection.isEmpty()) {
            return false;
        } else {
            int i4 = this.f1785f;
            if (i2 == i4) {
                return addAll(collection);
            }
            d(collection.size() + i4);
            int f2 = f(this.f1785f + this.f1783c);
            int f3 = f(this.f1783c + i2);
            int size = collection.size();
            if (i2 < ((this.f1785f + 1) >> 1)) {
                int i5 = this.f1783c;
                int i6 = i5 - size;
                if (f3 < i5) {
                    Object[] objArr = this.f1784d;
                    e.H(objArr, i6, objArr, i5, objArr.length);
                    Object[] objArr2 = this.f1784d;
                    if (size >= f3) {
                        e.H(objArr2, objArr2.length - size, objArr2, 0, f3);
                    } else {
                        e.H(objArr2, objArr2.length - size, objArr2, 0, size);
                        Object[] objArr3 = this.f1784d;
                        e.H(objArr3, 0, objArr3, size, f3);
                    }
                } else if (i6 >= 0) {
                    Object[] objArr4 = this.f1784d;
                    e.H(objArr4, i6, objArr4, i5, f3);
                } else {
                    Object[] objArr5 = this.f1784d;
                    i6 += objArr5.length;
                    int i7 = f3 - i5;
                    int length = objArr5.length - i6;
                    if (length >= i7) {
                        e.H(objArr5, i6, objArr5, i5, f3);
                    } else {
                        e.H(objArr5, i6, objArr5, i5, i5 + length);
                        Object[] objArr6 = this.f1784d;
                        e.H(objArr6, 0, objArr6, this.f1783c + length, f3);
                    }
                }
                this.f1783c = i6;
                f3 -= size;
                if (f3 < 0) {
                    f3 += this.f1784d.length;
                }
            } else {
                int i8 = f3 + size;
                if (f3 < f2) {
                    int i9 = size + f2;
                    Object[] objArr7 = this.f1784d;
                    if (i9 > objArr7.length) {
                        if (i8 >= objArr7.length) {
                            i8 -= objArr7.length;
                        } else {
                            int length2 = f2 - (i9 - objArr7.length);
                            e.H(objArr7, 0, objArr7, length2, f2);
                            Object[] objArr8 = this.f1784d;
                            e.H(objArr8, i8, objArr8, f3, length2);
                        }
                    }
                    e.H(objArr7, i8, objArr7, f3, f2);
                } else {
                    Object[] objArr9 = this.f1784d;
                    e.H(objArr9, size, objArr9, 0, f2);
                    Object[] objArr10 = this.f1784d;
                    if (i8 >= objArr10.length) {
                        e.H(objArr10, i8 - objArr10.length, objArr10, f3, objArr10.length);
                    } else {
                        e.H(objArr10, 0, objArr10, objArr10.length - size, objArr10.length);
                        Object[] objArr11 = this.f1784d;
                        e.H(objArr11, i8, objArr11, f3, objArr11.length - size);
                    }
                }
            }
            c(f3, collection);
            return true;
        }
    }

    public final void addFirst(Object obj) {
        d(this.f1785f + 1);
        int i2 = this.f1783c;
        if (i2 == 0) {
            Object[] objArr = this.f1784d;
            g.e(objArr, "<this>");
            i2 = objArr.length;
        }
        int i3 = i2 - 1;
        this.f1783c = i3;
        this.f1784d[i3] = obj;
        this.f1785f++;
    }

    public final void addLast(Object obj) {
        d(a() + 1);
        this.f1784d[f(a() + this.f1783c)] = obj;
        this.f1785f = a() + 1;
    }

    public final Object b(int i2) {
        int i3 = this.f1785f;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(a.f("index: ", i2, i3, ", size: "));
        } else if (i2 == g.H(this)) {
            return removeLast();
        } else {
            if (i2 == 0) {
                return removeFirst();
            }
            int f2 = f(this.f1783c + i2);
            Object[] objArr = this.f1784d;
            Object obj = objArr[f2];
            if (i2 < (this.f1785f >> 1)) {
                int i4 = this.f1783c;
                if (f2 >= i4) {
                    e.H(objArr, i4 + 1, objArr, i4, f2);
                } else {
                    e.H(objArr, 1, objArr, 0, f2);
                    Object[] objArr2 = this.f1784d;
                    objArr2[0] = objArr2[objArr2.length - 1];
                    int i5 = this.f1783c;
                    e.H(objArr2, i5 + 1, objArr2, i5, objArr2.length - 1);
                }
                Object[] objArr3 = this.f1784d;
                int i6 = this.f1783c;
                objArr3[i6] = null;
                this.f1783c = e(i6);
            } else {
                int f3 = f(g.H(this) + this.f1783c);
                Object[] objArr4 = this.f1784d;
                int i7 = f2 + 1;
                if (f2 <= f3) {
                    e.H(objArr4, f2, objArr4, i7, f3 + 1);
                } else {
                    e.H(objArr4, f2, objArr4, i7, objArr4.length);
                    Object[] objArr5 = this.f1784d;
                    objArr5[objArr5.length - 1] = objArr5[0];
                    e.H(objArr5, 0, objArr5, 1, f3 + 1);
                }
                this.f1784d[f3] = null;
            }
            this.f1785f--;
            return obj;
        }
    }

    public final void c(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f1784d.length;
        while (i2 < length && it.hasNext()) {
            this.f1784d[i2] = it.next();
            i2++;
        }
        int i3 = this.f1783c;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f1784d[i4] = it.next();
        }
        this.f1785f = collection.size() + a();
    }

    public final void clear() {
        int f2 = f(this.f1785f + this.f1783c);
        int i2 = this.f1783c;
        if (i2 < f2) {
            e.K(this.f1784d, (J0.a) null, i2, f2);
        } else if (!isEmpty()) {
            Object[] objArr = this.f1784d;
            Arrays.fill(objArr, this.f1783c, objArr.length, (Object) null);
            e.K(this.f1784d, (J0.a) null, 0, f2);
        }
        this.f1783c = 0;
        this.f1785f = 0;
    }

    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final void d(int i2) {
        if (i2 >= 0) {
            Object[] objArr = this.f1784d;
            if (i2 > objArr.length) {
                if (objArr == g) {
                    if (i2 < 10) {
                        i2 = 10;
                    }
                    this.f1784d = new Object[i2];
                    return;
                }
                int length = objArr.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                if (i3 - 2147483639 > 0) {
                    if (i2 > 2147483639) {
                        i3 = Integer.MAX_VALUE;
                    } else {
                        i3 = 2147483639;
                    }
                }
                Object[] objArr2 = new Object[i3];
                e.H(objArr, 0, objArr2, this.f1783c, objArr.length);
                Object[] objArr3 = this.f1784d;
                int length2 = objArr3.length;
                int i4 = this.f1783c;
                e.H(objArr3, length2 - i4, objArr2, 0, i4);
                this.f1783c = 0;
                this.f1784d = objArr2;
                return;
            }
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    public final int e(int i2) {
        Object[] objArr = this.f1784d;
        g.e(objArr, "<this>");
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public final int f(int i2) {
        Object[] objArr = this.f1784d;
        if (i2 >= objArr.length) {
            return i2 - objArr.length;
        }
        return i2;
    }

    public final Object get(int i2) {
        int a3 = a();
        if (i2 >= 0 && i2 < a3) {
            return this.f1784d[f(this.f1783c + i2)];
        }
        throw new IndexOutOfBoundsException(a.f("index: ", i2, a3, ", size: "));
    }

    public final int indexOf(Object obj) {
        int f2 = f(a() + this.f1783c);
        int i2 = this.f1783c;
        if (i2 < f2) {
            while (i2 < f2) {
                if (!g.a(obj, this.f1784d[i2])) {
                    i2++;
                }
            }
            return -1;
        } else if (i2 < f2) {
            return -1;
        } else {
            int length = this.f1784d.length;
            while (true) {
                if (i2 >= length) {
                    int i3 = 0;
                    while (i3 < f2) {
                        if (g.a(obj, this.f1784d[i3])) {
                            i2 = i3 + this.f1784d.length;
                        } else {
                            i3++;
                        }
                    }
                    return -1;
                } else if (g.a(obj, this.f1784d[i2])) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        return i2 - this.f1783c;
    }

    public final boolean isEmpty() {
        if (a() == 0) {
            return true;
        }
        return false;
    }

    public final int lastIndexOf(Object obj) {
        int i2;
        int f2 = f(this.f1785f + this.f1783c);
        int i3 = this.f1783c;
        if (i3 < f2) {
            i2 = f2 - 1;
            if (i3 <= i2) {
                while (!g.a(obj, this.f1784d[i2])) {
                    if (i2 != i3) {
                        i2--;
                    }
                }
            }
            return -1;
        }
        if (i3 > f2) {
            int i4 = f2 - 1;
            while (true) {
                if (-1 >= i4) {
                    Object[] objArr = this.f1784d;
                    g.e(objArr, "<this>");
                    int length = objArr.length - 1;
                    int i5 = this.f1783c;
                    if (i5 <= length) {
                        while (!g.a(obj, this.f1784d[i2])) {
                            if (i2 != i5) {
                                length = i2 - 1;
                            }
                        }
                    }
                } else if (g.a(obj, this.f1784d[i4])) {
                    i2 = i4 + this.f1784d.length;
                    break;
                } else {
                    i4--;
                }
            }
        }
        return -1;
        return i2 - this.f1783c;
    }

    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        b(indexOf);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean removeAll(java.util.Collection r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            f1.g.e(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0091
            java.lang.Object[] r0 = r11.f1784d
            int r0 = r0.length
            if (r0 != 0) goto L_0x0013
            goto L_0x0091
        L_0x0013:
            int r0 = r11.f1783c
            int r2 = r11.f1785f
            int r2 = r2 + r0
            int r0 = r11.f(r2)
            int r2 = r11.f1783c
            r3 = 1
            r4 = 0
            if (r2 >= r0) goto L_0x0042
            r5 = r2
        L_0x0023:
            if (r2 >= r0) goto L_0x003c
            java.lang.Object[] r6 = r11.f1784d
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            r7 = r7 ^ r3
            if (r7 == 0) goto L_0x0038
            java.lang.Object[] r7 = r11.f1784d
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x0039
        L_0x0038:
            r1 = r3
        L_0x0039:
            int r2 = r2 + 1
            goto L_0x0023
        L_0x003c:
            java.lang.Object[] r12 = r11.f1784d
            U0.e.K(r12, r4, r5, r0)
            goto L_0x0084
        L_0x0042:
            java.lang.Object[] r5 = r11.f1784d
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L_0x0047:
            if (r2 >= r5) goto L_0x0062
            java.lang.Object[] r8 = r11.f1784d
            r9 = r8[r2]
            r8[r2] = r4
            boolean r8 = r12.contains(r9)
            r8 = r8 ^ r3
            if (r8 == 0) goto L_0x005e
            java.lang.Object[] r8 = r11.f1784d
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x005f
        L_0x005e:
            r7 = r3
        L_0x005f:
            int r2 = r2 + 1
            goto L_0x0047
        L_0x0062:
            int r2 = r11.f(r6)
            r5 = r2
        L_0x0067:
            if (r1 >= r0) goto L_0x0083
            java.lang.Object[] r2 = r11.f1784d
            r6 = r2[r1]
            r2[r1] = r4
            boolean r2 = r12.contains(r6)
            r2 = r2 ^ r3
            if (r2 == 0) goto L_0x007f
            java.lang.Object[] r2 = r11.f1784d
            r2[r5] = r6
            int r5 = r11.e(r5)
            goto L_0x0080
        L_0x007f:
            r7 = r3
        L_0x0080:
            int r1 = r1 + 1
            goto L_0x0067
        L_0x0083:
            r1 = r7
        L_0x0084:
            if (r1 == 0) goto L_0x0091
            int r12 = r11.f1783c
            int r5 = r5 - r12
            if (r5 >= 0) goto L_0x008f
            java.lang.Object[] r12 = r11.f1784d
            int r12 = r12.length
            int r5 = r5 + r12
        L_0x008f:
            r11.f1785f = r5
        L_0x0091:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: U0.d.removeAll(java.util.Collection):boolean");
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            Object[] objArr = this.f1784d;
            int i2 = this.f1783c;
            Object obj = objArr[i2];
            objArr[i2] = null;
            this.f1783c = e(i2);
            this.f1785f = a() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            int f2 = f(g.H(this) + this.f1783c);
            Object[] objArr = this.f1784d;
            Object obj = objArr[f2];
            objArr[f2] = null;
            this.f1785f = a() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean retainAll(java.util.Collection r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            f1.g.e(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x008e
            java.lang.Object[] r0 = r11.f1784d
            int r0 = r0.length
            if (r0 != 0) goto L_0x0013
            goto L_0x008e
        L_0x0013:
            int r0 = r11.f1783c
            int r2 = r11.f1785f
            int r2 = r2 + r0
            int r0 = r11.f(r2)
            int r2 = r11.f1783c
            r3 = 1
            r4 = 0
            if (r2 >= r0) goto L_0x0041
            r5 = r2
        L_0x0023:
            if (r2 >= r0) goto L_0x003b
            java.lang.Object[] r6 = r11.f1784d
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 == 0) goto L_0x0037
            java.lang.Object[] r7 = r11.f1784d
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x0038
        L_0x0037:
            r1 = r3
        L_0x0038:
            int r2 = r2 + 1
            goto L_0x0023
        L_0x003b:
            java.lang.Object[] r12 = r11.f1784d
            U0.e.K(r12, r4, r5, r0)
            goto L_0x0081
        L_0x0041:
            java.lang.Object[] r5 = r11.f1784d
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L_0x0046:
            if (r2 >= r5) goto L_0x0060
            java.lang.Object[] r8 = r11.f1784d
            r9 = r8[r2]
            r8[r2] = r4
            boolean r8 = r12.contains(r9)
            if (r8 == 0) goto L_0x005c
            java.lang.Object[] r8 = r11.f1784d
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x005d
        L_0x005c:
            r7 = r3
        L_0x005d:
            int r2 = r2 + 1
            goto L_0x0046
        L_0x0060:
            int r2 = r11.f(r6)
            r5 = r2
        L_0x0065:
            if (r1 >= r0) goto L_0x0080
            java.lang.Object[] r2 = r11.f1784d
            r6 = r2[r1]
            r2[r1] = r4
            boolean r2 = r12.contains(r6)
            if (r2 == 0) goto L_0x007c
            java.lang.Object[] r2 = r11.f1784d
            r2[r5] = r6
            int r5 = r11.e(r5)
            goto L_0x007d
        L_0x007c:
            r7 = r3
        L_0x007d:
            int r1 = r1 + 1
            goto L_0x0065
        L_0x0080:
            r1 = r7
        L_0x0081:
            if (r1 == 0) goto L_0x008e
            int r12 = r11.f1783c
            int r5 = r5 - r12
            if (r5 >= 0) goto L_0x008c
            java.lang.Object[] r12 = r11.f1784d
            int r12 = r12.length
            int r5 = r5 + r12
        L_0x008c:
            r11.f1785f = r5
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: U0.d.retainAll(java.util.Collection):boolean");
    }

    public final Object set(int i2, Object obj) {
        int a3 = a();
        if (i2 < 0 || i2 >= a3) {
            throw new IndexOutOfBoundsException(a.f("index: ", i2, a3, ", size: "));
        }
        int f2 = f(this.f1783c + i2);
        Object[] objArr = this.f1784d;
        Object obj2 = objArr[f2];
        objArr[f2] = obj;
        return obj2;
    }

    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    public final Object[] toArray(Object[] objArr) {
        g.e(objArr, "array");
        int length = objArr.length;
        int i2 = this.f1785f;
        if (length < i2) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            g.c(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int f2 = f(this.f1785f + this.f1783c);
        int i3 = this.f1783c;
        if (i3 < f2) {
            e.I(this.f1784d, i3, objArr, f2, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f1784d;
            e.H(objArr2, 0, objArr, this.f1783c, objArr2.length);
            Object[] objArr3 = this.f1784d;
            e.H(objArr3, objArr3.length - this.f1783c, objArr, 0, f2);
        }
        int length2 = objArr.length;
        int i4 = this.f1785f;
        if (length2 > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }

    public final boolean addAll(Collection collection) {
        g.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        d(collection.size() + a());
        c(f(a() + this.f1783c), collection);
        return true;
    }

    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }
}
