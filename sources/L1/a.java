package l1;

import f1.g;
import i1.c;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class a implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public int f5223c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f5224d;

    /* renamed from: f  reason: collision with root package name */
    public int f5225f;
    public c g;

    /* renamed from: i  reason: collision with root package name */
    public int f5226i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ b f5227j;

    public a(b bVar) {
        this.f5227j = bVar;
        int i2 = bVar.f5229b;
        int length = bVar.f5228a.length();
        if (length >= 0) {
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 > length) {
                i2 = length;
            }
            this.f5224d = i2;
            this.f5225f = i2;
            return;
        }
        throw new IllegalArgumentException(A.a.p("Cannot coerce value to an empty range: maximum ", length, " is less than minimum 0."));
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [i1.a] */
    /* JADX WARNING: type inference failed for: r4v2, types: [i1.a] */
    /* JADX WARNING: type inference failed for: r0v9, types: [i1.a] */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0019, code lost:
        if (r6 < r3) goto L_0x001b;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.f5225f
            r1 = 0
            if (r0 >= 0) goto L_0x000c
            r7.f5223c = r1
            r0 = 0
            r7.g = r0
            goto L_0x0083
        L_0x000c:
            l1.b r2 = r7.f5227j
            int r3 = r2.f5230c
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L_0x001b
            int r6 = r7.f5226i
            int r6 = r6 + r5
            r7.f5226i = r6
            if (r6 >= r3) goto L_0x0023
        L_0x001b:
            java.lang.CharSequence r3 = r2.f5228a
            int r3 = r3.length()
            if (r0 <= r3) goto L_0x0035
        L_0x0023:
            i1.c r0 = new i1.c
            int r1 = r7.f5224d
            java.lang.CharSequence r2 = r2.f5228a
            int r2 = l1.k.I(r2)
            r0.<init>(r1, r2, r5)
        L_0x0030:
            r7.g = r0
            r7.f5225f = r4
            goto L_0x0081
        L_0x0035:
            e1.p r0 = r2.f5231d
            java.lang.CharSequence r3 = r2.f5228a
            int r6 = r7.f5225f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.e(r3, r6)
            T0.d r0 = (T0.d) r0
            if (r0 != 0) goto L_0x0055
            i1.c r0 = new i1.c
            int r1 = r7.f5224d
            java.lang.CharSequence r2 = r2.f5228a
            int r2 = l1.k.I(r2)
            r0.<init>(r1, r2, r5)
            goto L_0x0030
        L_0x0055:
            java.lang.Object r2 = r0.f1769c
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f1770d
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.f5224d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 > r4) goto L_0x006e
            i1.c r3 = i1.c.g
            goto L_0x0076
        L_0x006e:
            i1.c r4 = new i1.c
            int r6 = r2 + -1
            r4.<init>(r3, r6, r5)
            r3 = r4
        L_0x0076:
            r7.g = r3
            int r2 = r2 + r0
            r7.f5224d = r2
            if (r0 != 0) goto L_0x007e
            r1 = r5
        L_0x007e:
            int r2 = r2 + r1
            r7.f5225f = r2
        L_0x0081:
            r7.f5223c = r5
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.a.a():void");
    }

    public final boolean hasNext() {
        if (this.f5223c == -1) {
            a();
        }
        if (this.f5223c == 1) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (this.f5223c == -1) {
            a();
        }
        if (this.f5223c != 0) {
            c cVar = this.g;
            g.c(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.g = null;
            this.f5223c = -1;
            return cVar;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
