package v;

import java.util.ArrayList;
import java.util.Iterator;
import u.d;
import u.e;

/* renamed from: v.c  reason: case insensitive filesystem */
public final class C0447c extends o {

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f5789k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    public int f5790l;

    public C0447c(d dVar, int i2) {
        super(dVar);
        d dVar2;
        Object obj;
        int i3;
        Object obj2;
        this.f5827f = i2;
        d dVar3 = this.f5823b;
        while (true) {
            d m2 = dVar3.m(i2);
            dVar2 = dVar3;
            dVar3 = m2;
            if (dVar3 == null) {
                break;
            }
            i2 = this.f5827f;
        }
        this.f5823b = dVar2;
        int i4 = this.f5827f;
        if (i4 == 0) {
            obj = dVar2.f5564d;
        } else if (i4 == 1) {
            obj = dVar2.f5566e;
        } else {
            obj = null;
        }
        ArrayList arrayList = this.f5789k;
        arrayList.add(obj);
        d l2 = dVar2.l(this.f5827f);
        while (l2 != null) {
            int i5 = this.f5827f;
            if (i5 == 0) {
                obj2 = l2.f5564d;
            } else if (i5 == 1) {
                obj2 = l2.f5566e;
            } else {
                obj2 = null;
            }
            arrayList.add(obj2);
            l2 = l2.l(this.f5827f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            int i6 = this.f5827f;
            if (i6 == 0) {
                oVar.f5823b.f5560b = this;
            } else if (i6 == 1) {
                oVar.f5823b.f5562c = this;
            }
        }
        if (this.f5827f == 0 && ((e) this.f5823b.f5551T).f5614v0 && arrayList.size() > 1) {
            this.f5823b = ((o) arrayList.get(arrayList.size() - 1)).f5823b;
        }
        if (this.f5827f == 0) {
            i3 = this.f5823b.f5574i0;
        } else {
            i3 = this.f5823b.f5576j0;
        }
        this.f5790l = i3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(v.C0448d r27) {
        /*
            r26 = this;
            r0 = r26
            v.f r1 = r0.f5828h
            boolean r2 = r1.f5806j
            if (r2 == 0) goto L_0x03b3
            v.f r2 = r0.f5829i
            boolean r3 = r2.f5806j
            if (r3 != 0) goto L_0x0010
            goto L_0x03b3
        L_0x0010:
            u.d r3 = r0.f5823b
            u.d r3 = r3.f5551T
            boolean r4 = r3 instanceof u.e
            if (r4 == 0) goto L_0x001d
            u.e r3 = (u.e) r3
            boolean r3 = r3.f5614v0
            goto L_0x001e
        L_0x001d:
            r3 = 0
        L_0x001e:
            int r4 = r2.g
            int r6 = r1.g
            int r4 = r4 - r6
            java.util.ArrayList r6 = r0.f5789k
            int r7 = r6.size()
            r8 = 0
        L_0x002a:
            r9 = -1
            r10 = 8
            if (r8 >= r7) goto L_0x003e
            java.lang.Object r11 = r6.get(r8)
            v.o r11 = (v.o) r11
            u.d r11 = r11.f5823b
            int r11 = r11.f5570g0
            if (r11 != r10) goto L_0x003f
            int r8 = r8 + 1
            goto L_0x002a
        L_0x003e:
            r8 = r9
        L_0x003f:
            int r11 = r7 + -1
            r12 = r11
        L_0x0042:
            if (r12 < 0) goto L_0x0054
            java.lang.Object r13 = r6.get(r12)
            v.o r13 = (v.o) r13
            u.d r13 = r13.f5823b
            int r13 = r13.f5570g0
            if (r13 != r10) goto L_0x0053
            int r12 = r12 + -1
            goto L_0x0042
        L_0x0053:
            r9 = r12
        L_0x0054:
            r12 = 0
        L_0x0055:
            r5 = 2
            if (r12 >= r5) goto L_0x0107
            r5 = 0
            r14 = 0
            r17 = 0
            r18 = 0
            r19 = 0
        L_0x0060:
            if (r5 >= r7) goto L_0x00ef
            java.lang.Object r20 = r6.get(r5)
            r13 = r20
            v.o r13 = (v.o) r13
            u.d r15 = r13.f5823b
            r21 = r6
            int r6 = r15.f5570g0
            if (r6 != r10) goto L_0x0076
            r23 = r8
            goto L_0x00e5
        L_0x0076:
            int r18 = r18 + 1
            if (r5 <= 0) goto L_0x0081
            if (r5 < r8) goto L_0x0081
            v.f r6 = r13.f5828h
            int r6 = r6.f5803f
            int r14 = r14 + r6
        L_0x0081:
            v.g r6 = r13.f5826e
            int r10 = r6.g
            r22 = r10
            int r10 = r13.f5825d
            r23 = r8
            r8 = 3
            if (r10 == r8) goto L_0x0090
            r8 = 1
            goto L_0x0091
        L_0x0090:
            r8 = 0
        L_0x0091:
            if (r8 == 0) goto L_0x00af
            int r6 = r0.f5827f
            if (r6 != 0) goto L_0x00a0
            v.k r10 = r15.f5564d
            v.g r10 = r10.f5826e
            boolean r10 = r10.f5806j
            if (r10 != 0) goto L_0x00a0
            return
        L_0x00a0:
            r10 = 1
            if (r6 != r10) goto L_0x00ac
            v.m r6 = r15.f5566e
            v.g r6 = r6.f5826e
            boolean r6 = r6.f5806j
            if (r6 != 0) goto L_0x00ac
            return
        L_0x00ac:
            r24 = r8
            goto L_0x00c6
        L_0x00af:
            r24 = r8
            r10 = 1
            int r8 = r13.f5822a
            if (r8 != r10) goto L_0x00bf
            if (r12 != 0) goto L_0x00bf
            int r10 = r6.f5809m
            int r17 = r17 + 1
        L_0x00bc:
            r24 = 1
            goto L_0x00c8
        L_0x00bf:
            boolean r6 = r6.f5806j
            if (r6 == 0) goto L_0x00c6
            r10 = r22
            goto L_0x00bc
        L_0x00c6:
            r10 = r22
        L_0x00c8:
            if (r24 != 0) goto L_0x00da
            int r17 = r17 + 1
            float[] r6 = r15.f5578k0
            int r8 = r0.f5827f
            r6 = r6[r8]
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x00db
            float r19 = r19 + r6
            goto L_0x00db
        L_0x00da:
            int r14 = r14 + r10
        L_0x00db:
            if (r5 >= r11) goto L_0x00e5
            if (r5 >= r9) goto L_0x00e5
            v.f r6 = r13.f5829i
            int r6 = r6.f5803f
            int r6 = -r6
            int r14 = r14 + r6
        L_0x00e5:
            int r5 = r5 + 1
            r6 = r21
            r8 = r23
            r10 = 8
            goto L_0x0060
        L_0x00ef:
            r21 = r6
            r23 = r8
            if (r14 < r4) goto L_0x0102
            if (r17 != 0) goto L_0x00f8
            goto L_0x0102
        L_0x00f8:
            int r12 = r12 + 1
            r6 = r21
            r8 = r23
            r10 = 8
            goto L_0x0055
        L_0x0102:
            r5 = r17
            r6 = r18
            goto L_0x0110
        L_0x0107:
            r21 = r6
            r23 = r8
            r5 = 0
            r6 = 0
            r14 = 0
            r19 = 0
        L_0x0110:
            int r1 = r1.g
            if (r3 == 0) goto L_0x0116
            int r1 = r2.g
        L_0x0116:
            r2 = 1056964608(0x3f000000, float:0.5)
            if (r14 <= r4) goto L_0x0127
            r8 = 1073741824(0x40000000, float:2.0)
            int r10 = r14 - r4
            float r10 = (float) r10
            float r10 = r10 / r8
            float r10 = r10 + r2
            int r8 = (int) r10
            if (r3 == 0) goto L_0x0126
            int r1 = r1 + r8
            goto L_0x0127
        L_0x0126:
            int r1 = r1 - r8
        L_0x0127:
            if (r5 <= 0) goto L_0x0209
            int r8 = r4 - r14
            float r8 = (float) r8
            float r10 = (float) r5
            float r10 = r8 / r10
            float r10 = r10 + r2
            int r10 = (int) r10
            r12 = 0
            r13 = 0
        L_0x0133:
            if (r12 >= r7) goto L_0x01b6
            r15 = r21
            java.lang.Object r17 = r15.get(r12)
            r2 = r17
            v.o r2 = (v.o) r2
            r17 = r10
            u.d r10 = r2.f5823b
            r21 = r14
            int r14 = r10.f5570g0
            r22 = r1
            r1 = 8
            if (r14 != r1) goto L_0x0152
        L_0x014d:
            r24 = r3
            r25 = r8
            goto L_0x01a4
        L_0x0152:
            int r1 = r2.f5825d
            r14 = 3
            if (r1 != r14) goto L_0x014d
            v.g r1 = r2.f5826e
            boolean r14 = r1.f5806j
            if (r14 != 0) goto L_0x014d
            r14 = 0
            int r16 = (r19 > r14 ? 1 : (r19 == r14 ? 0 : -1))
            if (r16 <= 0) goto L_0x0172
            float[] r14 = r10.f5578k0
            r24 = r3
            int r3 = r0.f5827f
            r3 = r14[r3]
            float r3 = r3 * r8
            float r3 = r3 / r19
            r14 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 + r14
            int r3 = (int) r3
            goto L_0x0176
        L_0x0172:
            r24 = r3
            r3 = r17
        L_0x0176:
            int r14 = r0.f5827f
            if (r14 != 0) goto L_0x017f
            int r14 = r10.f5593v
            int r10 = r10.f5592u
            goto L_0x0183
        L_0x017f:
            int r14 = r10.f5596y
            int r10 = r10.f5595x
        L_0x0183:
            int r2 = r2.f5822a
            r25 = r8
            r8 = 1
            if (r2 != r8) goto L_0x0191
            int r2 = r1.f5809m
            int r2 = java.lang.Math.min(r3, r2)
            goto L_0x0192
        L_0x0191:
            r2 = r3
        L_0x0192:
            int r2 = java.lang.Math.max(r10, r2)
            if (r14 <= 0) goto L_0x019c
            int r2 = java.lang.Math.min(r14, r2)
        L_0x019c:
            if (r2 == r3) goto L_0x01a1
            int r13 = r13 + 1
            r3 = r2
        L_0x01a1:
            r1.d(r3)
        L_0x01a4:
            int r12 = r12 + 1
            r10 = r17
            r14 = r21
            r1 = r22
            r3 = r24
            r8 = r25
            r2 = 1056964608(0x3f000000, float:0.5)
            r21 = r15
            goto L_0x0133
        L_0x01b6:
            r22 = r1
            r24 = r3
            r15 = r21
            r21 = r14
            if (r13 <= 0) goto L_0x01f8
            int r5 = r5 - r13
            r1 = 0
            r14 = 0
        L_0x01c3:
            if (r1 >= r7) goto L_0x01f5
            java.lang.Object r2 = r15.get(r1)
            v.o r2 = (v.o) r2
            u.d r3 = r2.f5823b
            int r3 = r3.f5570g0
            r8 = 8
            if (r3 != r8) goto L_0x01d6
            r8 = r23
            goto L_0x01f0
        L_0x01d6:
            r8 = r23
            if (r1 <= 0) goto L_0x01e1
            if (r1 < r8) goto L_0x01e1
            v.f r3 = r2.f5828h
            int r3 = r3.f5803f
            int r14 = r14 + r3
        L_0x01e1:
            v.g r3 = r2.f5826e
            int r3 = r3.g
            int r14 = r14 + r3
            if (r1 >= r11) goto L_0x01f0
            if (r1 >= r9) goto L_0x01f0
            v.f r2 = r2.f5829i
            int r2 = r2.f5803f
            int r2 = -r2
            int r14 = r14 + r2
        L_0x01f0:
            int r1 = r1 + 1
            r23 = r8
            goto L_0x01c3
        L_0x01f5:
            r8 = r23
            goto L_0x01fc
        L_0x01f8:
            r8 = r23
            r14 = r21
        L_0x01fc:
            int r1 = r0.f5790l
            r2 = 2
            if (r1 != r2) goto L_0x0207
            if (r13 != 0) goto L_0x0207
            r1 = 0
            r0.f5790l = r1
            goto L_0x0215
        L_0x0207:
            r1 = 0
            goto L_0x0215
        L_0x0209:
            r22 = r1
            r24 = r3
            r15 = r21
            r8 = r23
            r1 = 0
            r2 = 2
            r21 = r14
        L_0x0215:
            if (r14 <= r4) goto L_0x0219
            r0.f5790l = r2
        L_0x0219:
            if (r6 <= 0) goto L_0x0221
            if (r5 != 0) goto L_0x0221
            if (r8 != r9) goto L_0x0221
            r0.f5790l = r2
        L_0x0221:
            int r2 = r0.f5790l
            r3 = 1
            if (r2 != r3) goto L_0x02a8
            if (r6 <= r3) goto L_0x022c
            int r4 = r4 - r14
            int r6 = r6 - r3
            int r4 = r4 / r6
            goto L_0x0233
        L_0x022c:
            if (r6 != r3) goto L_0x0232
            int r4 = r4 - r14
            r2 = 2
            int r4 = r4 / r2
            goto L_0x0233
        L_0x0232:
            r4 = r1
        L_0x0233:
            if (r5 <= 0) goto L_0x0236
            r4 = r1
        L_0x0236:
            r5 = r1
            r1 = r22
        L_0x0239:
            if (r5 >= r7) goto L_0x03b3
            if (r24 == 0) goto L_0x0242
            int r2 = r5 + 1
            int r2 = r7 - r2
            goto L_0x0243
        L_0x0242:
            r2 = r5
        L_0x0243:
            java.lang.Object r2 = r15.get(r2)
            v.o r2 = (v.o) r2
            u.d r3 = r2.f5823b
            int r3 = r3.f5570g0
            v.f r6 = r2.f5829i
            v.f r10 = r2.f5828h
            r12 = 8
            if (r3 != r12) goto L_0x025c
            r10.d(r1)
            r6.d(r1)
            goto L_0x02a5
        L_0x025c:
            if (r5 <= 0) goto L_0x0263
            if (r24 == 0) goto L_0x0262
            int r1 = r1 - r4
            goto L_0x0263
        L_0x0262:
            int r1 = r1 + r4
        L_0x0263:
            if (r5 <= 0) goto L_0x026e
            if (r5 < r8) goto L_0x026e
            int r3 = r10.f5803f
            if (r24 == 0) goto L_0x026d
            int r1 = r1 - r3
            goto L_0x026e
        L_0x026d:
            int r1 = r1 + r3
        L_0x026e:
            if (r24 == 0) goto L_0x0274
            r6.d(r1)
            goto L_0x0277
        L_0x0274:
            r10.d(r1)
        L_0x0277:
            v.g r3 = r2.f5826e
            int r12 = r3.g
            int r13 = r2.f5825d
            r14 = 3
            if (r13 != r14) goto L_0x0287
            int r13 = r2.f5822a
            r14 = 1
            if (r13 != r14) goto L_0x0287
            int r12 = r3.f5809m
        L_0x0287:
            if (r24 == 0) goto L_0x028b
            int r1 = r1 - r12
            goto L_0x028c
        L_0x028b:
            int r1 = r1 + r12
        L_0x028c:
            if (r24 == 0) goto L_0x0293
            r10.d(r1)
        L_0x0291:
            r3 = 1
            goto L_0x0297
        L_0x0293:
            r6.d(r1)
            goto L_0x0291
        L_0x0297:
            r2.g = r3
            if (r5 >= r11) goto L_0x02a5
            if (r5 >= r9) goto L_0x02a5
            int r2 = r6.f5803f
            int r2 = -r2
            if (r24 == 0) goto L_0x02a4
            int r1 = r1 - r2
            goto L_0x02a5
        L_0x02a4:
            int r1 = r1 + r2
        L_0x02a5:
            int r5 = r5 + 1
            goto L_0x0239
        L_0x02a8:
            if (r2 != 0) goto L_0x0321
            int r4 = r4 - r14
            r2 = 1
            int r6 = r6 + r2
            int r4 = r4 / r6
            if (r5 <= 0) goto L_0x02b1
            r4 = r1
        L_0x02b1:
            r5 = r1
            r1 = r22
        L_0x02b4:
            if (r5 >= r7) goto L_0x03b3
            if (r24 == 0) goto L_0x02bd
            int r2 = r5 + 1
            int r2 = r7 - r2
            goto L_0x02be
        L_0x02bd:
            r2 = r5
        L_0x02be:
            java.lang.Object r2 = r15.get(r2)
            v.o r2 = (v.o) r2
            u.d r3 = r2.f5823b
            int r3 = r3.f5570g0
            v.f r6 = r2.f5829i
            v.f r10 = r2.f5828h
            r12 = 8
            if (r3 != r12) goto L_0x02d7
            r10.d(r1)
            r6.d(r1)
            goto L_0x031e
        L_0x02d7:
            if (r24 == 0) goto L_0x02db
            int r1 = r1 - r4
            goto L_0x02dc
        L_0x02db:
            int r1 = r1 + r4
        L_0x02dc:
            if (r5 <= 0) goto L_0x02e7
            if (r5 < r8) goto L_0x02e7
            int r3 = r10.f5803f
            if (r24 == 0) goto L_0x02e6
            int r1 = r1 - r3
            goto L_0x02e7
        L_0x02e6:
            int r1 = r1 + r3
        L_0x02e7:
            if (r24 == 0) goto L_0x02ed
            r6.d(r1)
            goto L_0x02f0
        L_0x02ed:
            r10.d(r1)
        L_0x02f0:
            v.g r3 = r2.f5826e
            int r12 = r3.g
            int r13 = r2.f5825d
            r14 = 3
            if (r13 != r14) goto L_0x0304
            int r2 = r2.f5822a
            r13 = 1
            if (r2 != r13) goto L_0x0304
            int r2 = r3.f5809m
            int r12 = java.lang.Math.min(r12, r2)
        L_0x0304:
            if (r24 == 0) goto L_0x0308
            int r1 = r1 - r12
            goto L_0x0309
        L_0x0308:
            int r1 = r1 + r12
        L_0x0309:
            if (r24 == 0) goto L_0x030f
            r10.d(r1)
            goto L_0x0312
        L_0x030f:
            r6.d(r1)
        L_0x0312:
            if (r5 >= r11) goto L_0x031e
            if (r5 >= r9) goto L_0x031e
            int r2 = r6.f5803f
            int r2 = -r2
            if (r24 == 0) goto L_0x031d
            int r1 = r1 - r2
            goto L_0x031e
        L_0x031d:
            int r1 = r1 + r2
        L_0x031e:
            int r5 = r5 + 1
            goto L_0x02b4
        L_0x0321:
            r3 = 2
            if (r2 != r3) goto L_0x03b3
            int r2 = r0.f5827f
            if (r2 != 0) goto L_0x032d
            u.d r2 = r0.f5823b
            float r2 = r2.f5565d0
            goto L_0x0331
        L_0x032d:
            u.d r2 = r0.f5823b
            float r2 = r2.f5567e0
        L_0x0331:
            if (r24 == 0) goto L_0x0337
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r3 - r2
        L_0x0337:
            int r4 = r4 - r14
            float r3 = (float) r4
            float r3 = r3 * r2
            r2 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 + r2
            int r2 = (int) r3
            if (r2 < 0) goto L_0x0342
            if (r5 <= 0) goto L_0x0343
        L_0x0342:
            r2 = r1
        L_0x0343:
            if (r24 == 0) goto L_0x0348
            int r2 = r22 - r2
            goto L_0x034a
        L_0x0348:
            int r2 = r22 + r2
        L_0x034a:
            r5 = r1
        L_0x034b:
            if (r5 >= r7) goto L_0x03b3
            if (r24 == 0) goto L_0x0354
            int r1 = r5 + 1
            int r1 = r7 - r1
            goto L_0x0355
        L_0x0354:
            r1 = r5
        L_0x0355:
            java.lang.Object r1 = r15.get(r1)
            v.o r1 = (v.o) r1
            u.d r3 = r1.f5823b
            int r3 = r3.f5570g0
            v.f r4 = r1.f5829i
            v.f r6 = r1.f5828h
            r10 = 8
            if (r3 != r10) goto L_0x0370
            r6.d(r2)
            r4.d(r2)
            r13 = 1
            r14 = 3
            goto L_0x03b0
        L_0x0370:
            if (r5 <= 0) goto L_0x037b
            if (r5 < r8) goto L_0x037b
            int r3 = r6.f5803f
            if (r24 == 0) goto L_0x037a
            int r2 = r2 - r3
            goto L_0x037b
        L_0x037a:
            int r2 = r2 + r3
        L_0x037b:
            if (r24 == 0) goto L_0x0381
            r4.d(r2)
            goto L_0x0384
        L_0x0381:
            r6.d(r2)
        L_0x0384:
            v.g r3 = r1.f5826e
            int r12 = r3.g
            int r13 = r1.f5825d
            r14 = 3
            if (r13 != r14) goto L_0x0395
            int r1 = r1.f5822a
            r13 = 1
            if (r1 != r13) goto L_0x0396
            int r12 = r3.f5809m
            goto L_0x0396
        L_0x0395:
            r13 = 1
        L_0x0396:
            if (r24 == 0) goto L_0x039a
            int r2 = r2 - r12
            goto L_0x039b
        L_0x039a:
            int r2 = r2 + r12
        L_0x039b:
            if (r24 == 0) goto L_0x03a1
            r6.d(r2)
            goto L_0x03a4
        L_0x03a1:
            r4.d(r2)
        L_0x03a4:
            if (r5 >= r11) goto L_0x03b0
            if (r5 >= r9) goto L_0x03b0
            int r1 = r4.f5803f
            int r1 = -r1
            if (r24 == 0) goto L_0x03af
            int r2 = r2 - r1
            goto L_0x03b0
        L_0x03af:
            int r2 = r2 + r1
        L_0x03b0:
            int r5 = r5 + 1
            goto L_0x034b
        L_0x03b3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C0447c.a(v.d):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0069, code lost:
        if (r1 != null) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x009d, code lost:
        if (r1 != null) goto L_0x009f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r7 = this;
            java.util.ArrayList r0 = r7.f5789k
            java.util.Iterator r1 = r0.iterator()
        L_0x0006:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0016
            java.lang.Object r2 = r1.next()
            v.o r2 = (v.o) r2
            r2.d()
            goto L_0x0006
        L_0x0016:
            int r1 = r0.size()
            r2 = 1
            if (r1 >= r2) goto L_0x001e
            return
        L_0x001e:
            r3 = 0
            java.lang.Object r4 = r0.get(r3)
            v.o r4 = (v.o) r4
            u.d r4 = r4.f5823b
            int r1 = r1 - r2
            java.lang.Object r0 = r0.get(r1)
            v.o r0 = (v.o) r0
            u.d r0 = r0.f5823b
            int r1 = r7.f5827f
            v.f r5 = r7.f5829i
            v.f r6 = r7.f5828h
            if (r1 != 0) goto L_0x006c
            u.c r1 = r4.f5541I
            u.c r0 = r0.f5543K
            v.f r2 = v.o.i(r1, r3)
            int r1 = r1.e()
            u.d r4 = r7.m()
            if (r4 == 0) goto L_0x0050
            u.c r1 = r4.f5541I
            int r1 = r1.e()
        L_0x0050:
            if (r2 == 0) goto L_0x0055
            v.o.b(r6, r2, r1)
        L_0x0055:
            v.f r1 = v.o.i(r0, r3)
            int r0 = r0.e()
            u.d r2 = r7.n()
            if (r2 == 0) goto L_0x0069
            u.c r0 = r2.f5543K
            int r0 = r0.e()
        L_0x0069:
            if (r1 == 0) goto L_0x00a3
            goto L_0x009f
        L_0x006c:
            u.c r1 = r4.f5542J
            u.c r0 = r0.f5544L
            v.f r3 = v.o.i(r1, r2)
            int r1 = r1.e()
            u.d r4 = r7.m()
            if (r4 == 0) goto L_0x0084
            u.c r1 = r4.f5542J
            int r1 = r1.e()
        L_0x0084:
            if (r3 == 0) goto L_0x0089
            v.o.b(r6, r3, r1)
        L_0x0089:
            v.f r1 = v.o.i(r0, r2)
            int r0 = r0.e()
            u.d r2 = r7.n()
            if (r2 == 0) goto L_0x009d
            u.c r0 = r2.f5544L
            int r0 = r0.e()
        L_0x009d:
            if (r1 == 0) goto L_0x00a3
        L_0x009f:
            int r0 = -r0
            v.o.b(r5, r1, r0)
        L_0x00a3:
            r6.f5798a = r7
            r5.f5798a = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C0447c.d():void");
    }

    public final void e() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f5789k;
            if (i2 < arrayList.size()) {
                ((o) arrayList.get(i2)).e();
                i2++;
            } else {
                return;
            }
        }
    }

    public final void f() {
        this.f5824c = null;
        Iterator it = this.f5789k.iterator();
        while (it.hasNext()) {
            ((o) it.next()).f();
        }
    }

    public final long j() {
        ArrayList arrayList = this.f5789k;
        int size = arrayList.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            o oVar = (o) arrayList.get(i2);
            j2 = ((long) oVar.f5829i.f5803f) + oVar.j() + j2 + ((long) oVar.f5828h.f5803f);
        }
        return j2;
    }

    public final boolean k() {
        ArrayList arrayList = this.f5789k;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((o) arrayList.get(i2)).k()) {
                return false;
            }
        }
        return true;
    }

    public final d m() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f5789k;
            if (i2 >= arrayList.size()) {
                return null;
            }
            d dVar = ((o) arrayList.get(i2)).f5823b;
            if (dVar.f5570g0 != 8) {
                return dVar;
            }
            i2++;
        }
    }

    public final d n() {
        ArrayList arrayList = this.f5789k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = ((o) arrayList.get(size)).f5823b;
            if (dVar.f5570g0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ChainRun ");
        if (this.f5827f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb.append(str);
        Iterator it = this.f5789k.iterator();
        while (it.hasNext()) {
            sb.append("<");
            sb.append((o) it.next());
            sb.append("> ");
        }
        return sb.toString();
    }
}
