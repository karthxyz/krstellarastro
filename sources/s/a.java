package s;

import C0.m;
import java.util.Arrays;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public int f5348a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final b f5349b;

    /* renamed from: c  reason: collision with root package name */
    public final m f5350c;

    /* renamed from: d  reason: collision with root package name */
    public int f5351d = 8;

    /* renamed from: e  reason: collision with root package name */
    public int[] f5352e = new int[8];

    /* renamed from: f  reason: collision with root package name */
    public int[] f5353f = new int[8];
    public float[] g = new float[8];

    /* renamed from: h  reason: collision with root package name */
    public int f5354h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f5355i = -1;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5356j = false;

    public a(b bVar, m mVar) {
        this.f5349b = bVar;
        this.f5350c = mVar;
    }

    public final void a(g gVar, float f2, boolean z2) {
        if (f2 <= -0.001f || f2 >= 0.001f) {
            int i2 = this.f5354h;
            b bVar = this.f5349b;
            if (i2 == -1) {
                this.f5354h = 0;
                this.g[0] = f2;
                this.f5352e[0] = gVar.f5382d;
                this.f5353f[0] = -1;
                gVar.f5390s++;
                gVar.a(bVar);
                this.f5348a++;
                if (!this.f5356j) {
                    int i3 = this.f5355i + 1;
                    this.f5355i = i3;
                    int[] iArr = this.f5352e;
                    if (i3 >= iArr.length) {
                        this.f5356j = true;
                        this.f5355i = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = 0;
            int i5 = -1;
            while (i2 != -1 && i4 < this.f5348a) {
                int i6 = this.f5352e[i2];
                int i7 = gVar.f5382d;
                if (i6 == i7) {
                    float[] fArr = this.g;
                    float f3 = fArr[i2] + f2;
                    if (f3 > -0.001f && f3 < 0.001f) {
                        f3 = 0.0f;
                    }
                    fArr[i2] = f3;
                    if (f3 == 0.0f) {
                        if (i2 == this.f5354h) {
                            this.f5354h = this.f5353f[i2];
                        } else {
                            int[] iArr2 = this.f5353f;
                            iArr2[i5] = iArr2[i2];
                        }
                        if (z2) {
                            gVar.b(bVar);
                        }
                        if (this.f5356j) {
                            this.f5355i = i2;
                        }
                        gVar.f5390s--;
                        this.f5348a--;
                        return;
                    }
                    return;
                }
                if (i6 < i7) {
                    i5 = i2;
                }
                i2 = this.f5353f[i2];
                i4++;
            }
            int i8 = this.f5355i;
            int i9 = i8 + 1;
            if (this.f5356j) {
                int[] iArr3 = this.f5352e;
                if (iArr3[i8] != -1) {
                    i8 = iArr3.length;
                }
            } else {
                i8 = i9;
            }
            int[] iArr4 = this.f5352e;
            if (i8 >= iArr4.length && this.f5348a < iArr4.length) {
                int i10 = 0;
                while (true) {
                    int[] iArr5 = this.f5352e;
                    if (i10 >= iArr5.length) {
                        break;
                    } else if (iArr5[i10] == -1) {
                        i8 = i10;
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            int[] iArr6 = this.f5352e;
            if (i8 >= iArr6.length) {
                i8 = iArr6.length;
                int i11 = this.f5351d * 2;
                this.f5351d = i11;
                this.f5356j = false;
                this.f5355i = i8 - 1;
                this.g = Arrays.copyOf(this.g, i11);
                this.f5352e = Arrays.copyOf(this.f5352e, this.f5351d);
                this.f5353f = Arrays.copyOf(this.f5353f, this.f5351d);
            }
            this.f5352e[i8] = gVar.f5382d;
            this.g[i8] = f2;
            int[] iArr7 = this.f5353f;
            if (i5 != -1) {
                iArr7[i8] = iArr7[i5];
                iArr7[i5] = i8;
            } else {
                iArr7[i8] = this.f5354h;
                this.f5354h = i8;
            }
            gVar.f5390s++;
            gVar.a(bVar);
            this.f5348a++;
            if (!this.f5356j) {
                this.f5355i++;
            }
            int i12 = this.f5355i;
            int[] iArr8 = this.f5352e;
            if (i12 >= iArr8.length) {
                this.f5356j = true;
                this.f5355i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i2 = this.f5354h;
        int i3 = 0;
        while (i2 != -1 && i3 < this.f5348a) {
            g gVar = ((g[]) this.f5350c.f147d)[this.f5352e[i2]];
            if (gVar != null) {
                gVar.b(this.f5349b);
            }
            i2 = this.f5353f[i2];
            i3++;
        }
        this.f5354h = -1;
        this.f5355i = -1;
        this.f5356j = false;
        this.f5348a = 0;
    }

    public final boolean c(g gVar) {
        int i2 = this.f5354h;
        if (i2 == -1) {
            return false;
        }
        int i3 = 0;
        while (i2 != -1 && i3 < this.f5348a) {
            if (this.f5352e[i2] == gVar.f5382d) {
                return true;
            }
            i2 = this.f5353f[i2];
            i3++;
        }
        return false;
    }

    public final void d(float f2) {
        int i2 = this.f5354h;
        int i3 = 0;
        while (i2 != -1 && i3 < this.f5348a) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] / f2;
            i2 = this.f5353f[i2];
            i3++;
        }
    }

    public final float e(g gVar) {
        int i2 = this.f5354h;
        int i3 = 0;
        while (i2 != -1 && i3 < this.f5348a) {
            if (this.f5352e[i2] == gVar.f5382d) {
                return this.g[i2];
            }
            i2 = this.f5353f[i2];
            i3++;
        }
        return 0.0f;
    }

    public final int f() {
        return this.f5348a;
    }

    public final g g(int i2) {
        int i3 = this.f5354h;
        int i4 = 0;
        while (i3 != -1 && i4 < this.f5348a) {
            if (i4 == i2) {
                return ((g[]) this.f5350c.f147d)[this.f5352e[i3]];
            }
            i3 = this.f5353f[i3];
            i4++;
        }
        return null;
    }

    public final float h(int i2) {
        int i3 = this.f5354h;
        int i4 = 0;
        while (i3 != -1 && i4 < this.f5348a) {
            if (i4 == i2) {
                return this.g[i3];
            }
            i3 = this.f5353f[i3];
            i4++;
        }
        return 0.0f;
    }

    public final void i() {
        int i2 = this.f5354h;
        int i3 = 0;
        while (i2 != -1 && i3 < this.f5348a) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] * -1.0f;
            i2 = this.f5353f[i2];
            i3++;
        }
    }

    public final void j(g gVar, float f2) {
        if (f2 == 0.0f) {
            k(gVar, true);
            return;
        }
        int i2 = this.f5354h;
        b bVar = this.f5349b;
        if (i2 == -1) {
            this.f5354h = 0;
            this.g[0] = f2;
            this.f5352e[0] = gVar.f5382d;
            this.f5353f[0] = -1;
            gVar.f5390s++;
            gVar.a(bVar);
            this.f5348a++;
            if (!this.f5356j) {
                int i3 = this.f5355i + 1;
                this.f5355i = i3;
                int[] iArr = this.f5352e;
                if (i3 >= iArr.length) {
                    this.f5356j = true;
                    this.f5355i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = 0;
        int i5 = -1;
        while (i2 != -1 && i4 < this.f5348a) {
            int i6 = this.f5352e[i2];
            int i7 = gVar.f5382d;
            if (i6 == i7) {
                this.g[i2] = f2;
                return;
            }
            if (i6 < i7) {
                i5 = i2;
            }
            i2 = this.f5353f[i2];
            i4++;
        }
        int i8 = this.f5355i;
        int i9 = i8 + 1;
        if (this.f5356j) {
            int[] iArr2 = this.f5352e;
            if (iArr2[i8] != -1) {
                i8 = iArr2.length;
            }
        } else {
            i8 = i9;
        }
        int[] iArr3 = this.f5352e;
        if (i8 >= iArr3.length && this.f5348a < iArr3.length) {
            int i10 = 0;
            while (true) {
                int[] iArr4 = this.f5352e;
                if (i10 >= iArr4.length) {
                    break;
                } else if (iArr4[i10] == -1) {
                    i8 = i10;
                    break;
                } else {
                    i10++;
                }
            }
        }
        int[] iArr5 = this.f5352e;
        if (i8 >= iArr5.length) {
            i8 = iArr5.length;
            int i11 = this.f5351d * 2;
            this.f5351d = i11;
            this.f5356j = false;
            this.f5355i = i8 - 1;
            this.g = Arrays.copyOf(this.g, i11);
            this.f5352e = Arrays.copyOf(this.f5352e, this.f5351d);
            this.f5353f = Arrays.copyOf(this.f5353f, this.f5351d);
        }
        this.f5352e[i8] = gVar.f5382d;
        this.g[i8] = f2;
        int[] iArr6 = this.f5353f;
        if (i5 != -1) {
            iArr6[i8] = iArr6[i5];
            iArr6[i5] = i8;
        } else {
            iArr6[i8] = this.f5354h;
            this.f5354h = i8;
        }
        gVar.f5390s++;
        gVar.a(bVar);
        int i12 = this.f5348a + 1;
        this.f5348a = i12;
        if (!this.f5356j) {
            this.f5355i++;
        }
        int[] iArr7 = this.f5352e;
        if (i12 >= iArr7.length) {
            this.f5356j = true;
        }
        if (this.f5355i >= iArr7.length) {
            this.f5356j = true;
            this.f5355i = iArr7.length - 1;
        }
    }

    public final float k(g gVar, boolean z2) {
        int i2 = this.f5354h;
        if (i2 == -1) {
            return 0.0f;
        }
        int i3 = 0;
        int i4 = -1;
        while (i2 != -1 && i3 < this.f5348a) {
            if (this.f5352e[i2] == gVar.f5382d) {
                if (i2 == this.f5354h) {
                    this.f5354h = this.f5353f[i2];
                } else {
                    int[] iArr = this.f5353f;
                    iArr[i4] = iArr[i2];
                }
                if (z2) {
                    gVar.b(this.f5349b);
                }
                gVar.f5390s--;
                this.f5348a--;
                this.f5352e[i2] = -1;
                if (this.f5356j) {
                    this.f5355i = i2;
                }
                return this.g[i2];
            }
            i3++;
            i4 = i2;
            i2 = this.f5353f[i2];
        }
        return 0.0f;
    }

    public final float l(b bVar, boolean z2) {
        float e2 = e(bVar.f5357a);
        k(bVar.f5357a, z2);
        a aVar = bVar.f5360d;
        int f2 = aVar.f();
        for (int i2 = 0; i2 < f2; i2++) {
            g g2 = aVar.g(i2);
            a(g2, aVar.e(g2) * e2, z2);
        }
        return e2;
    }

    public final String toString() {
        int i2 = this.f5354h;
        String str = "";
        int i3 = 0;
        while (i2 != -1 && i3 < this.f5348a) {
            StringBuilder b3 = f.b(com.google.common.math.a.g(str, " -> "));
            b3.append(this.g[i2]);
            b3.append(" : ");
            StringBuilder b4 = f.b(b3.toString());
            b4.append(((g[]) this.f5350c.f147d)[this.f5352e[i2]]);
            str = b4.toString();
            i2 = this.f5353f[i2];
            i3++;
        }
        return str;
    }
}
