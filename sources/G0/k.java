package g0;

import f1.g;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final long[] f4951a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean[] f4952b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f4953c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4954d;

    public k(int i2) {
        this.f4951a = new long[i2];
        this.f4952b = new boolean[i2];
        this.f4953c = new int[i2];
    }

    public final int[] a() {
        boolean z2;
        synchronized (this) {
            try {
                if (!this.f4954d) {
                    return null;
                }
                long[] jArr = this.f4951a;
                int length = jArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = i3 + 1;
                    int i5 = 1;
                    if (jArr[i2] > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean[] zArr = this.f4952b;
                    if (z2 != zArr[i3]) {
                        int[] iArr = this.f4953c;
                        if (!z2) {
                            i5 = 2;
                        }
                        iArr[i3] = i5;
                    } else {
                        this.f4953c[i3] = 0;
                    }
                    zArr[i3] = z2;
                    i2++;
                    i3 = i4;
                }
                this.f4954d = false;
                int[] iArr2 = (int[]) this.f4953c.clone();
                return iArr2;
            } finally {
            }
        }
    }

    public final boolean b(int... iArr) {
        boolean z2;
        g.e(iArr, "tableIds");
        synchronized (this) {
            z2 = false;
            for (int i2 : iArr) {
                long[] jArr = this.f4951a;
                long j2 = jArr[i2];
                jArr[i2] = 1 + j2;
                if (j2 == 0) {
                    z2 = true;
                    this.f4954d = true;
                }
            }
        }
        return z2;
    }

    public final boolean c(int... iArr) {
        boolean z2;
        g.e(iArr, "tableIds");
        synchronized (this) {
            z2 = false;
            for (int i2 : iArr) {
                long[] jArr = this.f4951a;
                long j2 = jArr[i2];
                jArr[i2] = j2 - 1;
                if (j2 == 1) {
                    z2 = true;
                    this.f4954d = true;
                }
            }
        }
        return z2;
    }
}
