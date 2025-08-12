package s;

import C0.m;
import java.util.ArrayList;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public g f5357a = null;

    /* renamed from: b  reason: collision with root package name */
    public float f5358b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f5359c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final a f5360d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5361e = false;

    public b(m mVar) {
        this.f5360d = new a(this, mVar);
    }

    public final void a(c cVar, int i2) {
        this.f5360d.j(cVar.j(i2), 1.0f);
        this.f5360d.j(cVar.j(i2), -1.0f);
    }

    public final void b(g gVar, g gVar2, g gVar3, int i2) {
        boolean z2;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            } else {
                z2 = false;
            }
            this.f5358b = (float) i2;
            if (z2) {
                this.f5360d.j(gVar, 1.0f);
                this.f5360d.j(gVar2, -1.0f);
                this.f5360d.j(gVar3, -1.0f);
                return;
            }
        }
        this.f5360d.j(gVar, -1.0f);
        this.f5360d.j(gVar2, 1.0f);
        this.f5360d.j(gVar3, 1.0f);
    }

    public final void c(g gVar, g gVar2, g gVar3, int i2) {
        boolean z2;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            } else {
                z2 = false;
            }
            this.f5358b = (float) i2;
            if (z2) {
                this.f5360d.j(gVar, 1.0f);
                this.f5360d.j(gVar2, -1.0f);
                this.f5360d.j(gVar3, 1.0f);
                return;
            }
        }
        this.f5360d.j(gVar, -1.0f);
        this.f5360d.j(gVar2, 1.0f);
        this.f5360d.j(gVar3, -1.0f);
    }

    public g d(boolean[] zArr) {
        return f(zArr, (g) null);
    }

    public boolean e() {
        if (this.f5357a == null && this.f5358b == 0.0f && this.f5360d.f() == 0) {
            return true;
        }
        return false;
    }

    public final g f(boolean[] zArr, g gVar) {
        int i2;
        int f2 = this.f5360d.f();
        g gVar2 = null;
        float f3 = 0.0f;
        for (int i3 = 0; i3 < f2; i3++) {
            float h2 = this.f5360d.h(i3);
            if (h2 < 0.0f) {
                g g = this.f5360d.g(i3);
                if ((zArr == null || !zArr[g.f5382d]) && g != gVar && (((i2 = g.f5391t) == 3 || i2 == 4) && h2 < f3)) {
                    f3 = h2;
                    gVar2 = g;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.f5357a;
        if (gVar2 != null) {
            this.f5360d.j(gVar2, -1.0f);
            this.f5357a.f5383f = -1;
            this.f5357a = null;
        }
        float k2 = this.f5360d.k(gVar, true) * -1.0f;
        this.f5357a = gVar;
        if (k2 != 1.0f) {
            this.f5358b /= k2;
            this.f5360d.d(k2);
        }
    }

    public final void h(c cVar, g gVar, boolean z2) {
        if (gVar != null && gVar.f5385j) {
            float e2 = this.f5360d.e(gVar);
            this.f5358b = (gVar.f5384i * e2) + this.f5358b;
            this.f5360d.k(gVar, z2);
            if (z2) {
                gVar.b(this);
            }
            if (this.f5360d.f() == 0) {
                this.f5361e = true;
                cVar.f5364b = true;
            }
        }
    }

    public void i(c cVar, b bVar, boolean z2) {
        float l2 = this.f5360d.l(bVar, z2);
        this.f5358b = (bVar.f5358b * l2) + this.f5358b;
        if (z2) {
            bVar.f5357a.b(this);
        }
        if (this.f5357a != null && this.f5360d.f() == 0) {
            this.f5361e = true;
            cVar.f5364b = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0047, code lost:
        r7 = r10.f5360d.h(r4);
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r10 = this;
            s.g r0 = r10.f5357a
            if (r0 != 0) goto L_0x0007
            java.lang.String r0 = "0"
            goto L_0x0017
        L_0x0007:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            s.g r1 = r10.f5357a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x0017:
            java.lang.String r1 = " = "
            java.lang.String r0 = com.google.common.math.a.g(r0, r1)
            float r1 = r10.f5358b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0035
            java.lang.StringBuilder r0 = s.f.b(r0)
            float r1 = r10.f5358b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r3
            goto L_0x0036
        L_0x0035:
            r1 = r4
        L_0x0036:
            s.a r5 = r10.f5360d
            int r5 = r5.f()
        L_0x003c:
            if (r4 >= r5) goto L_0x0098
            s.a r6 = r10.f5360d
            s.g r6 = r6.g(r4)
            if (r6 != 0) goto L_0x0047
            goto L_0x0095
        L_0x0047:
            s.a r7 = r10.f5360d
            float r7 = r7.h(r4)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L_0x0052
            goto L_0x0095
        L_0x0052:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x0066
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0072
            java.lang.String r1 = "- "
        L_0x0060:
            java.lang.String r0 = com.google.common.math.a.g(r0, r1)
            float r7 = r7 * r9
            goto L_0x0072
        L_0x0066:
            if (r8 <= 0) goto L_0x006f
            java.lang.String r1 = " + "
            java.lang.String r0 = com.google.common.math.a.g(r0, r1)
            goto L_0x0072
        L_0x006f:
            java.lang.String r1 = " - "
            goto L_0x0060
        L_0x0072:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x007d
            java.lang.String r0 = com.google.common.math.a.g(r0, r6)
            goto L_0x0094
        L_0x007d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L_0x0094:
            r1 = r3
        L_0x0095:
            int r4 = r4 + 1
            goto L_0x003c
        L_0x0098:
            if (r1 != 0) goto L_0x00a0
            java.lang.String r1 = "0.0"
            java.lang.String r0 = com.google.common.math.a.g(r0, r1)
        L_0x00a0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b.toString():java.lang.String");
    }
}
