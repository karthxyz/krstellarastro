package u;

import androidx.constraintlayout.widget.f;
import java.util.ArrayList;
import s.c;
import v.C0446b;

public final class g extends i {

    /* renamed from: A0  reason: collision with root package name */
    public int f5635A0;

    /* renamed from: B0  reason: collision with root package name */
    public C0446b f5636B0;

    /* renamed from: C0  reason: collision with root package name */
    public f f5637C0;

    /* renamed from: D0  reason: collision with root package name */
    public int f5638D0;

    /* renamed from: E0  reason: collision with root package name */
    public int f5639E0;

    /* renamed from: F0  reason: collision with root package name */
    public int f5640F0;

    /* renamed from: G0  reason: collision with root package name */
    public int f5641G0;

    /* renamed from: H0  reason: collision with root package name */
    public int f5642H0;

    /* renamed from: I0  reason: collision with root package name */
    public int f5643I0;

    /* renamed from: J0  reason: collision with root package name */
    public float f5644J0;

    /* renamed from: K0  reason: collision with root package name */
    public float f5645K0;
    public float L0;

    /* renamed from: M0  reason: collision with root package name */
    public float f5646M0;

    /* renamed from: N0  reason: collision with root package name */
    public float f5647N0;

    /* renamed from: O0  reason: collision with root package name */
    public float f5648O0;

    /* renamed from: P0  reason: collision with root package name */
    public int f5649P0;

    /* renamed from: Q0  reason: collision with root package name */
    public int f5650Q0;

    /* renamed from: R0  reason: collision with root package name */
    public int f5651R0;

    /* renamed from: S0  reason: collision with root package name */
    public int f5652S0;

    /* renamed from: T0  reason: collision with root package name */
    public int f5653T0;

    /* renamed from: U0  reason: collision with root package name */
    public int f5654U0;

    /* renamed from: V0  reason: collision with root package name */
    public int f5655V0;

    /* renamed from: W0  reason: collision with root package name */
    public ArrayList f5656W0;

    /* renamed from: X0  reason: collision with root package name */
    public d[] f5657X0;

    /* renamed from: Y0  reason: collision with root package name */
    public d[] f5658Y0;

    /* renamed from: Z0  reason: collision with root package name */
    public int[] f5659Z0;

    /* renamed from: a1  reason: collision with root package name */
    public d[] f5660a1;

    /* renamed from: b1  reason: collision with root package name */
    public int f5661b1;

    /* renamed from: s0  reason: collision with root package name */
    public int f5662s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f5663t0;

    /* renamed from: u0  reason: collision with root package name */
    public int f5664u0;

    /* renamed from: v0  reason: collision with root package name */
    public int f5665v0;

    /* renamed from: w0  reason: collision with root package name */
    public int f5666w0;

    /* renamed from: x0  reason: collision with root package name */
    public int f5667x0;

    /* renamed from: y0  reason: collision with root package name */
    public boolean f5668y0;

    /* renamed from: z0  reason: collision with root package name */
    public int f5669z0;

    public final void S() {
        for (int i2 = 0; i2 < this.f5677r0; i2++) {
            d dVar = this.f5676q0[i2];
            if (dVar != null) {
                dVar.F = true;
            }
        }
    }

    public final int T(d dVar, int i2) {
        if (dVar == null) {
            return 0;
        }
        int[] iArr = dVar.f5587p0;
        if (iArr[1] == 3) {
            int i3 = dVar.f5590s;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (dVar.f5597z * ((float) i2));
                if (i4 != dVar.k()) {
                    dVar.g = true;
                    W(iArr[0], dVar.q(), 1, i4, dVar);
                }
                return i4;
            } else if (i3 == 1) {
                return dVar.k();
            } else {
                if (i3 == 3) {
                    return (int) ((((float) dVar.q()) * dVar.f5554W) + 0.5f);
                }
            }
        }
        return dVar.k();
    }

    public final int U(d dVar, int i2) {
        if (dVar == null) {
            return 0;
        }
        int[] iArr = dVar.f5587p0;
        if (iArr[0] == 3) {
            int i3 = dVar.f5589r;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (dVar.f5594w * ((float) i2));
                if (i4 != dVar.q()) {
                    dVar.g = true;
                    W(1, i4, iArr[1], dVar.k(), dVar);
                }
                return i4;
            } else if (i3 == 1) {
                return dVar.q();
            } else {
                if (i3 == 3) {
                    return (int) ((((float) dVar.k()) * dVar.f5554W) + 0.5f);
                }
            }
        }
        return dVar.q();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v0, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: u.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v3, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v6, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v7, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v8, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v9, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0097, code lost:
        if (r8.f5639E0 == -1) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00a4, code lost:
        if (r8.f5639E0 == -1) goto L_0x0099;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:376:0x0764  */
    /* JADX WARNING: Removed duplicated region for block: B:378:0x076a  */
    /* JADX WARNING: Removed duplicated region for block: B:383:0x077a  */
    /* JADX WARNING: Removed duplicated region for block: B:384:0x077d  */
    /* JADX WARNING: Removed duplicated region for block: B:391:0x0799  */
    /* JADX WARNING: Removed duplicated region for block: B:392:0x079b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void V(int r40, int r41, int r42, int r43) {
        /*
            r39 = this;
            r8 = r39
            r9 = r40
            r10 = r41
            r11 = r42
            r12 = r43
            int r0 = r8.f5677r0
            r13 = 2
            r14 = 3
            r15 = 0
            r7 = 1
            if (r0 <= 0) goto L_0x0078
            u.d r0 = r8.f5551T
            if (r0 == 0) goto L_0x001b
            u.e r0 = (u.e) r0
            androidx.constraintlayout.widget.f r0 = r0.f5613u0
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            if (r0 != 0) goto L_0x0025
            r8.f5669z0 = r15
            r8.f5635A0 = r15
            r8.f5668y0 = r15
            return
        L_0x0025:
            r2 = r15
        L_0x0026:
            int r3 = r8.f5677r0
            if (r2 >= r3) goto L_0x0078
            u.d[] r3 = r8.f5676q0
            r3 = r3[r2]
            if (r3 != 0) goto L_0x0031
            goto L_0x0075
        L_0x0031:
            boolean r4 = r3 instanceof u.h
            if (r4 == 0) goto L_0x0036
            goto L_0x0075
        L_0x0036:
            int r4 = r3.j(r15)
            int r5 = r3.j(r7)
            if (r4 != r14) goto L_0x004b
            int r6 = r3.f5589r
            if (r6 == r7) goto L_0x004b
            if (r5 != r14) goto L_0x004b
            int r6 = r3.f5590s
            if (r6 == r7) goto L_0x004b
            goto L_0x0075
        L_0x004b:
            if (r4 != r14) goto L_0x004e
            r4 = r13
        L_0x004e:
            if (r5 != r14) goto L_0x0051
            r5 = r13
        L_0x0051:
            v.b r6 = r8.f5636B0
            r6.f5780a = r4
            r6.f5781b = r5
            int r4 = r3.q()
            r6.f5782c = r4
            int r4 = r3.k()
            r6.f5783d = r4
            r0.b(r3, r6)
            int r4 = r6.f5784e
            r3.O(r4)
            int r4 = r6.f5785f
            r3.L(r4)
            int r4 = r6.g
            r3.I(r4)
        L_0x0075:
            int r2 = r2 + 1
            goto L_0x0026
        L_0x0078:
            int r6 = r8.f5666w0
            int r5 = r8.f5667x0
            int r4 = r8.f5662s0
            int r3 = r8.f5663t0
            int[] r2 = new int[r13]
            int r0 = r10 - r6
            int r0 = r0 - r5
            int r1 = r8.f5655V0
            if (r1 != r7) goto L_0x008c
            int r0 = r12 - r4
            int r0 = r0 - r3
        L_0x008c:
            r14 = -1
            if (r1 != 0) goto L_0x009c
            int r1 = r8.f5638D0
            if (r1 != r14) goto L_0x0095
            r8.f5638D0 = r15
        L_0x0095:
            int r1 = r8.f5639E0
            if (r1 != r14) goto L_0x00a7
        L_0x0099:
            r8.f5639E0 = r15
            goto L_0x00a7
        L_0x009c:
            int r1 = r8.f5638D0
            if (r1 != r14) goto L_0x00a2
            r8.f5638D0 = r15
        L_0x00a2:
            int r1 = r8.f5639E0
            if (r1 != r14) goto L_0x00a7
            goto L_0x0099
        L_0x00a7:
            u.d[] r1 = r8.f5676q0
            r14 = r15
            r18 = r14
        L_0x00ac:
            int r15 = r8.f5677r0
            r13 = 8
            if (r14 >= r15) goto L_0x00c0
            u.d[] r15 = r8.f5676q0
            r15 = r15[r14]
            int r15 = r15.f5570g0
            if (r15 != r13) goto L_0x00bc
            int r18 = r18 + 1
        L_0x00bc:
            int r14 = r14 + 1
            r13 = 2
            goto L_0x00ac
        L_0x00c0:
            if (r18 <= 0) goto L_0x00df
            int r15 = r15 - r18
            u.d[] r1 = new u.d[r15]
            r14 = 0
            r15 = 0
        L_0x00c8:
            int r7 = r8.f5677r0
            if (r14 >= r7) goto L_0x00df
            u.d[] r7 = r8.f5676q0
            r7 = r7[r14]
            r20 = r0
            int r0 = r7.f5570g0
            if (r0 == r13) goto L_0x00da
            r1[r15] = r7
            int r15 = r15 + 1
        L_0x00da:
            int r14 = r14 + 1
            r0 = r20
            goto L_0x00c8
        L_0x00df:
            r20 = r0
            r13 = r1
            r8.f5660a1 = r13
            r8.f5661b1 = r15
            int r0 = r8.f5653T0
            java.util.ArrayList r14 = r8.f5656W0
            if (r0 == 0) goto L_0x06c8
            u.c r7 = r8.f5542J
            u.c r1 = r8.f5541I
            u.c r12 = r8.f5543K
            r28 = r12
            u.c r12 = r8.f5544L
            r29 = r12
            int[] r12 = r8.f5587p0
            r21 = r7
            r7 = 1
            if (r0 == r7) goto L_0x04ab
            r7 = 2
            if (r0 == r7) goto L_0x0362
            r7 = 3
            if (r0 == r7) goto L_0x0113
        L_0x0105:
            r31 = r2
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
        L_0x010f:
            r1 = 0
            r2 = 1
            goto L_0x0750
        L_0x0113:
            int r7 = r8.f5655V0
            if (r15 != 0) goto L_0x0118
            goto L_0x0105
        L_0x0118:
            r14.clear()
            u.f r0 = new u.f
            r22 = r3
            u.c r3 = r8.f5541I
            r23 = r4
            u.c r4 = r8.f5542J
            r24 = r5
            u.c r5 = r8.f5543K
            r25 = r6
            u.c r6 = r8.f5544L
            r16 = r0
            r30 = r20
            r20 = r1
            r1 = r39
            r31 = r2
            r2 = r7
            r32 = r22
            r33 = r23
            r34 = r24
            r35 = r25
            r36 = r7
            r18 = r21
            r11 = 1
            r7 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r14.add(r0)
            if (r36 != 0) goto L_0x01dd
            r1 = 0
            r2 = 0
            r3 = 0
            r7 = 0
        L_0x0153:
            if (r7 >= r15) goto L_0x01d9
            int r1 = r1 + r11
            r6 = r13[r7]
            r5 = r30
            int r16 = r8.U(r6, r5)
            int[] r4 = r6.f5587p0
            r21 = 0
            r4 = r4[r21]
            r11 = 3
            if (r4 != r11) goto L_0x0169
            int r2 = r2 + 1
        L_0x0169:
            r11 = r2
            if (r3 == r5) goto L_0x0173
            int r2 = r8.f5649P0
            int r2 = r2 + r3
            int r2 = r2 + r16
            if (r2 <= r5) goto L_0x0179
        L_0x0173:
            u.d r2 = r0.f5620b
            if (r2 == 0) goto L_0x0179
            r2 = 1
            goto L_0x017a
        L_0x0179:
            r2 = 0
        L_0x017a:
            if (r2 != 0) goto L_0x0185
            if (r7 <= 0) goto L_0x0185
            int r4 = r8.f5654U0
            if (r4 <= 0) goto L_0x0185
            if (r1 <= r4) goto L_0x0185
            goto L_0x0187
        L_0x0185:
            if (r2 == 0) goto L_0x01b8
        L_0x0187:
            u.f r4 = new u.f
            u.c r3 = r8.f5541I
            u.c r2 = r8.f5542J
            u.c r1 = r8.f5543K
            u.c r0 = r8.f5544L
            r21 = r0
            r0 = r4
            r22 = r1
            r1 = r39
            r23 = r2
            r2 = r36
            r24 = r11
            r11 = r4
            r4 = r23
            r37 = r5
            r5 = r22
            r10 = r6
            r6 = r21
            r9 = r7
            r7 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.n = r9
            r14.add(r11)
            r0 = r11
            r3 = r16
            r1 = 1
            goto L_0x01c9
        L_0x01b8:
            r37 = r5
            r10 = r6
            r9 = r7
            r24 = r11
            if (r9 <= 0) goto L_0x01c7
            int r2 = r8.f5649P0
            int r2 = r2 + r16
            int r2 = r2 + r3
            r3 = r2
            goto L_0x01c9
        L_0x01c7:
            r3 = r16
        L_0x01c9:
            r0.a(r10)
            int r7 = r9 + 1
            r9 = r40
            r10 = r41
            r2 = r24
            r30 = r37
            r11 = 1
            goto L_0x0153
        L_0x01d9:
            r11 = r30
            goto L_0x0255
        L_0x01dd:
            r37 = r30
            r1 = 0
            r2 = 0
            r3 = 0
            r9 = 0
        L_0x01e3:
            if (r9 >= r15) goto L_0x0253
            r4 = 1
            int r7 = r1 + 1
            r10 = r13[r9]
            r11 = r37
            int r16 = r8.T(r10, r11)
            int[] r1 = r10.f5587p0
            r1 = r1[r4]
            r4 = 3
            if (r1 != r4) goto L_0x01f9
            int r2 = r2 + 1
        L_0x01f9:
            r21 = r2
            if (r3 == r11) goto L_0x0204
            int r1 = r8.f5650Q0
            int r1 = r1 + r3
            int r1 = r1 + r16
            if (r1 <= r11) goto L_0x020a
        L_0x0204:
            u.d r1 = r0.f5620b
            if (r1 == 0) goto L_0x020a
            r1 = 1
            goto L_0x020b
        L_0x020a:
            r1 = 0
        L_0x020b:
            if (r1 != 0) goto L_0x0216
            if (r9 <= 0) goto L_0x0216
            int r2 = r8.f5654U0
            if (r2 <= 0) goto L_0x0216
            if (r7 <= r2) goto L_0x0216
            goto L_0x0218
        L_0x0216:
            if (r1 == 0) goto L_0x0238
        L_0x0218:
            u.f r7 = new u.f
            u.c r3 = r8.f5541I
            u.c r4 = r8.f5542J
            u.c r5 = r8.f5543K
            u.c r6 = r8.f5544L
            r0 = r7
            r1 = r39
            r2 = r36
            r37 = r13
            r13 = r7
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r13.n = r9
            r14.add(r13)
            r0 = r13
            r3 = r16
            r1 = 1
            goto L_0x0247
        L_0x0238:
            r37 = r13
            if (r9 <= 0) goto L_0x0244
            int r1 = r8.f5650Q0
            int r1 = r1 + r16
            int r1 = r1 + r3
            r3 = r1
            r1 = r7
            goto L_0x0247
        L_0x0244:
            r1 = r7
            r3 = r16
        L_0x0247:
            r0.a(r10)
            int r9 = r9 + 1
            r2 = r21
            r13 = r37
            r37 = r11
            goto L_0x01e3
        L_0x0253:
            r11 = r37
        L_0x0255:
            int r0 = r14.size()
            int r1 = r8.f5666w0
            int r3 = r8.f5662s0
            int r4 = r8.f5667x0
            int r5 = r8.f5663t0
            r6 = 0
            r7 = r12[r6]
            r6 = 2
            if (r7 == r6) goto L_0x026f
            r7 = 1
            r9 = r12[r7]
            if (r9 != r6) goto L_0x026d
            goto L_0x026f
        L_0x026d:
            r7 = 0
            goto L_0x0270
        L_0x026f:
            r7 = 1
        L_0x0270:
            if (r2 <= 0) goto L_0x0291
            if (r7 == 0) goto L_0x0291
            r2 = 0
        L_0x0275:
            if (r2 >= r0) goto L_0x0291
            java.lang.Object r6 = r14.get(r2)
            u.f r6 = (u.f) r6
            if (r36 != 0) goto L_0x0289
            int r7 = r6.d()
        L_0x0283:
            int r7 = r11 - r7
            r6.e(r7)
            goto L_0x028e
        L_0x0289:
            int r7 = r6.c()
            goto L_0x0283
        L_0x028e:
            int r2 = r2 + 1
            goto L_0x0275
        L_0x0291:
            r6 = r3
            r2 = r18
            r13 = r28
            r12 = r29
            r7 = 0
            r9 = 0
            r10 = 0
            r3 = r1
            r1 = r20
        L_0x029e:
            if (r7 >= r0) goto L_0x035a
            java.lang.Object r15 = r14.get(r7)
            u.f r15 = (u.f) r15
            if (r36 != 0) goto L_0x02fc
            int r5 = r0 + -1
            if (r7 >= r5) goto L_0x02bd
            int r5 = r7 + 1
            java.lang.Object r5 = r14.get(r5)
            u.f r5 = (u.f) r5
            u.d r5 = r5.f5620b
            u.c r5 = r5.f5542J
            r12 = r5
            r38 = r14
            r5 = 0
            goto L_0x02c3
        L_0x02bd:
            int r5 = r8.f5663t0
            r38 = r14
            r12 = r29
        L_0x02c3:
            u.d r14 = r15.f5620b
            u.c r14 = r14.f5544L
            r17 = r15
            r18 = r36
            r19 = r1
            r20 = r2
            r21 = r13
            r22 = r12
            r23 = r3
            r24 = r6
            r25 = r4
            r26 = r5
            r27 = r11
            r17.f(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            int r2 = r15.d()
            int r2 = java.lang.Math.max(r9, r2)
            int r6 = r15.c()
            int r6 = r6 + r10
            if (r7 <= 0) goto L_0x02f2
            int r9 = r8.f5650Q0
            int r6 = r6 + r9
        L_0x02f2:
            r16 = r0
            r9 = r2
            r10 = r6
            r0 = r13
            r2 = r14
            r13 = r38
            r6 = 0
            goto L_0x0352
        L_0x02fc:
            r38 = r14
            int r4 = r0 + -1
            if (r7 >= r4) goto L_0x0314
            int r4 = r7 + 1
            r13 = r38
            java.lang.Object r4 = r13.get(r4)
            u.f r4 = (u.f) r4
            u.d r4 = r4.f5620b
            u.c r4 = r4.f5541I
            r16 = r0
            r14 = 0
            goto L_0x031d
        L_0x0314:
            r13 = r38
            int r4 = r8.f5667x0
            r16 = r0
            r14 = r4
            r4 = r28
        L_0x031d:
            u.d r0 = r15.f5620b
            u.c r0 = r0.f5543K
            r17 = r15
            r18 = r36
            r19 = r1
            r20 = r2
            r21 = r4
            r22 = r12
            r23 = r3
            r24 = r6
            r25 = r14
            r26 = r5
            r27 = r11
            r17.f(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            int r1 = r15.d()
            int r1 = r1 + r9
            int r3 = r15.c()
            int r3 = java.lang.Math.max(r10, r3)
            if (r7 <= 0) goto L_0x034c
            int r9 = r8.f5649P0
            int r1 = r1 + r9
        L_0x034c:
            r9 = r1
            r10 = r3
            r3 = 0
            r1 = r0
            r0 = r4
            r4 = r14
        L_0x0352:
            int r7 = r7 + 1
            r14 = r13
            r13 = r0
            r0 = r16
            goto L_0x029e
        L_0x035a:
            r0 = 0
            r31[r0] = r9
            r0 = 1
            r31[r0] = r10
            goto L_0x010f
        L_0x0362:
            r31 = r2
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r37 = r13
            r11 = r20
            int r0 = r8.f5655V0
            int r1 = r8.f5654U0
            if (r0 != 0) goto L_0x0399
            if (r1 > 0) goto L_0x0397
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x037b:
            if (r1 >= r15) goto L_0x0395
            if (r1 <= 0) goto L_0x0382
            int r4 = r8.f5649P0
            int r2 = r2 + r4
        L_0x0382:
            r4 = r37[r1]
            if (r4 != 0) goto L_0x0387
            goto L_0x0392
        L_0x0387:
            int r4 = r8.U(r4, r11)
            int r4 = r4 + r2
            if (r4 <= r11) goto L_0x038f
            goto L_0x0395
        L_0x038f:
            int r3 = r3 + 1
            r2 = r4
        L_0x0392:
            int r1 = r1 + 1
            goto L_0x037b
        L_0x0395:
            r1 = 0
            goto L_0x03ba
        L_0x0397:
            r3 = r1
            goto L_0x0395
        L_0x0399:
            if (r1 > 0) goto L_0x03b9
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x039e:
            if (r1 >= r15) goto L_0x03b8
            if (r1 <= 0) goto L_0x03a5
            int r4 = r8.f5650Q0
            int r2 = r2 + r4
        L_0x03a5:
            r4 = r37[r1]
            if (r4 != 0) goto L_0x03aa
            goto L_0x03b5
        L_0x03aa:
            int r4 = r8.T(r4, r11)
            int r4 = r4 + r2
            if (r4 <= r11) goto L_0x03b2
            goto L_0x03b8
        L_0x03b2:
            int r3 = r3 + 1
            r2 = r4
        L_0x03b5:
            int r1 = r1 + 1
            goto L_0x039e
        L_0x03b8:
            r1 = r3
        L_0x03b9:
            r3 = 0
        L_0x03ba:
            int[] r2 = r8.f5659Z0
            if (r2 != 0) goto L_0x03c3
            r2 = 2
            int[] r2 = new int[r2]
            r8.f5659Z0 = r2
        L_0x03c3:
            if (r1 != 0) goto L_0x03c8
            r2 = 1
            if (r0 == r2) goto L_0x03cc
        L_0x03c8:
            if (r3 != 0) goto L_0x03ce
            if (r0 != 0) goto L_0x03ce
        L_0x03cc:
            r7 = 1
            goto L_0x03cf
        L_0x03ce:
            r7 = 0
        L_0x03cf:
            if (r7 != 0) goto L_0x04a1
            if (r0 != 0) goto L_0x03dd
            float r1 = (float) r15
            float r2 = (float) r3
            float r1 = r1 / r2
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            goto L_0x03e6
        L_0x03dd:
            float r2 = (float) r15
            float r3 = (float) r1
            float r2 = r2 / r3
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            int r3 = (int) r2
        L_0x03e6:
            u.d[] r2 = r8.f5658Y0
            if (r2 == 0) goto L_0x03ed
            int r4 = r2.length
            if (r4 >= r3) goto L_0x03ef
        L_0x03ed:
            r4 = 0
            goto L_0x03f4
        L_0x03ef:
            r4 = 0
            java.util.Arrays.fill(r2, r4)
            goto L_0x03f8
        L_0x03f4:
            u.d[] r2 = new u.d[r3]
            r8.f5658Y0 = r2
        L_0x03f8:
            u.d[] r2 = r8.f5657X0
            if (r2 == 0) goto L_0x0404
            int r5 = r2.length
            if (r5 >= r1) goto L_0x0400
            goto L_0x0404
        L_0x0400:
            java.util.Arrays.fill(r2, r4)
            goto L_0x0408
        L_0x0404:
            u.d[] r2 = new u.d[r1]
            r8.f5657X0 = r2
        L_0x0408:
            r2 = 0
        L_0x0409:
            if (r2 >= r3) goto L_0x0454
            r4 = 0
        L_0x040c:
            if (r4 >= r1) goto L_0x044f
            int r5 = r4 * r3
            int r5 = r5 + r2
            r6 = 1
            if (r0 != r6) goto L_0x0417
            int r5 = r2 * r1
            int r5 = r5 + r4
        L_0x0417:
            r9 = r37
            int r6 = r9.length
            if (r5 < r6) goto L_0x041d
            goto L_0x044a
        L_0x041d:
            r5 = r9[r5]
            if (r5 != 0) goto L_0x0422
            goto L_0x044a
        L_0x0422:
            int r6 = r8.U(r5, r11)
            u.d[] r10 = r8.f5658Y0
            r10 = r10[r2]
            if (r10 == 0) goto L_0x0432
            int r10 = r10.q()
            if (r10 >= r6) goto L_0x0436
        L_0x0432:
            u.d[] r6 = r8.f5658Y0
            r6[r2] = r5
        L_0x0436:
            int r6 = r8.T(r5, r11)
            u.d[] r10 = r8.f5657X0
            r10 = r10[r4]
            if (r10 == 0) goto L_0x0446
            int r10 = r10.k()
            if (r10 >= r6) goto L_0x044a
        L_0x0446:
            u.d[] r6 = r8.f5657X0
            r6[r4] = r5
        L_0x044a:
            int r4 = r4 + 1
            r37 = r9
            goto L_0x040c
        L_0x044f:
            r9 = r37
            int r2 = r2 + 1
            goto L_0x0409
        L_0x0454:
            r9 = r37
            r2 = 0
            r4 = 0
        L_0x0458:
            if (r2 >= r3) goto L_0x046e
            u.d[] r5 = r8.f5658Y0
            r5 = r5[r2]
            if (r5 == 0) goto L_0x046b
            if (r2 <= 0) goto L_0x0465
            int r6 = r8.f5649P0
            int r4 = r4 + r6
        L_0x0465:
            int r5 = r8.U(r5, r11)
            int r5 = r5 + r4
            r4 = r5
        L_0x046b:
            int r2 = r2 + 1
            goto L_0x0458
        L_0x046e:
            r2 = 0
            r5 = 0
        L_0x0470:
            if (r2 >= r1) goto L_0x0486
            u.d[] r6 = r8.f5657X0
            r6 = r6[r2]
            if (r6 == 0) goto L_0x0483
            if (r2 <= 0) goto L_0x047d
            int r10 = r8.f5650Q0
            int r5 = r5 + r10
        L_0x047d:
            int r6 = r8.T(r6, r11)
            int r6 = r6 + r5
            r5 = r6
        L_0x0483:
            int r2 = r2 + 1
            goto L_0x0470
        L_0x0486:
            r2 = 0
            r31[r2] = r4
            r2 = 1
            r31[r2] = r5
            if (r0 != 0) goto L_0x0497
            if (r4 <= r11) goto L_0x0495
            if (r3 <= r2) goto L_0x0495
            int r3 = r3 + -1
            goto L_0x049d
        L_0x0495:
            r7 = r2
            goto L_0x049d
        L_0x0497:
            if (r5 <= r11) goto L_0x0495
            if (r1 <= r2) goto L_0x0495
            int r1 = r1 + -1
        L_0x049d:
            r37 = r9
            goto L_0x03cf
        L_0x04a1:
            r2 = 1
            int[] r0 = r8.f5659Z0
            r4 = 0
            r0[r4] = r3
            r0[r2] = r1
            goto L_0x010f
        L_0x04ab:
            r31 = r2
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r9 = r13
            r13 = r14
            r11 = r20
            r18 = r21
            r20 = r1
            int r10 = r8.f5655V0
            if (r15 != 0) goto L_0x04c3
            goto L_0x010f
        L_0x04c3:
            r13.clear()
            u.f r14 = new u.f
            u.c r3 = r8.f5541I
            u.c r4 = r8.f5542J
            u.c r5 = r8.f5543K
            u.c r6 = r8.f5544L
            r0 = r14
            r1 = r39
            r2 = r10
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r13.add(r14)
            if (r10 != 0) goto L_0x0557
            r0 = 0
            r1 = 0
            r7 = 0
        L_0x04e0:
            if (r7 >= r15) goto L_0x0551
            r6 = r9[r7]
            int r16 = r8.U(r6, r11)
            int[] r2 = r6.f5587p0
            r3 = 0
            r2 = r2[r3]
            r3 = 3
            if (r2 != r3) goto L_0x04f2
            int r0 = r0 + 1
        L_0x04f2:
            r21 = r0
            if (r1 == r11) goto L_0x04fd
            int r0 = r8.f5649P0
            int r0 = r0 + r1
            int r0 = r0 + r16
            if (r0 <= r11) goto L_0x0503
        L_0x04fd:
            u.d r0 = r14.f5620b
            if (r0 == 0) goto L_0x0503
            r0 = 1
            goto L_0x0504
        L_0x0503:
            r0 = 0
        L_0x0504:
            if (r0 != 0) goto L_0x0511
            if (r7 <= 0) goto L_0x0511
            int r2 = r8.f5654U0
            if (r2 <= 0) goto L_0x0511
            int r2 = r7 % r2
            if (r2 != 0) goto L_0x0511
            goto L_0x0513
        L_0x0511:
            if (r0 == 0) goto L_0x0537
        L_0x0513:
            u.f r14 = new u.f
            u.c r3 = r8.f5541I
            u.c r4 = r8.f5542J
            u.c r5 = r8.f5543K
            u.c r2 = r8.f5544L
            r0 = r14
            r1 = r39
            r22 = r2
            r2 = r10
            r23 = r12
            r12 = r6
            r6 = r22
            r36 = r10
            r10 = r7
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r14.n = r10
            r13.add(r14)
        L_0x0534:
            r1 = r16
            goto L_0x0545
        L_0x0537:
            r36 = r10
            r23 = r12
            r12 = r6
            r10 = r7
            if (r10 <= 0) goto L_0x0534
            int r0 = r8.f5649P0
            int r0 = r0 + r16
            int r0 = r0 + r1
            r1 = r0
        L_0x0545:
            r14.a(r12)
            int r7 = r10 + 1
            r0 = r21
            r12 = r23
            r10 = r36
            goto L_0x04e0
        L_0x0551:
            r36 = r10
            r23 = r12
            goto L_0x05c0
        L_0x0557:
            r36 = r10
            r23 = r12
            r0 = 0
            r1 = 0
            r10 = 0
        L_0x055e:
            if (r10 >= r15) goto L_0x05c0
            r12 = r9[r10]
            int r16 = r8.T(r12, r11)
            int[] r2 = r12.f5587p0
            r3 = 1
            r2 = r2[r3]
            r7 = 3
            if (r2 != r7) goto L_0x0570
            int r0 = r0 + 1
        L_0x0570:
            r17 = r0
            if (r1 == r11) goto L_0x057b
            int r0 = r8.f5650Q0
            int r0 = r0 + r1
            int r0 = r0 + r16
            if (r0 <= r11) goto L_0x0581
        L_0x057b:
            u.d r0 = r14.f5620b
            if (r0 == 0) goto L_0x0581
            r0 = 1
            goto L_0x0582
        L_0x0581:
            r0 = 0
        L_0x0582:
            if (r0 != 0) goto L_0x058f
            if (r10 <= 0) goto L_0x058f
            int r2 = r8.f5654U0
            if (r2 <= 0) goto L_0x058f
            int r2 = r10 % r2
            if (r2 != 0) goto L_0x058f
            goto L_0x0591
        L_0x058f:
            if (r0 == 0) goto L_0x05ae
        L_0x0591:
            u.f r14 = new u.f
            u.c r3 = r8.f5541I
            u.c r4 = r8.f5542J
            u.c r5 = r8.f5543K
            u.c r6 = r8.f5544L
            r0 = r14
            r1 = r39
            r2 = r36
            r21 = r7
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r14.n = r10
            r13.add(r14)
        L_0x05ab:
            r1 = r16
            goto L_0x05b8
        L_0x05ae:
            r21 = r7
            if (r10 <= 0) goto L_0x05ab
            int r0 = r8.f5650Q0
            int r0 = r0 + r16
            int r0 = r0 + r1
            r1 = r0
        L_0x05b8:
            r14.a(r12)
            int r10 = r10 + 1
            r0 = r17
            goto L_0x055e
        L_0x05c0:
            int r1 = r13.size()
            int r2 = r8.f5666w0
            int r3 = r8.f5662s0
            int r4 = r8.f5667x0
            int r5 = r8.f5663t0
            r6 = 0
            r7 = r23[r6]
            r6 = 2
            if (r7 == r6) goto L_0x05da
            r7 = 1
            r9 = r23[r7]
            if (r9 != r6) goto L_0x05d8
            goto L_0x05da
        L_0x05d8:
            r7 = 0
            goto L_0x05db
        L_0x05da:
            r7 = 1
        L_0x05db:
            if (r0 <= 0) goto L_0x05fc
            if (r7 == 0) goto L_0x05fc
            r0 = 0
        L_0x05e0:
            if (r0 >= r1) goto L_0x05fc
            java.lang.Object r6 = r13.get(r0)
            u.f r6 = (u.f) r6
            if (r36 != 0) goto L_0x05f4
            int r7 = r6.d()
        L_0x05ee:
            int r7 = r11 - r7
            r6.e(r7)
            goto L_0x05f9
        L_0x05f4:
            int r7 = r6.c()
            goto L_0x05ee
        L_0x05f9:
            int r0 = r0 + 1
            goto L_0x05e0
        L_0x05fc:
            r6 = r3
            r0 = r20
            r14 = r28
            r12 = r29
            r7 = 0
            r9 = 0
            r10 = 0
            r3 = r2
            r2 = r18
        L_0x0609:
            if (r7 >= r1) goto L_0x06c0
            java.lang.Object r15 = r13.get(r7)
            u.f r15 = (u.f) r15
            if (r36 != 0) goto L_0x0666
            int r5 = r1 + -1
            if (r7 >= r5) goto L_0x0628
            int r5 = r7 + 1
            java.lang.Object r5 = r13.get(r5)
            u.f r5 = (u.f) r5
            u.d r5 = r5.f5620b
            u.c r5 = r5.f5542J
            r12 = r5
            r38 = r13
            r5 = 0
            goto L_0x062e
        L_0x0628:
            int r5 = r8.f5663t0
            r38 = r13
            r12 = r29
        L_0x062e:
            u.d r13 = r15.f5620b
            u.c r13 = r13.f5544L
            r17 = r15
            r18 = r36
            r19 = r0
            r20 = r2
            r21 = r14
            r22 = r12
            r23 = r3
            r24 = r6
            r25 = r4
            r26 = r5
            r27 = r11
            r17.f(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            int r2 = r15.d()
            int r2 = java.lang.Math.max(r9, r2)
            int r6 = r15.c()
            int r6 = r6 + r10
            if (r7 <= 0) goto L_0x065d
            int r9 = r8.f5650Q0
            int r6 = r6 + r9
        L_0x065d:
            r16 = r1
            r9 = r2
            r10 = r6
            r2 = r13
            r13 = r38
            r6 = 0
            goto L_0x06ba
        L_0x0666:
            r38 = r13
            int r4 = r1 + -1
            if (r7 >= r4) goto L_0x067f
            int r4 = r7 + 1
            r13 = r38
            java.lang.Object r4 = r13.get(r4)
            u.f r4 = (u.f) r4
            u.d r4 = r4.f5620b
            u.c r4 = r4.f5541I
            r16 = r1
            r14 = r4
            r4 = 0
            goto L_0x0687
        L_0x067f:
            r13 = r38
            int r4 = r8.f5667x0
            r16 = r1
            r14 = r28
        L_0x0687:
            u.d r1 = r15.f5620b
            u.c r1 = r1.f5543K
            r17 = r15
            r18 = r36
            r19 = r0
            r20 = r2
            r21 = r14
            r22 = r12
            r23 = r3
            r24 = r6
            r25 = r4
            r26 = r5
            r27 = r11
            r17.f(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            int r0 = r15.d()
            int r0 = r0 + r9
            int r3 = r15.c()
            int r3 = java.lang.Math.max(r10, r3)
            if (r7 <= 0) goto L_0x06b6
            int r9 = r8.f5649P0
            int r0 = r0 + r9
        L_0x06b6:
            r9 = r0
            r0 = r1
            r10 = r3
            r3 = 0
        L_0x06ba:
            int r7 = r7 + 1
            r1 = r16
            goto L_0x0609
        L_0x06c0:
            r0 = 0
            r31[r0] = r9
            r0 = 1
            r31[r0] = r10
            goto L_0x010f
        L_0x06c8:
            r31 = r2
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r9 = r13
            r13 = r14
            r11 = r20
            int r2 = r8.f5655V0
            if (r15 != 0) goto L_0x06dc
            goto L_0x010f
        L_0x06dc:
            int r0 = r13.size()
            if (r0 != 0) goto L_0x06f7
            u.f r10 = new u.f
            u.c r3 = r8.f5541I
            u.c r4 = r8.f5542J
            u.c r5 = r8.f5543K
            u.c r6 = r8.f5544L
            r0 = r10
            r1 = r39
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r13.add(r10)
            goto L_0x0737
        L_0x06f7:
            r0 = 0
            java.lang.Object r1 = r13.get(r0)
            r10 = r1
            u.f r10 = (u.f) r10
            r10.f5621c = r0
            r1 = 0
            r10.f5620b = r1
            r10.f5629l = r0
            r10.f5630m = r0
            r10.n = r0
            r10.f5631o = r0
            r10.f5632p = r0
            int r0 = r8.f5666w0
            int r1 = r8.f5662s0
            int r3 = r8.f5667x0
            int r4 = r8.f5663t0
            u.c r5 = r8.f5543K
            u.c r6 = r8.f5544L
            u.c r7 = r8.f5541I
            u.c r12 = r8.f5542J
            r17 = r10
            r18 = r2
            r19 = r7
            r20 = r12
            r21 = r5
            r22 = r6
            r23 = r0
            r24 = r1
            r25 = r3
            r26 = r4
            r27 = r11
            r17.f(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
        L_0x0737:
            r0 = 0
        L_0x0738:
            if (r0 >= r15) goto L_0x0742
            r1 = r9[r0]
            r10.a(r1)
            int r0 = r0 + 1
            goto L_0x0738
        L_0x0742:
            int r0 = r10.d()
            r1 = 0
            r31[r1] = r0
            int r0 = r10.c()
            r2 = 1
            r31[r2] = r0
        L_0x0750:
            r0 = r31[r1]
            int r0 = r0 + r35
            int r0 = r0 + r34
            r3 = r31[r2]
            int r3 = r3 + r33
            int r3 = r3 + r32
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = r40
            if (r6 != r5) goto L_0x076a
            r0 = r41
        L_0x0766:
            r6 = r2
            r2 = r42
            goto L_0x0778
        L_0x076a:
            if (r6 != r4) goto L_0x0773
            r7 = r41
            int r0 = java.lang.Math.min(r0, r7)
            goto L_0x0766
        L_0x0773:
            if (r6 != 0) goto L_0x0776
            goto L_0x0766
        L_0x0776:
            r0 = r1
            goto L_0x0766
        L_0x0778:
            if (r2 != r5) goto L_0x077d
            r2 = r43
            goto L_0x078b
        L_0x077d:
            if (r2 != r4) goto L_0x0786
            r4 = r43
            int r2 = java.lang.Math.min(r3, r4)
            goto L_0x078b
        L_0x0786:
            if (r2 != 0) goto L_0x078a
            r2 = r3
            goto L_0x078b
        L_0x078a:
            r2 = r1
        L_0x078b:
            r8.f5669z0 = r0
            r8.f5635A0 = r2
            r8.O(r0)
            r8.L(r2)
            int r0 = r8.f5677r0
            if (r0 <= 0) goto L_0x079b
            r15 = r6
            goto L_0x079c
        L_0x079b:
            r15 = r1
        L_0x079c:
            r8.f5668y0 = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.g.V(int, int, int, int):void");
    }

    public final void W(int i2, int i3, int i4, int i5, d dVar) {
        f fVar;
        d dVar2;
        while (true) {
            fVar = this.f5637C0;
            if (fVar != null || (dVar2 = this.f5551T) == null) {
                C0446b bVar = this.f5636B0;
                bVar.f5780a = i2;
                bVar.f5781b = i4;
                bVar.f5782c = i3;
                bVar.f5783d = i5;
                fVar.b(dVar, bVar);
                dVar.O(bVar.f5784e);
                dVar.L(bVar.f5785f);
                dVar.f5538E = bVar.f5786h;
                dVar.I(bVar.g);
            } else {
                this.f5637C0 = ((e) dVar2).f5613u0;
            }
        }
        C0446b bVar2 = this.f5636B0;
        bVar2.f5780a = i2;
        bVar2.f5781b = i4;
        bVar2.f5782c = i3;
        bVar2.f5783d = i5;
        fVar.b(dVar, bVar2);
        dVar.O(bVar2.f5784e);
        dVar.L(bVar2.f5785f);
        dVar.f5538E = bVar2.f5786h;
        dVar.I(bVar2.g);
    }

    public final void b(c cVar, boolean z2) {
        boolean z3;
        boolean z4;
        d dVar;
        float f2;
        int i2;
        boolean z5;
        super.b(cVar, z2);
        d dVar2 = this.f5551T;
        if (dVar2 == null || !((e) dVar2).f5614v0) {
            z3 = false;
        } else {
            z3 = true;
        }
        int i3 = this.f5653T0;
        ArrayList arrayList = this.f5656W0;
        if (i3 != 0) {
            if (i3 == 1) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    f fVar = (f) arrayList.get(i4);
                    if (i4 == size - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    fVar.b(i4, z3, z4);
                }
            } else if (i3 != 2) {
                if (i3 == 3) {
                    int size2 = arrayList.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        f fVar2 = (f) arrayList.get(i5);
                        if (i5 == size2 - 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        fVar2.b(i5, z3, z5);
                    }
                }
            } else if (!(this.f5659Z0 == null || this.f5658Y0 == null || this.f5657X0 == null)) {
                for (int i6 = 0; i6 < this.f5661b1; i6++) {
                    this.f5660a1[i6].D();
                }
                int[] iArr = this.f5659Z0;
                int i7 = iArr[0];
                int i8 = iArr[1];
                float f3 = this.f5644J0;
                d dVar3 = null;
                int i9 = 0;
                while (i9 < i7) {
                    if (z3) {
                        i2 = (i7 - i9) - 1;
                        f2 = 1.0f - this.f5644J0;
                    } else {
                        f2 = f3;
                        i2 = i9;
                    }
                    d dVar4 = this.f5658Y0[i2];
                    if (!(dVar4 == null || dVar4.f5570g0 == 8)) {
                        C0417c cVar2 = dVar4.f5541I;
                        if (i9 == 0) {
                            dVar4.f(cVar2, this.f5541I, this.f5666w0);
                            dVar4.f5574i0 = this.f5638D0;
                            dVar4.f5565d0 = f2;
                        }
                        if (i9 == i7 - 1) {
                            dVar4.f(dVar4.f5543K, this.f5543K, this.f5667x0);
                        }
                        if (i9 > 0 && dVar3 != null) {
                            int i10 = this.f5649P0;
                            C0417c cVar3 = dVar3.f5543K;
                            dVar4.f(cVar2, cVar3, i10);
                            dVar3.f(cVar3, cVar2, 0);
                        }
                        dVar3 = dVar4;
                    }
                    i9++;
                    f3 = f2;
                }
                for (int i11 = 0; i11 < i8; i11++) {
                    d dVar5 = this.f5657X0[i11];
                    if (!(dVar5 == null || dVar5.f5570g0 == 8)) {
                        C0417c cVar4 = dVar5.f5542J;
                        if (i11 == 0) {
                            dVar5.f(cVar4, this.f5542J, this.f5662s0);
                            dVar5.f5576j0 = this.f5639E0;
                            dVar5.f5567e0 = this.f5645K0;
                        }
                        if (i11 == i8 - 1) {
                            dVar5.f(dVar5.f5544L, this.f5544L, this.f5663t0);
                        }
                        if (i11 > 0 && dVar3 != null) {
                            int i12 = this.f5650Q0;
                            C0417c cVar5 = dVar3.f5544L;
                            dVar5.f(cVar4, cVar5, i12);
                            dVar3.f(cVar5, cVar4, 0);
                        }
                        dVar3 = dVar5;
                    }
                }
                for (int i13 = 0; i13 < i7; i13++) {
                    for (int i14 = 0; i14 < i8; i14++) {
                        int i15 = (i14 * i7) + i13;
                        if (this.f5655V0 == 1) {
                            i15 = (i13 * i8) + i14;
                        }
                        d[] dVarArr = this.f5660a1;
                        if (!(i15 >= dVarArr.length || (dVar = dVarArr[i15]) == null || dVar.f5570g0 == 8)) {
                            d dVar6 = this.f5658Y0[i13];
                            d dVar7 = this.f5657X0[i14];
                            if (dVar != dVar6) {
                                dVar.f(dVar.f5541I, dVar6.f5541I, 0);
                                dVar.f(dVar.f5543K, dVar6.f5543K, 0);
                            }
                            if (dVar != dVar7) {
                                dVar.f(dVar.f5542J, dVar7.f5542J, 0);
                                dVar.f(dVar.f5544L, dVar7.f5544L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((f) arrayList.get(0)).b(0, z3, true);
        }
        this.f5668y0 = false;
    }
}
