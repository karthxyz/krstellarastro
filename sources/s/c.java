package s;

import C0.e;
import C0.m;
import J.d;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;
import u.C0417c;

public final class c {

    /* renamed from: q  reason: collision with root package name */
    public static boolean f5362q = false;

    /* renamed from: a  reason: collision with root package name */
    public int f5363a = 1000;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5364b = false;

    /* renamed from: c  reason: collision with root package name */
    public int f5365c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final e f5366d;

    /* renamed from: e  reason: collision with root package name */
    public int f5367e = 32;

    /* renamed from: f  reason: collision with root package name */
    public int f5368f = 32;
    public b[] g = new b[32];

    /* renamed from: h  reason: collision with root package name */
    public boolean f5369h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean[] f5370i = new boolean[32];

    /* renamed from: j  reason: collision with root package name */
    public int f5371j = 1;

    /* renamed from: k  reason: collision with root package name */
    public int f5372k = 0;

    /* renamed from: l  reason: collision with root package name */
    public int f5373l = 32;

    /* renamed from: m  reason: collision with root package name */
    public final m f5374m;
    public g[] n = new g[1000];

    /* renamed from: o  reason: collision with root package name */
    public int f5375o = 0;

    /* renamed from: p  reason: collision with root package name */
    public b f5376p;

    /* JADX WARNING: type inference failed for: r2v2, types: [s.b, s.e] */
    public c() {
        s();
        m mVar = new m(13);
        mVar.f145b = new d();
        mVar.f146c = new d();
        mVar.f147d = new g[32];
        this.f5374m = mVar;
        ? bVar = new b(mVar);
        bVar.f5377f = new g[UserVerificationMethods.USER_VERIFY_PATTERN];
        bVar.g = new g[UserVerificationMethods.USER_VERIFY_PATTERN];
        bVar.f5378h = 0;
        bVar.f5379i = new e((e) bVar);
        this.f5366d = bVar;
        this.f5376p = new b(mVar);
    }

    public static int n(C0417c cVar) {
        g gVar = cVar.f5533i;
        if (gVar != null) {
            return (int) (gVar.f5384i + 0.5f);
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: s.g} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final s.g a(int r6) {
        /*
            r5 = this;
            C0.m r0 = r5.f5374m
            java.lang.Object r0 = r0.f146c
            J.d r0 = (J.d) r0
            int r1 = r0.f1649b
            r2 = 0
            if (r1 <= 0) goto L_0x0016
            int r1 = r1 + -1
            java.lang.Object[] r3 = r0.f1648a
            r4 = r3[r1]
            r3[r1] = r2
            r0.f1649b = r1
            r2 = r4
        L_0x0016:
            s.g r2 = (s.g) r2
            if (r2 != 0) goto L_0x0022
            s.g r2 = new s.g
            r2.<init>(r6)
        L_0x001f:
            r2.f5391t = r6
            goto L_0x0026
        L_0x0022:
            r2.c()
            goto L_0x001f
        L_0x0026:
            int r6 = r5.f5375o
            int r0 = r5.f5363a
            if (r6 < r0) goto L_0x003a
            int r0 = r0 * 2
            r5.f5363a = r0
            s.g[] r6 = r5.n
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            s.g[] r6 = (s.g[]) r6
            r5.n = r6
        L_0x003a:
            s.g[] r6 = r5.n
            int r0 = r5.f5375o
            int r1 = r0 + 1
            r5.f5375o = r1
            r6[r0] = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s.c.a(int):s.g");
    }

    public final void b(g gVar, g gVar2, int i2, float f2, g gVar3, g gVar4, int i3, int i4) {
        int i5;
        float f3;
        b l2 = l();
        if (gVar2 == gVar3) {
            l2.f5360d.j(gVar, 1.0f);
            l2.f5360d.j(gVar4, 1.0f);
            l2.f5360d.j(gVar2, -2.0f);
        } else {
            if (f2 == 0.5f) {
                l2.f5360d.j(gVar, 1.0f);
                l2.f5360d.j(gVar2, -1.0f);
                l2.f5360d.j(gVar3, -1.0f);
                l2.f5360d.j(gVar4, 1.0f);
                if (i2 > 0 || i3 > 0) {
                    i5 = (-i2) + i3;
                }
            } else if (f2 <= 0.0f) {
                l2.f5360d.j(gVar, -1.0f);
                l2.f5360d.j(gVar2, 1.0f);
                f3 = (float) i2;
                l2.f5358b = f3;
            } else if (f2 >= 1.0f) {
                l2.f5360d.j(gVar4, -1.0f);
                l2.f5360d.j(gVar3, 1.0f);
                i5 = -i3;
            } else {
                float f4 = 1.0f - f2;
                l2.f5360d.j(gVar, f4 * 1.0f);
                l2.f5360d.j(gVar2, f4 * -1.0f);
                l2.f5360d.j(gVar3, -1.0f * f2);
                l2.f5360d.j(gVar4, 1.0f * f2);
                if (i2 > 0 || i3 > 0) {
                    l2.f5358b = (((float) i3) * f2) + (((float) (-i2)) * f4);
                }
            }
            f3 = (float) i5;
            l2.f5358b = f3;
        }
        if (i4 != 8) {
            l2.a(this, i4);
        }
        c(l2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b9, code lost:
        if (r5.f5390s <= 1) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00c6, code lost:
        if (r5.f5390s <= 1) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00db, code lost:
        if (r5.f5390s <= 1) goto L_0x00f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00e8, code lost:
        if (r5.f5390s <= 1) goto L_0x00f1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:135:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(s.b r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r0.f5372k
            r3 = 1
            int r2 = r2 + r3
            int r4 = r0.f5373l
            if (r2 >= r4) goto L_0x0013
            int r2 = r0.f5371j
            int r2 = r2 + r3
            int r4 = r0.f5368f
            if (r2 < r4) goto L_0x0016
        L_0x0013:
            r16.o()
        L_0x0016:
            boolean r2 = r1.f5361e
            if (r2 != 0) goto L_0x01a8
            s.b[] r2 = r0.g
            int r2 = r2.length
            r4 = -1
            if (r2 != 0) goto L_0x0021
            goto L_0x007d
        L_0x0021:
            r2 = 0
        L_0x0022:
            if (r2 != 0) goto L_0x006d
            s.a r6 = r1.f5360d
            int r6 = r6.f()
            r7 = 0
        L_0x002b:
            java.util.ArrayList r8 = r1.f5359c
            if (r7 >= r6) goto L_0x0044
            s.a r9 = r1.f5360d
            s.g r9 = r9.g(r7)
            int r10 = r9.f5383f
            if (r10 != r4) goto L_0x003e
            boolean r10 = r9.f5385j
            if (r10 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r8.add(r9)
        L_0x0041:
            int r7 = r7 + 1
            goto L_0x002b
        L_0x0044:
            int r6 = r8.size()
            if (r6 <= 0) goto L_0x006b
            r7 = 0
        L_0x004b:
            if (r7 >= r6) goto L_0x0067
            java.lang.Object r9 = r8.get(r7)
            s.g r9 = (s.g) r9
            boolean r10 = r9.f5385j
            if (r10 == 0) goto L_0x005b
            r1.h(r0, r9, r3)
            goto L_0x0064
        L_0x005b:
            s.b[] r10 = r0.g
            int r9 = r9.f5383f
            r9 = r10[r9]
            r1.i(r0, r9, r3)
        L_0x0064:
            int r7 = r7 + 1
            goto L_0x004b
        L_0x0067:
            r8.clear()
            goto L_0x0022
        L_0x006b:
            r2 = r3
            goto L_0x0022
        L_0x006d:
            s.g r2 = r1.f5357a
            if (r2 == 0) goto L_0x007d
            s.a r2 = r1.f5360d
            int r2 = r2.f()
            if (r2 != 0) goto L_0x007d
            r1.f5361e = r3
            r0.f5364b = r3
        L_0x007d:
            boolean r2 = r17.e()
            if (r2 == 0) goto L_0x0084
            return
        L_0x0084:
            float r2 = r1.f5358b
            r6 = 0
            int r7 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r7 >= 0) goto L_0x0095
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r2 * r7
            r1.f5358b = r2
            s.a r2 = r1.f5360d
            r2.i()
        L_0x0095:
            s.a r2 = r1.f5360d
            int r2 = r2.f()
            r7 = 0
            r11 = r6
            r13 = r11
            r9 = r7
            r10 = r9
            r8 = 0
            r12 = 0
            r14 = 0
        L_0x00a3:
            if (r8 >= r2) goto L_0x00f7
            s.a r15 = r1.f5360d
            float r15 = r15.h(r8)
            s.a r5 = r1.f5360d
            s.g r5 = r5.g(r8)
            int r4 = r5.f5391t
            if (r4 != r3) goto L_0x00d1
            if (r9 != 0) goto L_0x00c0
            int r4 = r5.f5390s
            if (r4 > r3) goto L_0x00bc
            goto L_0x00cf
        L_0x00bc:
            r12 = 0
        L_0x00bd:
            r9 = r5
            r11 = r15
            goto L_0x00f3
        L_0x00c0:
            int r4 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r4 <= 0) goto L_0x00c9
            int r4 = r5.f5390s
            if (r4 > r3) goto L_0x00bc
            goto L_0x00cf
        L_0x00c9:
            if (r12 != 0) goto L_0x00f3
            int r4 = r5.f5390s
            if (r4 > r3) goto L_0x00f3
        L_0x00cf:
            r12 = r3
            goto L_0x00bd
        L_0x00d1:
            if (r9 != 0) goto L_0x00f3
            int r4 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r4 >= 0) goto L_0x00f3
            if (r10 != 0) goto L_0x00e2
            int r4 = r5.f5390s
            if (r4 > r3) goto L_0x00de
            goto L_0x00f1
        L_0x00de:
            r14 = 0
        L_0x00df:
            r10 = r5
            r13 = r15
            goto L_0x00f3
        L_0x00e2:
            int r4 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r4 <= 0) goto L_0x00eb
            int r4 = r5.f5390s
            if (r4 > r3) goto L_0x00de
            goto L_0x00f1
        L_0x00eb:
            if (r14 != 0) goto L_0x00f3
            int r4 = r5.f5390s
            if (r4 > r3) goto L_0x00f3
        L_0x00f1:
            r14 = r3
            goto L_0x00df
        L_0x00f3:
            int r8 = r8 + 1
            r4 = -1
            goto L_0x00a3
        L_0x00f7:
            if (r9 == 0) goto L_0x00fa
            goto L_0x00fb
        L_0x00fa:
            r9 = r10
        L_0x00fb:
            if (r9 != 0) goto L_0x00ff
            r2 = r3
            goto L_0x0103
        L_0x00ff:
            r1.g(r9)
            r2 = 0
        L_0x0103:
            s.a r4 = r1.f5360d
            int r4 = r4.f()
            if (r4 != 0) goto L_0x010d
            r1.f5361e = r3
        L_0x010d:
            if (r2 == 0) goto L_0x0195
            int r2 = r0.f5371j
            int r2 = r2 + r3
            int r4 = r0.f5368f
            if (r2 < r4) goto L_0x0119
            r16.o()
        L_0x0119:
            r2 = 3
            s.g r2 = r0.a(r2)
            int r4 = r0.f5365c
            int r4 = r4 + r3
            r0.f5365c = r4
            int r5 = r0.f5371j
            int r5 = r5 + r3
            r0.f5371j = r5
            r2.f5382d = r4
            C0.m r5 = r0.f5374m
            java.lang.Object r8 = r5.f147d
            s.g[] r8 = (s.g[]) r8
            r8[r4] = r2
            r1.f5357a = r2
            int r4 = r0.f5372k
            r16.h(r17)
            int r8 = r0.f5372k
            int r4 = r4 + r3
            if (r8 != r4) goto L_0x0195
            s.b r4 = r0.f5376p
            r4.getClass()
            r4.f5357a = r7
            s.a r8 = r4.f5360d
            r8.b()
            r8 = 0
        L_0x014b:
            s.a r9 = r1.f5360d
            int r9 = r9.f()
            if (r8 >= r9) goto L_0x0167
            s.a r9 = r1.f5360d
            s.g r9 = r9.g(r8)
            s.a r10 = r1.f5360d
            float r10 = r10.h(r8)
            s.a r11 = r4.f5360d
            r11.a(r9, r10, r3)
            int r8 = r8 + 1
            goto L_0x014b
        L_0x0167:
            s.b r4 = r0.f5376p
            r0.r(r4)
            int r4 = r2.f5383f
            r8 = -1
            if (r4 != r8) goto L_0x0193
            s.g r4 = r1.f5357a
            if (r4 != r2) goto L_0x017e
            s.g r2 = r1.f(r7, r2)
            if (r2 == 0) goto L_0x017e
            r1.g(r2)
        L_0x017e:
            boolean r2 = r1.f5361e
            if (r2 != 0) goto L_0x0187
            s.g r2 = r1.f5357a
            r2.e(r0, r1)
        L_0x0187:
            java.lang.Object r2 = r5.f145b
            J.d r2 = (J.d) r2
            r2.c(r1)
            int r2 = r0.f5372k
            int r2 = r2 - r3
            r0.f5372k = r2
        L_0x0193:
            r5 = r3
            goto L_0x0196
        L_0x0195:
            r5 = 0
        L_0x0196:
            s.g r2 = r1.f5357a
            if (r2 == 0) goto L_0x01a7
            int r2 = r2.f5391t
            if (r2 == r3) goto L_0x01a4
            float r2 = r1.f5358b
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x01a7
        L_0x01a4:
            if (r5 != 0) goto L_0x01ab
            goto L_0x01a8
        L_0x01a7:
            return
        L_0x01a8:
            r16.h(r17)
        L_0x01ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.c.c(s.b):void");
    }

    public final void d(g gVar, int i2) {
        b bVar;
        a aVar;
        float f2;
        int i3 = gVar.f5383f;
        if (i3 == -1) {
            gVar.d(this, (float) i2);
            for (int i4 = 0; i4 < this.f5365c + 1; i4++) {
                g gVar2 = ((g[]) this.f5374m.f147d)[i4];
            }
            return;
        }
        if (i3 != -1) {
            b bVar2 = this.g[i3];
            if (!bVar2.f5361e) {
                if (bVar2.f5360d.f() == 0) {
                    bVar2.f5361e = true;
                } else {
                    bVar = l();
                    if (i2 < 0) {
                        bVar.f5358b = (float) (i2 * -1);
                        aVar = bVar.f5360d;
                        f2 = 1.0f;
                    } else {
                        bVar.f5358b = (float) i2;
                        aVar = bVar.f5360d;
                        f2 = -1.0f;
                    }
                    aVar.j(gVar, f2);
                }
            }
            bVar2.f5358b = (float) i2;
            return;
        }
        bVar = l();
        bVar.f5357a = gVar;
        float f3 = (float) i2;
        gVar.f5384i = f3;
        bVar.f5358b = f3;
        bVar.f5361e = true;
        c(bVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(s.g r6, s.g r7, int r8, int r9) {
        /*
            r5 = this;
            r0 = 8
            if (r9 != r0) goto L_0x0015
            boolean r1 = r7.f5385j
            if (r1 == 0) goto L_0x0015
            int r1 = r6.f5383f
            r2 = -1
            if (r1 != r2) goto L_0x0015
            float r7 = r7.f5384i
            float r8 = (float) r8
            float r7 = r7 + r8
            r6.d(r5, r7)
            return
        L_0x0015:
            s.b r1 = r5.l()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r8 == 0) goto L_0x0037
            if (r8 >= 0) goto L_0x0025
            int r8 = r8 * -1
            r4 = 1
            goto L_0x0026
        L_0x0025:
            r4 = 0
        L_0x0026:
            float r8 = (float) r8
            r1.f5358b = r8
            if (r4 != 0) goto L_0x002c
            goto L_0x0037
        L_0x002c:
            s.a r8 = r1.f5360d
            r8.j(r6, r2)
            s.a r6 = r1.f5360d
            r6.j(r7, r3)
            goto L_0x0041
        L_0x0037:
            s.a r8 = r1.f5360d
            r8.j(r6, r3)
            s.a r6 = r1.f5360d
            r6.j(r7, r2)
        L_0x0041:
            if (r9 == r0) goto L_0x0046
            r1.a(r5, r9)
        L_0x0046:
            r5.c(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.c.e(s.g, s.g, int, int):void");
    }

    public final void f(g gVar, g gVar2, int i2, int i3) {
        b l2 = l();
        g m2 = m();
        m2.g = 0;
        l2.b(gVar, gVar2, m2, i2);
        if (i3 != 8) {
            l2.f5360d.j(j(i3), (float) ((int) (l2.f5360d.e(m2) * -1.0f)));
        }
        c(l2);
    }

    public final void g(g gVar, g gVar2, int i2, int i3) {
        b l2 = l();
        g m2 = m();
        m2.g = 0;
        l2.c(gVar, gVar2, m2, i2);
        if (i3 != 8) {
            l2.f5360d.j(j(i3), (float) ((int) (l2.f5360d.e(m2) * -1.0f)));
        }
        c(l2);
    }

    public final void h(b bVar) {
        int i2;
        if (bVar.f5361e) {
            bVar.f5357a.d(this, bVar.f5358b);
        } else {
            b[] bVarArr = this.g;
            int i3 = this.f5372k;
            bVarArr[i3] = bVar;
            g gVar = bVar.f5357a;
            gVar.f5383f = i3;
            this.f5372k = i3 + 1;
            gVar.e(this, bVar);
        }
        if (this.f5364b) {
            int i4 = 0;
            while (i4 < this.f5372k) {
                if (this.g[i4] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.g[i4];
                if (bVar2 != null && bVar2.f5361e) {
                    bVar2.f5357a.d(this, bVar2.f5358b);
                    ((d) this.f5374m.f145b).c(bVar2);
                    this.g[i4] = null;
                    int i5 = i4 + 1;
                    int i6 = i5;
                    while (true) {
                        i2 = this.f5372k;
                        if (i5 >= i2) {
                            break;
                        }
                        b[] bVarArr2 = this.g;
                        int i7 = i5 - 1;
                        b bVar3 = bVarArr2[i5];
                        bVarArr2[i7] = bVar3;
                        g gVar2 = bVar3.f5357a;
                        if (gVar2.f5383f == i5) {
                            gVar2.f5383f = i7;
                        }
                        i6 = i5;
                        i5++;
                    }
                    if (i6 < i2) {
                        this.g[i6] = null;
                    }
                    this.f5372k = i2 - 1;
                    i4--;
                }
                i4++;
            }
            this.f5364b = false;
        }
    }

    public final void i() {
        for (int i2 = 0; i2 < this.f5372k; i2++) {
            b bVar = this.g[i2];
            bVar.f5357a.f5384i = bVar.f5358b;
        }
    }

    public final g j(int i2) {
        if (this.f5371j + 1 >= this.f5368f) {
            o();
        }
        g a3 = a(4);
        int i3 = this.f5365c + 1;
        this.f5365c = i3;
        this.f5371j++;
        a3.f5382d = i3;
        a3.g = i2;
        ((g[]) this.f5374m.f147d)[i3] = a3;
        e eVar = this.f5366d;
        eVar.f5379i.f127d = a3;
        float[] fArr = a3.f5387p;
        Arrays.fill(fArr, 0.0f);
        fArr[a3.g] = 1.0f;
        eVar.j(a3);
        return a3;
    }

    public final g k(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f5371j + 1 >= this.f5368f) {
            o();
        }
        if (obj instanceof C0417c) {
            C0417c cVar = (C0417c) obj;
            gVar = cVar.f5533i;
            if (gVar == null) {
                cVar.k();
                gVar = cVar.f5533i;
            }
            int i2 = gVar.f5382d;
            m mVar = this.f5374m;
            if (i2 == -1 || i2 > this.f5365c || ((g[]) mVar.f147d)[i2] == null) {
                if (i2 != -1) {
                    gVar.c();
                }
                int i3 = this.f5365c + 1;
                this.f5365c = i3;
                this.f5371j++;
                gVar.f5382d = i3;
                gVar.f5391t = 1;
                ((g[]) mVar.f147d)[i3] = gVar;
            }
        }
        return gVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: s.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final s.b l() {
        /*
            r6 = this;
            C0.m r0 = r6.f5374m
            java.lang.Object r1 = r0.f145b
            J.d r1 = (J.d) r1
            int r2 = r1.f1649b
            r3 = 0
            if (r2 <= 0) goto L_0x0016
            int r2 = r2 + -1
            java.lang.Object[] r4 = r1.f1648a
            r5 = r4[r2]
            r4[r2] = r3
            r1.f1649b = r2
            goto L_0x0017
        L_0x0016:
            r5 = r3
        L_0x0017:
            s.b r5 = (s.b) r5
            if (r5 != 0) goto L_0x0021
            s.b r5 = new s.b
            r5.<init>(r0)
            goto L_0x002e
        L_0x0021:
            r5.f5357a = r3
            s.a r0 = r5.f5360d
            r0.b()
            r0 = 0
            r5.f5358b = r0
            r0 = 0
            r5.f5361e = r0
        L_0x002e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: s.c.l():s.b");
    }

    public final g m() {
        if (this.f5371j + 1 >= this.f5368f) {
            o();
        }
        g a3 = a(3);
        int i2 = this.f5365c + 1;
        this.f5365c = i2;
        this.f5371j++;
        a3.f5382d = i2;
        ((g[]) this.f5374m.f147d)[i2] = a3;
        return a3;
    }

    public final void o() {
        int i2 = this.f5367e * 2;
        this.f5367e = i2;
        this.g = (b[]) Arrays.copyOf(this.g, i2);
        m mVar = this.f5374m;
        mVar.f147d = (g[]) Arrays.copyOf((g[]) mVar.f147d, this.f5367e);
        int i3 = this.f5367e;
        this.f5370i = new boolean[i3];
        this.f5368f = i3;
        this.f5373l = i3;
    }

    public final void p() {
        e eVar = this.f5366d;
        if (eVar.e()) {
            i();
            return;
        }
        if (this.f5369h) {
            int i2 = 0;
            while (i2 < this.f5372k) {
                if (this.g[i2].f5361e) {
                    i2++;
                }
            }
            i();
            return;
        }
        q(eVar);
    }

    public final void q(e eVar) {
        int i2 = 0;
        while (true) {
            if (i2 >= this.f5372k) {
                break;
            }
            b bVar = this.g[i2];
            int i3 = 1;
            if (bVar.f5357a.f5391t != 1) {
                float f2 = 0.0f;
                if (bVar.f5358b < 0.0f) {
                    boolean z2 = false;
                    int i4 = 0;
                    while (!z2) {
                        i4 += i3;
                        float f3 = Float.MAX_VALUE;
                        int i5 = -1;
                        int i6 = -1;
                        int i7 = 0;
                        int i8 = 0;
                        while (i7 < this.f5372k) {
                            b bVar2 = this.g[i7];
                            if (bVar2.f5357a.f5391t != i3 && !bVar2.f5361e && bVar2.f5358b < f2) {
                                int f4 = bVar2.f5360d.f();
                                int i9 = 0;
                                while (i9 < f4) {
                                    g g2 = bVar2.f5360d.g(i9);
                                    float e2 = bVar2.f5360d.e(g2);
                                    if (e2 > f2) {
                                        for (int i10 = 0; i10 < 9; i10++) {
                                            float f5 = g2.f5386o[i10] / e2;
                                            if ((f5 < f3 && i10 == i8) || i10 > i8) {
                                                i8 = i10;
                                                i6 = g2.f5382d;
                                                i5 = i7;
                                                f3 = f5;
                                            }
                                        }
                                    }
                                    i9++;
                                    f2 = 0.0f;
                                }
                            }
                            i7++;
                            f2 = 0.0f;
                            i3 = 1;
                        }
                        if (i5 != -1) {
                            b bVar3 = this.g[i5];
                            bVar3.f5357a.f5383f = -1;
                            bVar3.g(((g[]) this.f5374m.f147d)[i6]);
                            g gVar = bVar3.f5357a;
                            gVar.f5383f = i5;
                            gVar.e(this, bVar3);
                        } else {
                            z2 = true;
                        }
                        if (i4 > this.f5371j / 2) {
                            z2 = true;
                        }
                        f2 = 0.0f;
                        i3 = 1;
                    }
                }
            }
            i2++;
        }
        r(eVar);
        i();
    }

    public final void r(b bVar) {
        for (int i2 = 0; i2 < this.f5371j; i2++) {
            this.f5370i[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3++;
            if (i3 < this.f5371j * 2) {
                g gVar = bVar.f5357a;
                if (gVar != null) {
                    this.f5370i[gVar.f5382d] = true;
                }
                g d2 = bVar.d(this.f5370i);
                if (d2 != null) {
                    boolean[] zArr = this.f5370i;
                    int i4 = d2.f5382d;
                    if (!zArr[i4]) {
                        zArr[i4] = true;
                    } else {
                        return;
                    }
                }
                if (d2 != null) {
                    float f2 = Float.MAX_VALUE;
                    int i5 = -1;
                    for (int i6 = 0; i6 < this.f5372k; i6++) {
                        b bVar2 = this.g[i6];
                        if (bVar2.f5357a.f5391t != 1 && !bVar2.f5361e && bVar2.f5360d.c(d2)) {
                            float e2 = bVar2.f5360d.e(d2);
                            if (e2 < 0.0f) {
                                float f3 = (-bVar2.f5358b) / e2;
                                if (f3 < f2) {
                                    i5 = i6;
                                    f2 = f3;
                                }
                            }
                        }
                    }
                    if (i5 > -1) {
                        b bVar3 = this.g[i5];
                        bVar3.f5357a.f5383f = -1;
                        bVar3.g(d2);
                        g gVar2 = bVar3.f5357a;
                        gVar2.f5383f = i5;
                        gVar2.e(this, bVar3);
                    }
                } else {
                    z2 = true;
                }
            } else {
                return;
            }
        }
    }

    public final void s() {
        for (int i2 = 0; i2 < this.f5372k; i2++) {
            b bVar = this.g[i2];
            if (bVar != null) {
                ((d) this.f5374m.f145b).c(bVar);
            }
            this.g[i2] = null;
        }
    }

    public final void t() {
        m mVar;
        int i2 = 0;
        while (true) {
            mVar = this.f5374m;
            g[] gVarArr = (g[]) mVar.f147d;
            if (i2 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i2];
            if (gVar != null) {
                gVar.c();
            }
            i2++;
        }
        d dVar = (d) mVar.f146c;
        g[] gVarArr2 = this.n;
        int i3 = this.f5375o;
        dVar.getClass();
        if (i3 > gVarArr2.length) {
            i3 = gVarArr2.length;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            g gVar2 = gVarArr2[i4];
            int i5 = dVar.f1649b;
            Object[] objArr = dVar.f1648a;
            if (i5 < objArr.length) {
                objArr[i5] = gVar2;
                dVar.f1649b = i5 + 1;
            }
        }
        this.f5375o = 0;
        Arrays.fill((g[]) mVar.f147d, (Object) null);
        this.f5365c = 0;
        e eVar = this.f5366d;
        eVar.f5378h = 0;
        eVar.f5358b = 0.0f;
        this.f5371j = 1;
        for (int i6 = 0; i6 < this.f5372k; i6++) {
            b bVar = this.g[i6];
        }
        s();
        this.f5372k = 0;
        this.f5376p = new b(mVar);
    }
}
