package s;

import java.util.Arrays;

public final class g implements Comparable {

    /* renamed from: c  reason: collision with root package name */
    public boolean f5381c;

    /* renamed from: d  reason: collision with root package name */
    public int f5382d = -1;

    /* renamed from: f  reason: collision with root package name */
    public int f5383f = -1;
    public int g = 0;

    /* renamed from: i  reason: collision with root package name */
    public float f5384i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5385j = false;

    /* renamed from: o  reason: collision with root package name */
    public final float[] f5386o = new float[9];

    /* renamed from: p  reason: collision with root package name */
    public final float[] f5387p = new float[9];

    /* renamed from: q  reason: collision with root package name */
    public b[] f5388q = new b[16];

    /* renamed from: r  reason: collision with root package name */
    public int f5389r = 0;

    /* renamed from: s  reason: collision with root package name */
    public int f5390s = 0;

    /* renamed from: t  reason: collision with root package name */
    public int f5391t;

    public g(int i2) {
        this.f5391t = i2;
    }

    public final void a(b bVar) {
        int i2 = 0;
        while (true) {
            int i3 = this.f5389r;
            if (i2 >= i3) {
                b[] bVarArr = this.f5388q;
                if (i3 >= bVarArr.length) {
                    this.f5388q = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f5388q;
                int i4 = this.f5389r;
                bVarArr2[i4] = bVar;
                this.f5389r = i4 + 1;
                return;
            } else if (this.f5388q[i2] != bVar) {
                i2++;
            } else {
                return;
            }
        }
    }

    public final void b(b bVar) {
        int i2 = this.f5389r;
        int i3 = 0;
        while (i3 < i2) {
            if (this.f5388q[i3] == bVar) {
                while (i3 < i2 - 1) {
                    b[] bVarArr = this.f5388q;
                    int i4 = i3 + 1;
                    bVarArr[i3] = bVarArr[i4];
                    i3 = i4;
                }
                this.f5389r--;
                return;
            }
            i3++;
        }
    }

    public final void c() {
        this.f5391t = 5;
        this.g = 0;
        this.f5382d = -1;
        this.f5383f = -1;
        this.f5384i = 0.0f;
        this.f5385j = false;
        int i2 = this.f5389r;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f5388q[i3] = null;
        }
        this.f5389r = 0;
        this.f5390s = 0;
        this.f5381c = false;
        Arrays.fill(this.f5387p, 0.0f);
    }

    public final int compareTo(Object obj) {
        return this.f5382d - ((g) obj).f5382d;
    }

    public final void d(c cVar, float f2) {
        this.f5384i = f2;
        this.f5385j = true;
        int i2 = this.f5389r;
        this.f5383f = -1;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f5388q[i3].h(cVar, this, false);
        }
        this.f5389r = 0;
    }

    public final void e(c cVar, b bVar) {
        int i2 = this.f5389r;
        for (int i3 = 0; i3 < i2; i3++) {
            this.f5388q[i3].i(cVar, bVar, false);
        }
        this.f5389r = 0;
    }

    public final String toString() {
        return "" + this.f5382d;
    }
}
