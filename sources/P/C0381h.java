package p;

import A.a;
import U0.e;
import f1.g;
import java.util.Arrays;
import q.C0387a;

/* renamed from: p.h  reason: case insensitive filesystem */
public final class C0381h implements Cloneable {

    /* renamed from: c  reason: collision with root package name */
    public /* synthetic */ boolean f5275c;

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ long[] f5276d;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object[] f5277f;
    public /* synthetic */ int g;

    public C0381h() {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 80;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (80 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 8;
        this.f5276d = new long[i5];
        this.f5277f = new Object[i5];
    }

    public final void b(Long l2, long j2) {
        int i2 = this.g;
        if (i2 == 0 || j2 > this.f5276d[i2 - 1]) {
            if (this.f5275c) {
                long[] jArr = this.f5276d;
                if (i2 >= jArr.length) {
                    Object[] objArr = this.f5277f;
                    int i3 = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        Object obj = objArr[i4];
                        if (obj != C0382i.f5278a) {
                            if (i4 != i3) {
                                jArr[i3] = jArr[i4];
                                objArr[i3] = obj;
                                objArr[i4] = null;
                            }
                            i3++;
                        }
                    }
                    this.f5275c = false;
                    this.g = i3;
                }
            }
            int i5 = this.g;
            if (i5 >= this.f5276d.length) {
                int i6 = (i5 + 1) * 8;
                int i7 = 4;
                while (true) {
                    if (i7 >= 32) {
                        break;
                    }
                    int i8 = (1 << i7) - 12;
                    if (i6 <= i8) {
                        i6 = i8;
                        break;
                    }
                    i7++;
                }
                int i9 = i6 / 8;
                long[] copyOf = Arrays.copyOf(this.f5276d, i9);
                g.d(copyOf, "copyOf(this, newSize)");
                this.f5276d = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f5277f, i9);
                g.d(copyOf2, "copyOf(this, newSize)");
                this.f5277f = copyOf2;
            }
            this.f5276d[i5] = j2;
            this.f5277f[i5] = l2;
            this.g = i5 + 1;
            return;
        }
        v(j2, l2);
    }

    public final void clear() {
        int i2 = this.g;
        Object[] objArr = this.f5277f;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.g = 0;
        this.f5275c = false;
    }

    /* renamed from: h */
    public final C0381h clone() {
        Object clone = super.clone();
        g.c(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C0381h hVar = (C0381h) clone;
        hVar.f5276d = (long[]) this.f5276d.clone();
        hVar.f5277f = (Object[]) this.f5277f.clone();
        return hVar;
    }

    public final Object r(long j2) {
        Object obj;
        int b3 = C0387a.b(this.f5276d, this.g, j2);
        if (b3 < 0 || (obj = this.f5277f[b3]) == C0382i.f5278a) {
            return null;
        }
        return obj;
    }

    public final Object s(long j2) {
        Object obj;
        int b3 = C0387a.b(this.f5276d, this.g, j2);
        if (b3 < 0 || (obj = this.f5277f[b3]) == C0382i.f5278a) {
            return -1L;
        }
        return obj;
    }

    public final int t(long j2) {
        if (this.f5275c) {
            int i2 = this.g;
            long[] jArr = this.f5276d;
            Object[] objArr = this.f5277f;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != C0382i.f5278a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f5275c = false;
            this.g = i3;
        }
        return C0387a.b(this.f5276d, this.g, j2);
    }

    public final String toString() {
        if (x() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.g * 28);
        sb.append('{');
        int i2 = this.g;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(u(i3));
            sb.append('=');
            Object y2 = y(i3);
            if (y2 != sb) {
                sb.append(y2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        g.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final long u(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.g)) {
            throw new IllegalArgumentException(a.n(i2, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f5275c) {
            long[] jArr = this.f5276d;
            Object[] objArr = this.f5277f;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != C0382i.f5278a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f5275c = false;
            this.g = i4;
        }
        return this.f5276d[i2];
    }

    public final void v(long j2, Object obj) {
        int b3 = C0387a.b(this.f5276d, this.g, j2);
        if (b3 >= 0) {
            this.f5277f[b3] = obj;
            return;
        }
        int i2 = ~b3;
        int i3 = this.g;
        Object obj2 = C0382i.f5278a;
        if (i2 < i3) {
            Object[] objArr = this.f5277f;
            if (objArr[i2] == obj2) {
                this.f5276d[i2] = j2;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f5275c) {
            long[] jArr = this.f5276d;
            if (i3 >= jArr.length) {
                Object[] objArr2 = this.f5277f;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj3 = objArr2[i5];
                    if (obj3 != obj2) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr2[i4] = obj3;
                            objArr2[i5] = null;
                        }
                        i4++;
                    }
                }
                this.f5275c = false;
                this.g = i4;
                i2 = ~C0387a.b(this.f5276d, i4, j2);
            }
        }
        int i6 = this.g;
        if (i6 >= this.f5276d.length) {
            int i7 = (i6 + 1) * 8;
            int i8 = 4;
            while (true) {
                if (i8 >= 32) {
                    break;
                }
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
                i8++;
            }
            int i10 = i7 / 8;
            long[] copyOf = Arrays.copyOf(this.f5276d, i10);
            g.d(copyOf, "copyOf(this, newSize)");
            this.f5276d = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5277f, i10);
            g.d(copyOf2, "copyOf(this, newSize)");
            this.f5277f = copyOf2;
        }
        int i11 = this.g - i2;
        if (i11 != 0) {
            long[] jArr2 = this.f5276d;
            int i12 = i2 + 1;
            g.e(jArr2, "<this>");
            System.arraycopy(jArr2, i2, jArr2, i12, i11);
            Object[] objArr3 = this.f5277f;
            e.H(objArr3, i12, objArr3, i2, this.g);
        }
        this.f5276d[i2] = j2;
        this.f5277f[i2] = obj;
        this.g++;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r4 = r2.f5277f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(long r3) {
        /*
            r2 = this;
            long[] r0 = r2.f5276d
            int r1 = r2.g
            int r3 = q.C0387a.b(r0, r1, r3)
            if (r3 < 0) goto L_0x0017
            java.lang.Object[] r4 = r2.f5277f
            r0 = r4[r3]
            java.lang.Object r1 = p.C0382i.f5278a
            if (r0 == r1) goto L_0x0017
            r4[r3] = r1
            r3 = 1
            r2.f5275c = r3
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C0381h.w(long):void");
    }

    public final int x() {
        if (this.f5275c) {
            int i2 = this.g;
            long[] jArr = this.f5276d;
            Object[] objArr = this.f5277f;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != C0382i.f5278a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f5275c = false;
            this.g = i3;
        }
        return this.g;
    }

    public final Object y(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.g)) {
            throw new IllegalArgumentException(a.n(i2, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f5275c) {
            long[] jArr = this.f5276d;
            Object[] objArr = this.f5277f;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != C0382i.f5278a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f5275c = false;
            this.g = i4;
        }
        return this.f5277f[i2];
    }
}
