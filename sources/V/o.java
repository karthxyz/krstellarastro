package v;

import s.f;
import u.C0417c;
import u.d;

public abstract class o implements C0448d {

    /* renamed from: a  reason: collision with root package name */
    public int f5822a;

    /* renamed from: b  reason: collision with root package name */
    public d f5823b;

    /* renamed from: c  reason: collision with root package name */
    public l f5824c;

    /* renamed from: d  reason: collision with root package name */
    public int f5825d;

    /* renamed from: e  reason: collision with root package name */
    public final C0451g f5826e = new C0451g(this);

    /* renamed from: f  reason: collision with root package name */
    public int f5827f = 0;
    public boolean g = false;

    /* renamed from: h  reason: collision with root package name */
    public final C0450f f5828h = new C0450f(this);

    /* renamed from: i  reason: collision with root package name */
    public final C0450f f5829i = new C0450f(this);

    /* renamed from: j  reason: collision with root package name */
    public int f5830j = 1;

    public o(d dVar) {
        this.f5823b = dVar;
    }

    public static void b(C0450f fVar, C0450f fVar2, int i2) {
        fVar.f5808l.add(fVar2);
        fVar.f5803f = i2;
        fVar2.f5807k.add(fVar);
    }

    public static C0450f h(C0417c cVar) {
        o oVar;
        o oVar2;
        C0417c cVar2 = cVar.f5531f;
        if (cVar2 == null) {
            return null;
        }
        int d2 = f.d(cVar2.f5530e);
        d dVar = cVar2.f5529d;
        if (d2 == 1) {
            oVar = dVar.f5564d;
        } else if (d2 != 2) {
            if (d2 == 3) {
                oVar2 = dVar.f5564d;
            } else if (d2 == 4) {
                oVar2 = dVar.f5566e;
            } else if (d2 != 5) {
                return null;
            } else {
                return dVar.f5566e.f5814k;
            }
            return oVar2.f5829i;
        } else {
            oVar = dVar.f5566e;
        }
        return oVar.f5828h;
    }

    public static C0450f i(C0417c cVar, int i2) {
        o oVar;
        C0417c cVar2 = cVar.f5531f;
        if (cVar2 == null) {
            return null;
        }
        d dVar = cVar2.f5529d;
        if (i2 == 0) {
            oVar = dVar.f5564d;
        } else {
            oVar = dVar.f5566e;
        }
        int d2 = f.d(cVar2.f5530e);
        if (d2 == 1 || d2 == 2) {
            return oVar.f5828h;
        }
        if (d2 == 3 || d2 == 4) {
            return oVar.f5829i;
        }
        return null;
    }

    public final void c(C0450f fVar, C0450f fVar2, int i2, C0451g gVar) {
        fVar.f5808l.add(fVar2);
        fVar.f5808l.add(this.f5826e);
        fVar.f5804h = i2;
        fVar.f5805i = gVar;
        fVar2.f5807k.add(fVar);
        gVar.f5807k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i2, int i3) {
        int i4;
        if (i3 == 0) {
            d dVar = this.f5823b;
            int i5 = dVar.f5593v;
            i4 = Math.max(dVar.f5592u, i2);
            if (i5 > 0) {
                i4 = Math.min(i5, i2);
            }
            if (i4 == i2) {
                return i2;
            }
        } else {
            d dVar2 = this.f5823b;
            int i6 = dVar2.f5596y;
            int max = Math.max(dVar2.f5595x, i2);
            if (i6 > 0) {
                max = Math.min(i6, i2);
            }
            if (i4 == i2) {
                return i2;
            }
        }
        return i4;
    }

    public long j() {
        C0451g gVar = this.f5826e;
        if (gVar.f5806j) {
            return (long) gVar.g;
        }
        return 0;
    }

    public abstract boolean k();

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0051, code lost:
        if (r9.f5822a == 3) goto L_0x00a5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(u.C0417c r12, u.C0417c r13, int r14) {
        /*
            r11 = this;
            v.f r0 = h(r12)
            v.f r1 = h(r13)
            boolean r2 = r0.f5806j
            if (r2 == 0) goto L_0x00dc
            boolean r2 = r1.f5806j
            if (r2 != 0) goto L_0x0012
            goto L_0x00dc
        L_0x0012:
            int r2 = r0.g
            int r12 = r12.e()
            int r12 = r12 + r2
            int r2 = r1.g
            int r13 = r13.e()
            int r2 = r2 - r13
            int r13 = r2 - r12
            v.g r3 = r11.f5826e
            boolean r4 = r3.f5806j
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r4 != 0) goto L_0x00a5
            int r4 = r11.f5825d
            r6 = 3
            if (r4 != r6) goto L_0x00a5
            int r4 = r11.f5822a
            if (r4 == 0) goto L_0x00a0
            r7 = 1
            if (r4 == r7) goto L_0x0095
            r8 = 2
            if (r4 == r8) goto L_0x0070
            if (r4 == r6) goto L_0x003d
            goto L_0x00a5
        L_0x003d:
            u.d r4 = r11.f5823b
            v.k r8 = r4.f5564d
            int r9 = r8.f5825d
            if (r9 != r6) goto L_0x0054
            int r9 = r8.f5822a
            if (r9 != r6) goto L_0x0054
            v.m r9 = r4.f5566e
            int r10 = r9.f5825d
            if (r10 != r6) goto L_0x0054
            int r9 = r9.f5822a
            if (r9 != r6) goto L_0x0054
            goto L_0x00a5
        L_0x0054:
            if (r14 != 0) goto L_0x0058
            v.m r8 = r4.f5566e
        L_0x0058:
            v.g r6 = r8.f5826e
            boolean r8 = r6.f5806j
            if (r8 == 0) goto L_0x00a5
            float r4 = r4.f5554W
            int r6 = r6.g
            float r6 = (float) r6
            if (r14 != r7) goto L_0x0069
            float r6 = r6 / r4
            float r6 = r6 + r5
            int r4 = (int) r6
            goto L_0x006c
        L_0x0069:
            float r4 = r4 * r6
            float r4 = r4 + r5
            int r4 = (int) r4
        L_0x006c:
            r3.d(r4)
            goto L_0x00a5
        L_0x0070:
            u.d r4 = r11.f5823b
            u.d r6 = r4.f5551T
            if (r6 == 0) goto L_0x00a5
            if (r14 != 0) goto L_0x007b
            v.k r6 = r6.f5564d
            goto L_0x007d
        L_0x007b:
            v.m r6 = r6.f5566e
        L_0x007d:
            v.g r6 = r6.f5826e
            boolean r7 = r6.f5806j
            if (r7 == 0) goto L_0x00a5
            if (r14 != 0) goto L_0x0088
            float r4 = r4.f5594w
            goto L_0x008a
        L_0x0088:
            float r4 = r4.f5597z
        L_0x008a:
            int r6 = r6.g
            float r6 = (float) r6
            float r6 = r6 * r4
            float r6 = r6 + r5
            int r4 = (int) r6
            int r4 = r11.g(r4, r14)
            goto L_0x006c
        L_0x0095:
            int r4 = r3.f5809m
            int r4 = r11.g(r4, r14)
            int r4 = java.lang.Math.min(r4, r13)
            goto L_0x006c
        L_0x00a0:
            int r4 = r11.g(r13, r14)
            goto L_0x006c
        L_0x00a5:
            boolean r4 = r3.f5806j
            if (r4 != 0) goto L_0x00aa
            return
        L_0x00aa:
            int r4 = r3.g
            v.f r6 = r11.f5829i
            v.f r7 = r11.f5828h
            if (r4 != r13) goto L_0x00b9
            r7.d(r12)
            r6.d(r2)
            return
        L_0x00b9:
            u.d r13 = r11.f5823b
            if (r14 != 0) goto L_0x00c0
            float r13 = r13.f5565d0
            goto L_0x00c2
        L_0x00c0:
            float r13 = r13.f5567e0
        L_0x00c2:
            if (r0 != r1) goto L_0x00c9
            int r12 = r0.g
            int r2 = r1.g
            r13 = r5
        L_0x00c9:
            int r2 = r2 - r12
            int r2 = r2 - r4
            float r12 = (float) r12
            float r12 = r12 + r5
            float r14 = (float) r2
            float r14 = r14 * r13
            float r14 = r14 + r12
            int r12 = (int) r14
            r7.d(r12)
            int r12 = r7.g
            int r13 = r3.g
            int r12 = r12 + r13
            r6.d(r12)
        L_0x00dc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.o.l(u.c, u.c, int):void");
    }
}
