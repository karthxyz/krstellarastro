package s;

import H0.D;
import java.util.Arrays;

public final class e extends b {

    /* renamed from: f  reason: collision with root package name */
    public g[] f5377f;
    public g[] g;

    /* renamed from: h  reason: collision with root package name */
    public int f5378h;

    /* renamed from: i  reason: collision with root package name */
    public C0.e f5379i;

    public final g d(boolean[] zArr) {
        int i2 = -1;
        for (int i3 = 0; i3 < this.f5378h; i3++) {
            g[] gVarArr = this.f5377f;
            g gVar = gVarArr[i3];
            if (!zArr[gVar.f5382d]) {
                C0.e eVar = this.f5379i;
                eVar.f127d = gVar;
                int i4 = 8;
                if (i2 != -1) {
                    g gVar2 = gVarArr[i2];
                    while (true) {
                        if (i4 < 0) {
                            break;
                        }
                        float f2 = gVar2.f5387p[i4];
                        float f3 = ((g) eVar.f127d).f5387p[i4];
                        if (f3 == f2) {
                            i4--;
                        } else if (f3 >= f2) {
                        }
                    }
                } else {
                    while (true) {
                        if (i4 < 0) {
                            break;
                        }
                        float f4 = ((g) eVar.f127d).f5387p[i4];
                        if (f4 > 0.0f) {
                            break;
                        } else if (f4 < 0.0f) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                }
                i2 = i3;
            }
        }
        if (i2 == -1) {
            return null;
        }
        return this.f5377f[i2];
    }

    public final boolean e() {
        if (this.f5378h == 0) {
            return true;
        }
        return false;
    }

    public final void i(c cVar, b bVar, boolean z2) {
        b bVar2 = bVar;
        g gVar = bVar2.f5357a;
        if (gVar != null) {
            a aVar = bVar2.f5360d;
            int f2 = aVar.f();
            for (int i2 = 0; i2 < f2; i2++) {
                g g2 = aVar.g(i2);
                float h2 = aVar.h(i2);
                C0.e eVar = this.f5379i;
                eVar.f127d = g2;
                boolean z3 = g2.f5381c;
                float[] fArr = gVar.f5387p;
                if (z3) {
                    boolean z4 = true;
                    for (int i3 = 0; i3 < 9; i3++) {
                        float[] fArr2 = ((g) eVar.f127d).f5387p;
                        float f3 = (fArr[i3] * h2) + fArr2[i3];
                        fArr2[i3] = f3;
                        if (Math.abs(f3) < 1.0E-4f) {
                            ((g) eVar.f127d).f5387p[i3] = 0.0f;
                        } else {
                            z4 = false;
                        }
                    }
                    if (z4) {
                        ((e) eVar.f128f).k((g) eVar.f127d);
                    }
                } else {
                    for (int i4 = 0; i4 < 9; i4++) {
                        float f4 = fArr[i4];
                        if (f4 != 0.0f) {
                            float f5 = f4 * h2;
                            if (Math.abs(f5) < 1.0E-4f) {
                                f5 = 0.0f;
                            }
                            ((g) eVar.f127d).f5387p[i4] = f5;
                        } else {
                            ((g) eVar.f127d).f5387p[i4] = 0.0f;
                        }
                    }
                    j(g2);
                }
                this.f5358b = (bVar2.f5358b * h2) + this.f5358b;
            }
            k(gVar);
        }
    }

    public final void j(g gVar) {
        int i2;
        int i3 = this.f5378h + 1;
        g[] gVarArr = this.f5377f;
        if (i3 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f5377f = gVarArr2;
            this.g = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.f5377f;
        int i4 = this.f5378h;
        gVarArr3[i4] = gVar;
        int i5 = i4 + 1;
        this.f5378h = i5;
        if (i5 > 1 && gVarArr3[i4].f5382d > gVar.f5382d) {
            int i6 = 0;
            while (true) {
                i2 = this.f5378h;
                if (i6 >= i2) {
                    break;
                }
                this.g[i6] = this.f5377f[i6];
                i6++;
            }
            Arrays.sort(this.g, 0, i2, new D(8));
            for (int i7 = 0; i7 < this.f5378h; i7++) {
                this.f5377f[i7] = this.g[i7];
            }
        }
        gVar.f5381c = true;
        gVar.a(this);
    }

    public final void k(g gVar) {
        int i2 = 0;
        while (i2 < this.f5378h) {
            if (this.f5377f[i2] == gVar) {
                while (true) {
                    int i3 = this.f5378h;
                    if (i2 < i3 - 1) {
                        g[] gVarArr = this.f5377f;
                        int i4 = i2 + 1;
                        gVarArr[i2] = gVarArr[i4];
                        i2 = i4;
                    } else {
                        this.f5378h = i3 - 1;
                        gVar.f5381c = false;
                        return;
                    }
                }
            } else {
                i2++;
            }
        }
    }

    public final String toString() {
        String str = " goal -> (" + this.f5358b + ") : ";
        for (int i2 = 0; i2 < this.f5378h; i2++) {
            g gVar = this.f5377f[i2];
            C0.e eVar = this.f5379i;
            eVar.f127d = gVar;
            str = str + eVar + " ";
        }
        return str;
    }
}
