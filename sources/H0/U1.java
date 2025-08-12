package H0;

import C0.m;
import C0.s;
import I0.l;
import android.content.Context;
import java.util.Objects;

public final class U1 {

    /* renamed from: a  reason: collision with root package name */
    public final double f624a;

    /* renamed from: b  reason: collision with root package name */
    public final double f625b;

    /* renamed from: c  reason: collision with root package name */
    public final C0003b f626c;

    /* renamed from: d  reason: collision with root package name */
    public final R1 f627d = new R1(0);

    /* renamed from: e  reason: collision with root package name */
    public final m f628e;

    /* renamed from: f  reason: collision with root package name */
    public final S1 f629f;
    public final T1 g;

    /* renamed from: h  reason: collision with root package name */
    public final Context f630h;

    /* JADX WARNING: type inference failed for: r13v0, types: [H0.S1, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v0, types: [java.lang.Object, H0.T1] */
    public U1(Context context, l lVar, double d2, double d3, double d4, double d5, double[] dArr, double[] dArr2, double[] dArr3) {
        Context context2 = context;
        l lVar2 = lVar;
        double[] dArr4 = dArr;
        double[] dArr5 = dArr2;
        double[] dArr6 = dArr3;
        ? obj = new Object();
        this.f629f = obj;
        this.f626c = new C0003b(context2);
        ? obj2 = new Object();
        this.g = obj2;
        m mVar = new m(context2);
        this.f628e = mVar;
        this.f630h = context2;
        double[] dArr7 = new double[dArr4.length];
        obj.f586a = dArr7;
        System.arraycopy(dArr4, 0, dArr7, 0, dArr4.length);
        double[] dArr8 = new double[dArr5.length];
        obj.f587b = dArr8;
        System.arraycopy(dArr5, 0, dArr8, 0, dArr5.length);
        obj.f589d = m.i0(dArr);
        double[] dArr9 = new double[dArr6.length];
        obj.f588c = dArr9;
        System.arraycopy(dArr6, 0, dArr9, 0, dArr6.length);
        obj.f590e = mVar.Q("PARASHARA_SHADBALA");
        obj.f591f = lVar2;
        mVar.q0(lVar2);
        H h2 = new H(context, lVar, d2, d3, d4, d5);
        obj2.f599d = h2.R();
        obj2.f600e = h2.S();
        obj2.f601f = h2.K();
        this.f625b = h2.g();
        C0010d0 d0Var = (C0010d0) h2.f439c;
        obj2.g = ((d0Var.f819b - ((d0Var.f821d * -1.0d) * 15.0d)) * 4.0d) / 60.0d;
        obj2.f603i = h2.n();
        obj2.f602h = h2.g();
        double d6 = (new l(lVar2.f1312c, lVar2.f1313d, lVar2.f1314e, 0.0d).f1310a - 2415020.5d) + 34463.0d;
        this.f624a = d6;
        if (obj2.f599d > obj.f591f.f1315f) {
            this.f624a = d6 - 1.0d;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:195:0x0373, code lost:
        if (r11[r1] > r11[r21]) goto L_0x0362;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0111, code lost:
        if (j() == false) goto L_0x0113;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0116, code lost:
        if (r1 != 4) goto L_0x0105;
     */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x01c9  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01d9  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0205  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x022d  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x02ad  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0305 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x031f  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x038e A[LOOP:2: B:200:0x038c->B:201:0x038e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x03a7  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x03cf A[LOOP:4: B:210:0x03cd->B:211:0x03cf, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0193  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double a(int r42) {
        /*
            r41 = this;
            r0 = r41
            r1 = r42
            r5 = 2
            double r6 = r0.f624a
            r8 = 7
            r9 = 1
            r10 = 0
            H0.T1 r12 = r0.g
            double[] r13 = r12.f596a
            r14 = 0
            if (r13 == 0) goto L_0x0019
            r16 = r13[r1]
            int r18 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r18 == 0) goto L_0x0019
            return r16
        L_0x0019:
            if (r13 != 0) goto L_0x001f
            double[] r13 = new double[r8]
            r12.f596a = r13
        L_0x001f:
            double[] r13 = r41.b(r42)
            int r11 = r13.length
            r2 = r10
            r19 = r14
        L_0x0027:
            if (r2 >= r11) goto L_0x002f
            r21 = r13[r2]
            double r19 = r19 + r21
            int r2 = r2 + r9
            goto L_0x0027
        L_0x002f:
            double[][] r2 = r12.f598c
            C0.m r3 = r0.f628e
            H0.S1 r11 = r0.f629f
            H0.b r13 = r0.f626c
            r22 = 4633641066610819072(0x404e000000000000, double:60.0)
            if (r2 == 0) goto L_0x0050
            r24 = r2[r1]
            r25 = r24[r10]
            int r25 = (r25 > r14 ? 1 : (r25 == r14 ? 0 : -1))
            if (r25 == 0) goto L_0x0050
            double[] r4 = r12.f596a
            r26 = r4[r1]
            int r4 = (r26 > r14 ? 1 : (r26 == r14 ? 0 : -1))
            if (r4 == 0) goto L_0x0050
            r8 = r11
        L_0x004c:
            r2 = r24
            goto L_0x0388
        L_0x0050:
            if (r2 != 0) goto L_0x0064
            int[] r2 = new int[r5]
            r4 = 9
            r2[r9] = r4
            r2[r10] = r8
            java.lang.Class r4 = java.lang.Double.TYPE
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r4, r2)
            double[][] r2 = (double[][]) r2
            r12.f598c = r2
        L_0x0064:
            double[][] r2 = r12.f598c
            r2 = r2[r1]
            H0.R1 r4 = r0.f627d
            java.util.Objects.requireNonNull(r4)
            java.util.Objects.requireNonNull(r13)
            r26 = 4627448617123184640(0x4038000000000000, double:24.0)
            r28 = 4611686018427387904(0x4000000000000000, double:2.0)
            r4 = 4
            r14 = 3
            r30 = r6
            if (r1 != r14) goto L_0x007d
            r5 = r22
            goto L_0x00b7
        L_0x007d:
            double r5 = r12.f600e
            double r14 = r12.f599d
            double r32 = r5 - r14
            double r32 = r32 / r28
            double r32 = r32 + r14
            double r14 = r12.f601f
            double r14 = r14 + r26
            double r14 = r14 - r5
            double r14 = r14 / r28
            double r14 = r14 + r5
            I0.l r5 = r11.f591f
            double r5 = r5.f1315f
            int r34 = (r5 > r32 ? 1 : (r5 == r32 ? 0 : -1))
            if (r34 < 0) goto L_0x00a3
            int r34 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r34 >= 0) goto L_0x00a3
            double r5 = r14 - r5
            double r5 = r5 * r22
            double r14 = r14 - r32
        L_0x00a1:
            double r5 = r5 / r14
            goto L_0x00ad
        L_0x00a3:
            double r5 = r5 + r26
            double r5 = r5 - r14
            double r5 = r5 * r22
            double r14 = r14 - r32
            double r14 = r26 - r14
            goto L_0x00a1
        L_0x00ad:
            if (r1 == 0) goto L_0x00b7
            if (r1 == r4) goto L_0x00b7
            r14 = 5
            if (r1 != r14) goto L_0x00b5
            goto L_0x00b7
        L_0x00b5:
            double r5 = r22 - r5
        L_0x00b7:
            r2[r10] = r5
            double[][] r2 = r12.f598c
            r2 = r2[r1]
            double[] r5 = r11.f586a
            r14 = r5[r9]
            r32 = r5[r10]
            double r14 = r14 - r32
            r3.getClass()
            r5 = 360(0x168, float:5.04E-43)
            double r14 = C0.m.I0(r14, r5)
            r5 = 4640537203540230144(0x4066800000000000, double:180.0)
            int r32 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            r33 = 4645040803167600640(0x4076800000000000, double:360.0)
            if (r32 <= 0) goto L_0x00de
            double r14 = r33 - r14
        L_0x00de:
            r35 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r14 = r14 / r35
            boolean r7 = r11.f590e
            if (r7 == 0) goto L_0x0108
            r7 = 3
            if (r1 != r7) goto L_0x00ef
            boolean r32 = r41.j()
            if (r32 != 0) goto L_0x0118
        L_0x00ef:
            r7 = 5
            if (r1 == r7) goto L_0x0118
            if (r1 != r4) goto L_0x00f5
            goto L_0x0118
        L_0x00f5:
            if (r1 != r9) goto L_0x0100
            boolean r7 = r41.k()
            if (r7 == 0) goto L_0x0100
        L_0x00fd:
            double r14 = r14 * r28
            goto L_0x0118
        L_0x0100:
            if (r1 != r9) goto L_0x0105
            double r14 = r22 - r14
            goto L_0x00fd
        L_0x0105:
            double r14 = r22 - r14
            goto L_0x0118
        L_0x0108:
            if (r1 == r9) goto L_0x0118
            r7 = 3
            if (r1 != r7) goto L_0x0113
            boolean r32 = r41.j()
            if (r32 != 0) goto L_0x0118
        L_0x0113:
            r7 = 5
            if (r1 == r7) goto L_0x0118
            if (r1 != r4) goto L_0x0105
        L_0x0118:
            r2[r9] = r14
            double[][] r2 = r12.f598c
            r2 = r2[r1]
            if (r1 != r4) goto L_0x0126
            r39 = r11
        L_0x0122:
            r5 = 60
            r6 = 2
            goto L_0x0177
        L_0x0126:
            I0.l r7 = r11.f591f
            double r5 = r7.f1315f
            r39 = r11
            double r10 = r12.f600e
            int r40 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r40 >= 0) goto L_0x0153
            double r14 = r12.f599d
            int r7 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r7 >= 0) goto L_0x0139
            goto L_0x0153
        L_0x0139:
            double r10 = r10 - r14
            double r10 = r10 / r35
            double r5 = r5 - r14
            double r5 = r5 / r10
            int r5 = (int) r5
            if (r5 != 0) goto L_0x0145
            r6 = 3
            if (r1 != r6) goto L_0x0145
        L_0x0144:
            goto L_0x0122
        L_0x0145:
            if (r5 != r9) goto L_0x014a
            if (r1 != 0) goto L_0x014a
            goto L_0x0144
        L_0x014a:
            r6 = 2
            if (r5 != r6) goto L_0x0176
            r5 = 6
            if (r1 != r5) goto L_0x0151
            goto L_0x0144
        L_0x0151:
            r6 = 2
            goto L_0x0176
        L_0x0153:
            double r7 = r12.f601f
            double r7 = r7 + r26
            double r7 = r7 - r10
            double r7 = r7 / r35
            if (r40 < 0) goto L_0x015e
        L_0x015c:
            double r5 = r5 - r10
            goto L_0x0161
        L_0x015e:
            double r5 = r5 + r26
            goto L_0x015c
        L_0x0161:
            double r5 = r5 / r7
            int r5 = (int) r5
            if (r5 != 0) goto L_0x0168
            if (r1 != r9) goto L_0x0168
            goto L_0x0144
        L_0x0168:
            if (r5 != r9) goto L_0x016e
            r6 = 5
            if (r1 != r6) goto L_0x016e
            goto L_0x0144
        L_0x016e:
            r6 = 2
            if (r5 != r6) goto L_0x0176
            if (r1 != r6) goto L_0x0176
            r5 = 60
            goto L_0x0177
        L_0x0176:
            r5 = 0
        L_0x0177:
            double r7 = (double) r5
            r2[r6] = r7
            double r6 = r30 / r33
            r5 = 7
            double r6 = C0.m.I0(r6, r5)
            int r6 = (int) r6
            r7 = 3
            int r6 = r6 * r7
            int r6 = r6 + r9
            int r6 = C0.m.J0(r6, r5)
            int r6 = r6 - r9
            int r6 = C0.m.J0(r6, r5)
            if (r6 != r1) goto L_0x0193
            r5 = 15
            goto L_0x0194
        L_0x0193:
            r5 = 0
        L_0x0194:
            double r5 = (double) r5
            r2[r7] = r5
            double[][] r2 = r12.f598c
            r2 = r2[r1]
            r5 = 4629137466983448576(0x403e000000000000, double:30.0)
            double r10 = r30 / r5
            r8 = 7
            double r10 = C0.m.I0(r10, r8)
            int r10 = (int) r10
            r11 = 2
            int r10 = r10 * r11
            int r10 = C0.m.J0(r10, r8)
            if (r10 != r1) goto L_0x01b0
            r10 = 30
            goto L_0x01b1
        L_0x01b0:
            r10 = 0
        L_0x01b1:
            double r10 = (double) r10
            r2[r4] = r10
            double[][] r2 = r12.f598c
            r2 = r2[r1]
            r10 = r30
            int r10 = (int) r10
            int r10 = C0.m.J0(r10, r8)
            int r10 = r10 - r9
            int r10 = C0.m.J0(r10, r8)
            if (r10 != r1) goto L_0x01c9
            r8 = 45
            goto L_0x01ca
        L_0x01c9:
            r8 = 0
        L_0x01ca:
            double r10 = (double) r8
            r8 = 5
            r2[r8] = r10
            double[][] r2 = r12.f598c
            r2 = r2[r1]
            int r8 = r12.f603i
            if (r8 != r1) goto L_0x01d9
            r11 = 60
            goto L_0x01da
        L_0x01d9:
            r11 = 0
        L_0x01da:
            double r10 = (double) r11
            r8 = 6
            r2[r8] = r10
            r8 = r39
            double[] r10 = r8.f586a
            r30 = r10[r1]
            double r10 = r12.f602h
            double r10 = r30 + r10
            r7 = 360(0x168, float:5.04E-43)
            double r10 = C0.m.I0(r10, r7)
            r30 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r7 = (r10 > r30 ? 1 : (r10 == r30 ? 0 : -1))
            r35 = 4640537203540230144(0x4066800000000000, double:180.0)
            if (r7 < 0) goto L_0x0205
            int r7 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            if (r7 >= 0) goto L_0x0205
            double r10 = r35 - r10
        L_0x0202:
            r16 = r9
            goto L_0x0222
        L_0x0205:
            int r7 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            r37 = 4643457506423603200(0x4070e00000000000, double:270.0)
            if (r7 < 0) goto L_0x0217
            int r7 = (r10 > r37 ? 1 : (r10 == r37 ? 0 : -1))
            if (r7 >= 0) goto L_0x0217
            double r10 = r10 - r35
        L_0x0214:
            r16 = 0
            goto L_0x0222
        L_0x0217:
            int r7 = (r10 > r37 ? 1 : (r10 == r37 ? 0 : -1))
            if (r7 < 0) goto L_0x0202
            int r7 = (r10 > r33 ? 1 : (r10 == r33 ? 0 : -1))
            if (r7 >= 0) goto L_0x0202
            double r10 = r33 - r10
            goto L_0x0214
        L_0x0222:
            r33 = 4624633867356078080(0x402e000000000000, double:15.0)
            int r7 = (r10 > r33 ? 1 : (r10 == r33 ? 0 : -1))
            r35 = 4645075987539689472(0x4076a00000000000, double:362.0)
            if (r7 >= 0) goto L_0x0237
            double r10 = r10 * r35
            double r10 = r10 / r33
        L_0x0231:
            double r10 = r10 / r22
        L_0x0233:
            r17 = 0
            goto L_0x02a8
        L_0x0237:
            int r7 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r7 > 0) goto L_0x0249
            double r10 = r10 - r33
            r17 = 4644706551632756736(0x4075500000000000, double:341.0)
            double r10 = r10 * r17
            double r10 = r10 / r33
            double r10 = r10 + r35
            goto L_0x0231
        L_0x0249:
            r35 = 4631530004285489152(0x4046800000000000, double:45.0)
            int r7 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            if (r7 > 0) goto L_0x0264
            double r10 = r10 - r5
            r17 = 4643967679818891264(0x4072b00000000000, double:299.0)
            double r10 = r10 * r17
            double r10 = r10 / r33
            r17 = 4649394869213593600(0x4085f80000000000, double:703.0)
        L_0x0261:
            double r10 = r10 + r17
            goto L_0x0231
        L_0x0264:
            int r7 = (r10 > r22 ? 1 : (r10 == r22 ? 0 : -1))
            if (r7 > 0) goto L_0x0279
            double r10 = r10 - r35
            r17 = 4642507528377204736(0x406d800000000000, double:236.0)
            double r10 = r10 * r17
            double r10 = r10 / r33
            r17 = 4652024901027233792(0x408f500000000000, double:1002.0)
            goto L_0x0261
        L_0x0279:
            r35 = 4634978072750194688(0x4052c00000000000, double:75.0)
            int r7 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            if (r7 > 0) goto L_0x0293
            double r10 = r10 - r22
            r17 = 4639481672377565184(0x4062c00000000000, double:150.0)
            double r10 = r10 * r17
            double r10 = r10 / r33
            r17 = 4653159597027098624(0x4093580000000000, double:1238.0)
            goto L_0x0261
        L_0x0293:
            int r7 = (r10 > r30 ? 1 : (r10 == r30 ? 0 : -1))
            if (r7 > 0) goto L_0x02a5
            double r10 = r10 - r35
            r17 = 4632515166703976448(0x404a000000000000, double:52.0)
            double r10 = r10 * r17
            double r10 = r10 / r33
            r17 = 4653819304003764224(0x4095b00000000000, double:1388.0)
            goto L_0x0261
        L_0x02a5:
            r10 = 0
            goto L_0x0233
        L_0x02a8:
            int r7 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r7 != 0) goto L_0x02ad
            goto L_0x02ee
        L_0x02ad:
            int r5 = (r10 > r30 ? 1 : (r10 == r30 ? 0 : -1))
            if (r5 != 0) goto L_0x02be
            if (r16 == 0) goto L_0x02be
            r6 = 7
            int[] r5 = new int[r6]
            r5 = {60, 0, 60, 60, 60, 60, 0} // fill-array
            r5 = r5[r1]
            double r10 = (double) r5
            r5 = r10
            goto L_0x02ee
        L_0x02be:
            r6 = 7
            if (r5 != 0) goto L_0x02cc
            if (r16 != 0) goto L_0x02cc
            int[] r5 = new int[r6]
            r5 = {0, 60, 0, 60, 0, 0, 60} // fill-array
            r5 = r5[r1]
            double r5 = (double) r5
            goto L_0x02ee
        L_0x02cc:
            r5 = 4616189618054758400(0x4010000000000000, double:4.0)
            r17 = 4617315517961601024(0x4014000000000000, double:5.0)
            r7 = 3
            if (r1 != r7) goto L_0x02da
        L_0x02d3:
            double r10 = r10 + r26
            double r10 = r10 * r17
            double r5 = r10 / r5
            goto L_0x02ee
        L_0x02da:
            if (r16 == 0) goto L_0x02e8
            if (r1 == r9) goto L_0x02e1
            r7 = 6
            if (r1 != r7) goto L_0x02d3
        L_0x02e1:
            double r26 = r26 - r10
            double r26 = r26 * r17
            double r5 = r26 / r5
            goto L_0x02ee
        L_0x02e8:
            if (r1 == r9) goto L_0x02d3
            r7 = 6
            if (r1 != r7) goto L_0x02e1
            goto L_0x02d3
        L_0x02ee:
            if (r1 != 0) goto L_0x02f6
            boolean r7 = r8.f590e
            if (r7 == 0) goto L_0x02f6
            double r5 = r5 * r28
        L_0x02f6:
            r7 = 7
            r2[r7] = r5
            double[][] r2 = r12.f598c
            r2 = r2[r1]
            boolean r5 = r8.f590e
            if (r5 != 0) goto L_0x0305
        L_0x0301:
            r17 = 0
            goto L_0x037e
        L_0x0305:
            if (r1 == 0) goto L_0x0301
            if (r1 != r9) goto L_0x030a
            goto L_0x0301
        L_0x030a:
            if (r1 < r7) goto L_0x030d
            goto L_0x0301
        L_0x030d:
            r5 = 3
            r6 = 6
            r7 = 2
            r10 = 5
            int[] r4 = new int[]{r7, r5, r4, r10, r6}
            double[] r5 = new double[r10]
            r5 = {4621481347616918733, 4619116957812549222, 4640903121009953997, 4625365702295525786, 4639481672377565184} // fill-array
            r6 = 0
            r17 = 0
        L_0x031d:
            if (r6 >= r10) goto L_0x037e
            r7 = r4[r6]
            if (r1 != r7) goto L_0x0325
        L_0x0323:
            r7 = 2
            goto L_0x037c
        L_0x0325:
            double[] r11 = r8.f586a
            r26 = r11[r1]
            r28 = r11[r7]
            double r26 = r26 - r28
            double r26 = java.lang.Math.abs(r26)
            r28 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r7 = (r26 > r28 ? 1 : (r26 == r28 ? 0 : -1))
            if (r7 > 0) goto L_0x0323
            r7 = r4[r6]
            double r26 = r0.d(r7)
            double r28 = r41.d(r42)
            double r26 = r26 - r28
            double r26 = java.lang.Math.abs(r26)
            r28 = r5[r6]
            r7 = 2
            int r11 = r1 + -2
            r15 = r5[r11]
            double r28 = r28 - r15
            double r15 = java.lang.Math.abs(r28)
            double r26 = r26 / r15
            double[] r11 = r8.f586a
            r15 = r11[r1]
            r21 = r4[r6]
            r28 = r11[r21]
            int r11 = (r15 > r28 ? 1 : (r15 == r28 ? 0 : -1))
            if (r11 >= 0) goto L_0x0365
        L_0x0362:
            double r17 = r17 + r26
            goto L_0x037c
        L_0x0365:
            int r11 = (r28 > r15 ? 1 : (r28 == r15 ? 0 : -1))
            r15 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            if (r11 != 0) goto L_0x0376
            double[] r11 = r8.f587b
            r28 = r11[r1]
            r30 = r11[r21]
            int r11 = (r28 > r30 ? 1 : (r28 == r30 ? 0 : -1))
            if (r11 <= 0) goto L_0x0376
            goto L_0x0362
        L_0x0376:
            double r26 = r26 * r15
            double r26 = r26 + r17
            r17 = r26
        L_0x037c:
            int r6 = r6 + r9
            goto L_0x031d
        L_0x037e:
            r4 = 8
            r2[r4] = r17
            double[][] r2 = r12.f598c
            r24 = r2[r1]
            goto L_0x004c
        L_0x0388:
            int r4 = r2.length
            r5 = 0
            r17 = 0
        L_0x038c:
            if (r5 >= r4) goto L_0x0394
            r6 = r2[r5]
            double r17 = r17 + r6
            int r5 = r5 + r9
            goto L_0x038c
        L_0x0394:
            double r19 = r19 + r17
            double r4 = r41.g(r42)
            double r4 = r4 + r19
            double r6 = r41.f(r42)
            double r6 = r6 + r4
            r2 = 7
            double[] r4 = new double[r2]
            r5 = 0
        L_0x03a5:
            if (r5 >= r2) goto L_0x03ca
            r10 = 0
            if (r5 != r1) goto L_0x03b0
            r4[r5] = r10
            r2 = 360(0x168, float:5.04E-43)
            goto L_0x03c7
        L_0x03b0:
            double[] r2 = r8.f586a
            r15 = r2[r1]
            r17 = r2[r5]
            double r10 = r15 - r17
            r3.getClass()
            r2 = 360(0x168, float:5.04E-43)
            double r10 = C0.m.I0(r10, r2)
            double r10 = r0.h(r10, r5)
            r4[r5] = r10
        L_0x03c7:
            int r5 = r5 + r9
            r2 = 7
            goto L_0x03a5
        L_0x03ca:
            r10 = 0
            r14 = 0
        L_0x03cd:
            if (r10 >= r2) goto L_0x03d5
            r16 = r4[r10]
            double r14 = r14 + r16
            int r10 = r10 + r9
            goto L_0x03cd
        L_0x03d5:
            double r6 = r6 + r14
            double[] r2 = r13.f716I
            r3 = r2[r1]
            double r6 = r6 + r3
            double[] r2 = r12.f596a
            double r6 = r6 / r22
            r2[r1] = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.U1.a(int):double");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x008e, code lost:
        if ((((int) (r3.z(r9, 5) / 30.0d)) % 2) == 0) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0093, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ab, code lost:
        if ((((int) (r3.z(r9, 5) / 30.0d)) % 2) == 0) goto L_0x0093;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double[] b(int r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r5 = 7
            r6 = 5
            r7 = 1
            H0.T1 r8 = r0.g
            double[][] r9 = r8.f597b
            r10 = 0
            if (r9 == 0) goto L_0x0021
            r11 = r9[r1]
            r12 = r11[r10]
            r14 = 0
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L_0x0021
            double[] r12 = r8.f596a
            r16 = r12[r1]
            int r12 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r12 == 0) goto L_0x0021
            return r11
        L_0x0021:
            r11 = 2
            if (r9 != 0) goto L_0x0034
            int[] r9 = new int[r11]
            r9[r7] = r6
            r9[r10] = r5
            java.lang.Class r12 = java.lang.Double.TYPE
            java.lang.Object r9 = java.lang.reflect.Array.newInstance(r12, r9)
            double[][] r9 = (double[][]) r9
            r8.f597b = r9
        L_0x0034:
            double[][] r9 = r8.f597b
            r9 = r9[r1]
            H0.R1 r12 = r0.f627d
            java.util.Objects.requireNonNull(r12)
            H0.S1 r13 = r0.f629f
            double[] r14 = r13.f586a
            r15 = r14[r1]
            int[] r12 = r12.f574a
            r12 = r12[r1]
            double r2 = (double) r12
            double r15 = r15 - r2
            double r2 = java.lang.Math.abs(r15)
            r15 = 4640537203540230144(0x4066800000000000, double:180.0)
            int r12 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r12 <= 0) goto L_0x005d
            r15 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r2 = r15 - r2
        L_0x005d:
            r15 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r2 = r2 / r15
            r9[r10] = r2
            double[][] r2 = r8.f597b
            r2 = r2[r1]
            C0.s r3 = new C0.s
            android.content.Context r9 = r0.f630h
            r3.<init>((android.content.Context) r9)
            H0.b r9 = r0.f626c
            java.util.Objects.requireNonNull(r9)
            r15 = 4629137466983448576(0x403e000000000000, double:30.0)
            if (r1 == r6) goto L_0x0096
            if (r1 != r7) goto L_0x0079
            goto L_0x0096
        L_0x0079:
            double[] r12 = r13.f586a
            r9 = r12[r1]
            double r4 = r9 / r15
            int r4 = (int) r4
            int r4 = r4 % r11
            if (r4 != 0) goto L_0x0086
            r4 = 15
            goto L_0x0087
        L_0x0086:
            r4 = 0
        L_0x0087:
            double r9 = r3.z(r9, r6)
            double r9 = r9 / r15
            int r3 = (int) r9
            int r3 = r3 % r11
            if (r3 != 0) goto L_0x0093
        L_0x0090:
            r3 = 15
            goto L_0x0094
        L_0x0093:
            r3 = 0
        L_0x0094:
            int r4 = r4 + r3
            goto L_0x00ae
        L_0x0096:
            double[] r4 = r13.f586a
            r9 = r4[r1]
            double r4 = r9 / r15
            int r4 = (int) r4
            int r4 = r4 % r11
            if (r4 != 0) goto L_0x00a2
            r4 = 0
            goto L_0x00a4
        L_0x00a2:
            r4 = 15
        L_0x00a4:
            double r9 = r3.z(r9, r6)
            double r9 = r9 / r15
            int r3 = (int) r9
            int r3 = r3 % r11
            if (r3 != 0) goto L_0x0090
            goto L_0x0093
        L_0x00ae:
            double r3 = (double) r4
            r2[r11] = r3
            double[][] r2 = r8.f597b
            r2 = r2[r1]
            int[] r3 = r13.f589d
            r4 = r3[r1]
            r5 = 9
            r3 = r3[r5]
            int r4 = r4 - r3
            C0.m r3 = r0.f628e
            r3.getClass()
            r3 = 12
            int r3 = C0.m.J0(r4, r3)
            r4 = 30
            r9 = 3
            if (r3 == 0) goto L_0x00e8
            if (r3 == r9) goto L_0x00e8
            r10 = 6
            if (r3 == r10) goto L_0x00e8
            if (r3 != r5) goto L_0x00d6
            goto L_0x00e8
        L_0x00d6:
            if (r3 == r7) goto L_0x00e6
            r5 = 4
            if (r3 == r5) goto L_0x00e6
            r5 = 7
            if (r3 == r5) goto L_0x00e6
            r5 = 10
            if (r3 != r5) goto L_0x00e3
            goto L_0x00e6
        L_0x00e3:
            r3 = 15
            goto L_0x00ea
        L_0x00e6:
            r3 = r4
            goto L_0x00ea
        L_0x00e8:
            r3 = 60
        L_0x00ea:
            double r14 = (double) r3
            r2[r9] = r14
            double[][] r2 = r8.f597b
            r2 = r2[r1]
            double[] r3 = r13.f586a
            r14 = r3[r1]
            double r3 = C0.m.I0(r14, r4)
            r14 = 4621819117588971520(0x4024000000000000, double:10.0)
            if (r1 == 0) goto L_0x0132
            if (r1 == r11) goto L_0x0132
            r5 = 4
            if (r1 != r5) goto L_0x0103
            goto L_0x0132
        L_0x0103:
            boolean r5 = r13.f590e
            r10 = 4626322717216342016(0x4034000000000000, double:20.0)
            if (r5 == 0) goto L_0x011e
            if (r1 == r7) goto L_0x0115
            if (r1 != r6) goto L_0x010e
            goto L_0x0115
        L_0x010e:
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 < 0) goto L_0x0137
        L_0x0112:
            r9 = 15
            goto L_0x0138
        L_0x0115:
            int r5 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r5 < 0) goto L_0x0137
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L_0x0137
            goto L_0x0112
        L_0x011e:
            r5 = 6
            if (r1 == r5) goto L_0x0129
            if (r1 != r9) goto L_0x0124
            goto L_0x0129
        L_0x0124:
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 < 0) goto L_0x0137
            goto L_0x0112
        L_0x0129:
            int r5 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r5 < 0) goto L_0x0137
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L_0x0137
            goto L_0x0112
        L_0x0132:
            int r3 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r3 >= 0) goto L_0x0137
            goto L_0x0112
        L_0x0137:
            r9 = 0
        L_0x0138:
            double r3 = (double) r9
            r5 = 4
            r2[r5] = r3
            double[][] r2 = r8.f597b
            r2 = r2[r1]
            r3 = 7
            int[] r4 = new int[r3]
            r4 = {4, 1, 0, 5, 8, 6, 10} // fill-array
            int[] r5 = r13.f589d
            r5 = r5[r1]
            r4 = r4[r1]
            if (r5 != r4) goto L_0x0154
            r4 = 4631530004285489152(0x4046800000000000, double:45.0)
            goto L_0x0159
        L_0x0154:
            r4 = 0
            double r4 = r0.i(r1, r4)
        L_0x0159:
            r6 = r7
        L_0x015a:
            if (r6 >= r3) goto L_0x0163
            double r9 = r0.i(r1, r6)
            double r4 = r4 + r9
            int r6 = r6 + r7
            goto L_0x015a
        L_0x0163:
            r2[r7] = r4
            double[][] r2 = r8.f597b
            r1 = r2[r1]
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.U1.b(int):double[]");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00c7, code lost:
        if (r7 < r11.f600e) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00de, code lost:
        if (r1 > r11.f600e) goto L_0x00c9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00f7 A[LOOP:2: B:49:0x00f5->B:50:0x00f7, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double c(int r29) {
        /*
            r28 = this;
            r0 = r28
            r1 = r29
            r5 = 60
            r6 = 12
            r7 = 4
            r8 = 7
            r9 = 0
            r10 = 1
            H0.T1 r11 = r0.g
            double[] r12 = r11.f596a
            r13 = 0
            H0.b r15 = r0.f626c
            if (r12 == 0) goto L_0x0020
            int[] r2 = r15.f719c
            r2 = r2[r1]
            r16 = r12[r2]
            int r2 = (r16 > r13 ? 1 : (r16 == r13 ? 0 : -1))
            if (r2 != 0) goto L_0x0027
        L_0x0020:
            int[] r2 = r15.f719c
            r2 = r2[r1]
            r0.a(r2)
        L_0x0027:
            double[] r2 = r11.f596a
            int[] r12 = r15.f719c
            r12 = r12[r1]
            r16 = r2[r12]
            r18 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r16 = r16 * r18
            int[] r2 = new int[r6]
            r2 = {4, 4, 7, 10, 4, 7, 7, 1, 7, 4, 7, 10} // fill-array
            H0.S1 r12 = r0.f629f
            double[] r15 = r12.f588c
            r20 = r15[r1]
            r22 = 4629137466983448576(0x403e000000000000, double:30.0)
            double r3 = r20 / r22
            int r3 = (int) r3
            r2 = r2[r3]
            int r3 = r1 + 1
            int r2 = r2 - r3
            int r2 = java.lang.Math.abs(r2)
            r3 = 6
            if (r2 <= r3) goto L_0x0051
            int r2 = 12 - r2
        L_0x0051:
            int r2 = r2 * 10
            double r3 = (double) r2
            double[] r2 = new double[r8]
            r15 = r9
        L_0x0057:
            if (r15 >= r8) goto L_0x007c
            double[] r6 = r12.f588c
            r24 = r6[r1]
            double[] r6 = r12.f586a
            r26 = r6[r15]
            double r24 = r24 - r26
            int r6 = (r24 > r13 ? 1 : (r24 == r13 ? 0 : -1))
            if (r6 >= 0) goto L_0x006e
            r26 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r24 = r24 + r26
        L_0x006e:
            r13 = r24
            double r13 = r0.h(r13, r15)
            r2[r15] = r13
            int r15 = r15 + r10
            r6 = 12
            r13 = 0
            goto L_0x0057
        L_0x007c:
            r6 = r9
            r13 = 0
        L_0x007f:
            if (r6 >= r8) goto L_0x0087
            r24 = r2[r6]
            double r13 = r13 + r24
            int r6 = r6 + r10
            goto L_0x007f
        L_0x0087:
            int[] r2 = r12.f589d
            r6 = r2[r7]
            if (r1 != r6) goto L_0x0090
            r6 = r5
        L_0x008e:
            r8 = 3
            goto L_0x0092
        L_0x0090:
            r6 = r9
            goto L_0x008e
        L_0x0092:
            r15 = r2[r8]
            if (r1 != r15) goto L_0x0097
            int r6 = r6 + r5
        L_0x0097:
            r5 = r2[r9]
            if (r1 != r5) goto L_0x009d
            int r6 = r6 + -60
        L_0x009d:
            r5 = 2
            r8 = r2[r5]
            if (r1 != r8) goto L_0x00a4
            int r6 = r6 + -60
        L_0x00a4:
            r5 = 6
            r2 = r2[r5]
            if (r1 != r2) goto L_0x00ab
            int r6 = r6 + -60
        L_0x00ab:
            double r5 = (double) r6
            r2 = 12
            boolean[] r2 = new boolean[r2]
            r2 = {0, 0, 1, 0, 1, 1, 1, 1, 0, 0, 1, 0} // fill-array
            boolean r1 = r2[r1]
            if (r1 == 0) goto L_0x00cc
            I0.l r8 = r12.f591f
            double r7 = r8.f1315f
            r21 = r3
            double r2 = r11.f599d
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x00ce
            double r2 = r11.f600e
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x00ce
        L_0x00c9:
            r2 = 15
            goto L_0x00e2
        L_0x00cc:
            r21 = r3
        L_0x00ce:
            if (r1 != 0) goto L_0x00e1
            I0.l r1 = r12.f591f
            double r1 = r1.f1315f
            double r3 = r11.f601f
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x00e1
            double r3 = r11.f600e
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x00e1
            goto L_0x00c9
        L_0x00e1:
            r2 = r9
        L_0x00e2:
            double r1 = (double) r2
            r3 = 5
            double[] r4 = new double[r3]
            r4[r9] = r16
            r4[r10] = r21
            r7 = 2
            r4[r7] = r13
            r7 = 3
            r4[r7] = r5
            r5 = 4
            r4[r5] = r1
            r13 = 0
        L_0x00f5:
            if (r9 >= r3) goto L_0x00fc
            r1 = r4[r9]
            double r13 = r13 + r1
            int r9 = r9 + r10
            goto L_0x00f5
        L_0x00fc:
            double r13 = r13 / r18
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.U1.c(int):double");
    }

    public final double d(int i2) {
        double d2 = 0.0d;
        for (double d3 : b(i2)) {
            d2 += d3;
        }
        double g2 = g(i2) + d2;
        T1 t12 = this.g;
        double[] dArr = t12.f598c[i2];
        Objects.requireNonNull(this.f627d);
        double[] dArr2 = t12.f598c[i2];
        return g2 + dArr[0] + dArr2[2] + dArr2[1] + dArr2[3] + dArr2[5] + dArr2[6] + dArr2[4];
    }

    public final double e(int i2) {
        Objects.requireNonNull(this.f626c);
        m mVar = this.f628e;
        S1 s1 = this.f629f;
        if (i2 == 0) {
            mVar.getClass();
            double I02 = m.I0((s1.f586a[0] + this.f625b) + 90.0d, 180) / 3.0d;
            if (I02 > 180.0d) {
                I02 = 360.0d - I02;
            }
            return I02 / 3.0d;
        } else if (i2 == 1) {
            double[] dArr = s1.f586a;
            mVar.getClass();
            double I03 = m.I0(dArr[1] - dArr[0], 360);
            if (I03 > 180.0d) {
                I03 = 360.0d - I03;
            }
            return I03 / 3.0d;
        } else {
            this.g.getClass();
            return f(i2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0124  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double f(int r23) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = 7
            H0.S1 r3 = r0.f629f
            boolean r4 = r3.f590e
            H0.T1 r5 = r0.g
            H0.b r6 = r0.f626c
            r7 = 1
            r8 = 0
            r10 = 0
            java.util.Objects.requireNonNull(r6)
            if (r4 == 0) goto L_0x001c
            if (r1 != 0) goto L_0x0019
            return r8
        L_0x0019:
            if (r1 != r7) goto L_0x0036
            return r8
        L_0x001c:
            H0.R1 r4 = r0.f627d
            if (r1 != 0) goto L_0x002a
            double[][] r1 = r5.f598c
            r1 = r1[r10]
            java.util.Objects.requireNonNull(r4)
            r2 = r1[r2]
            return r2
        L_0x002a:
            if (r1 != r7) goto L_0x0036
            double[][] r1 = r5.f598c
            r1 = r1[r7]
            java.util.Objects.requireNonNull(r4)
            r2 = r1[r7]
            return r2
        L_0x0036:
            double[] r4 = new double[r2]
            r4 = {4607052738999827163, 0, 4602895163091546536, 4616293558882358297, 4590652118497340588, 4609894243301240043, 4584979888809862977} // fill-array
            double[] r2 = new double[r2]
            r2 = {4643236844115610881, 0, 4643461394296719016, 4639974253586808832, 4641945985798666977, 4644486825229061980, 4642533564812550472} // fill-array
            I0.l r7 = r3.f591f
            double r11 = r7.f1315f
            double r13 = r0.f624a
            double r8 = r5.g
            double r11 = r11 + r8
            r7 = 4627448617123184640(0x4038000000000000, double:24.0)
            double r11 = r11 / r7
            double r11 = r11 + r13
            r7 = 4674969372236709888(0x40e0d3e000000000, double:34463.0)
            double r11 = r11 - r7
            java.util.Objects.requireNonNull(r6)
            r5 = 6
            r6 = 5
            r7 = 4
            r8 = 3
            if (r1 != r8) goto L_0x0076
            I0.l r9 = r3.f591f
            int r9 = r9.f1312c
            int r9 = r9 + -1900
            double r13 = (double) r9
            r17 = 4563776365303450378(0x3f55ca6ca03c4b0a, double:0.00133)
            double r13 = r13 * r17
            r17 = 4619195770806028206(0x401aae147ae147ae, double:6.67)
            double r17 = r17 - r13
            r9 = r17
            r18 = r11
            goto L_0x00bf
        L_0x0076:
            r13 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            if (r1 != r7) goto L_0x0094
            I0.l r9 = r3.f591f
            int r9 = r9.f1312c
            int r9 = r9 + -1900
            r18 = r11
            double r10 = (double) r9
            r20 = 4574374596234548819(0x3f7b71758e219653, double:0.0067)
            double r10 = r10 * r20
            r20 = 4614680912179589284(0x400aa3d70a3d70a4, double:3.33)
            double r10 = r10 + r20
            double r9 = r10 * r13
            goto L_0x00bf
        L_0x0094:
            r18 = r11
            r9 = 4617315517961601024(0x4014000000000000, double:5.0)
            if (r1 != r6) goto L_0x00ac
            I0.l r11 = r3.f591f
            int r11 = r11.f1312c
            int r11 = r11 + -1900
            double r11 = (double) r11
            r20 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            double r11 = r11 * r20
            double r11 = r11 + r9
            double r9 = r11 * r13
            goto L_0x00bf
        L_0x00ac:
            if (r1 != r5) goto L_0x00bd
            I0.l r11 = r3.f591f
            int r11 = r11.f1312c
            int r11 = r11 + -1900
            double r11 = (double) r11
            r13 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            double r11 = r11 * r13
            double r9 = r9 + r11
            goto L_0x00bf
        L_0x00bd:
            r9 = 0
        L_0x00bf:
            C0.m r11 = r0.f628e
            r12 = 2
            r13 = 4611686018427387904(0x4000000000000000, double:2.0)
            r15 = 360(0x168, float:5.04E-43)
            if (r1 == r12) goto L_0x00fd
            if (r1 == r7) goto L_0x00fd
            if (r1 != r5) goto L_0x00cd
            goto L_0x00fd
        L_0x00cd:
            if (r1 == r6) goto L_0x00d1
            if (r1 != r8) goto L_0x00d3
        L_0x00d1:
            r5 = 0
            goto L_0x00d6
        L_0x00d3:
            r8 = 0
            goto L_0x011b
        L_0x00d6:
            r6 = r4[r5]
            double r6 = r6 * r18
            r16 = r2[r5]
            double r6 = r6 + r16
            r11.getClass()
            double r5 = C0.m.I0(r6, r15)
            double[] r3 = r3.f586a
            r7 = r3[r1]
            double r7 = r7 + r5
            double r7 = r7 / r13
            r3 = r4[r1]
            double r11 = r18 * r3
            r1 = r2[r1]
            double r11 = r11 + r1
            double r11 = r11 + r9
        L_0x00f3:
            double r1 = C0.m.I0(r11, r15)
            double r1 = r1 - r7
            double r8 = java.lang.Math.abs(r1)
            goto L_0x011b
        L_0x00fd:
            r5 = r4[r1]
            double r5 = r5 * r18
            r7 = r2[r1]
            double r5 = r5 + r7
            double r5 = r5 + r9
            r11.getClass()
            double r5 = C0.m.I0(r5, r15)
            double[] r3 = r3.f586a
            r7 = r3[r1]
            double r7 = r7 + r5
            double r7 = r7 / r13
            r1 = 0
            r3 = r4[r1]
            double r11 = r18 * r3
            r1 = r2[r1]
            double r11 = r11 + r1
            goto L_0x00f3
        L_0x011b:
            r1 = 4640537203540230144(0x4066800000000000, double:180.0)
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x012b
            r1 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r8 = r1 - r8
        L_0x012b:
            r1 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r8 = r8 / r1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.U1.f(int):double");
    }

    public final double g(int i2) {
        S1 s1 = this.f629f;
        double abs = Math.abs(s1.f586a[i2] - s1.f588c[this.f626c.f715H[i2]]);
        if (abs > 180.0d) {
            abs = 360.0d - abs;
        }
        return abs / 3.0d;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0217, code lost:
        if (r0 == 1) goto L_0x0221;
     */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double h(double r24, int r26) {
        /*
            r23 = this;
            r0 = r26
            r1 = 11
            float[] r2 = new float[r1]
            r3 = 0
            r4 = 0
            r2[r3] = r4
            r5 = 1
            r6 = 1056964608(0x3f000000, float:0.5)
            r2[r5] = r6
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 2
            r2[r8] = r7
            r7 = 3
            r9 = -1090519040(0xffffffffbf000000, float:-0.5)
            r2[r7] = r9
            r10 = 4
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2[r10] = r11
            r12 = 5
            r13 = 1073741824(0x40000000, float:2.0)
            r2[r12] = r13
            r14 = 6
            r2[r14] = r9
            r15 = 7
            r2[r15] = r9
            r16 = 8
            r2[r16] = r9
            r17 = 9
            r2[r17] = r9
            r18 = 10
            r2[r18] = r4
            float[] r6 = new float[r1]
            r6[r3] = r4
            r6[r5] = r13
            r6[r8] = r9
            r6[r7] = r9
            r6[r10] = r11
            r6[r12] = r13
            r6[r14] = r9
            r6[r15] = r9
            r20 = 1065353216(0x3f800000, float:1.0)
            r6[r16] = r20
            r20 = -1073741824(0xffffffffc0000000, float:-2.0)
            r6[r17] = r20
            r6[r18] = r4
            float[] r11 = new float[r1]
            r11[r3] = r4
            r19 = 1056964608(0x3f000000, float:0.5)
            r11[r5] = r19
            r21 = 1065353216(0x3f800000, float:1.0)
            r11[r8] = r21
            r11[r7] = r19
            r21 = -1073741824(0xffffffffc0000000, float:-2.0)
            r11[r10] = r21
            r11[r12] = r13
            r11[r14] = r9
            r11[r15] = r19
            r21 = -1077936128(0xffffffffbfc00000, float:-1.5)
            r11[r16] = r21
            r11[r17] = r9
            r11[r18] = r4
            float[] r9 = new float[r1]
            r9[r3] = r4
            r9[r5] = r19
            r19 = 1069547520(0x3fc00000, float:1.5)
            r9[r8] = r19
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r9[r7] = r19
            r9[r10] = r19
            r9[r12] = r13
            r9[r14] = r4
            r9[r15] = r19
            r13 = -1090519040(0xffffffffbf000000, float:-0.5)
            r9[r16] = r13
            r9[r17] = r13
            r9[r18] = r4
            int[] r4 = new int[r1]
            r4[r3] = r3
            r13 = 15
            r4[r5] = r13
            r19 = 45
            r4[r8] = r19
            r20 = 30
            r4[r7] = r20
            r4[r10] = r3
            r21 = 60
            r4[r12] = r21
            r4[r14] = r19
            r4[r15] = r20
            r4[r16] = r13
            r4[r17] = r3
            r4[r18] = r3
            int[] r13 = new int[r1]
            r13[r3] = r3
            r13[r5] = r21
            r13[r8] = r19
            r13[r7] = r20
            r13[r10] = r3
            r13[r12] = r21
            r13[r14] = r19
            r13[r15] = r20
            r13[r16] = r21
            r13[r17] = r3
            r13[r18] = r3
            int[] r15 = new int[r1]
            r15[r3] = r3
            r22 = 15
            r15[r5] = r22
            r15[r8] = r19
            r15[r7] = r21
            r15[r10] = r3
            r15[r12] = r21
            r15[r14] = r19
            r19 = 7
            r15[r19] = r21
            r15[r16] = r22
            r15[r17] = r3
            r15[r18] = r3
            int[] r1 = new int[r1]
            r1[r3] = r3
            r1[r5] = r22
            r1[r8] = r21
            r1[r7] = r20
            r1[r10] = r3
            r1[r12] = r21
            r1[r14] = r21
            r19 = 7
            r1[r19] = r20
            r1[r16] = r22
            r1[r17] = r3
            r1[r18] = r3
            r12 = r23
            H0.b r7 = r12.f626c
            java.util.Objects.requireNonNull(r7)
            if (r0 != r14) goto L_0x0109
            r2 = r6
            r4 = r13
            goto L_0x0118
        L_0x0109:
            java.util.Objects.requireNonNull(r7)
            if (r0 != r10) goto L_0x0111
            r2 = r11
            r4 = r15
            goto L_0x0118
        L_0x0111:
            java.util.Objects.requireNonNull(r7)
            if (r0 != r8) goto L_0x0118
            r4 = r1
            r2 = r9
        L_0x0118:
            r20 = 4629137466983448576(0x403e000000000000, double:30.0)
            int r1 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r1 > 0) goto L_0x0122
        L_0x011e:
            r1 = 0
            goto L_0x01ec
        L_0x0122:
            r20 = 4633641066610819072(0x404e000000000000, double:60.0)
            int r1 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r1 > 0) goto L_0x0137
            r1 = r4[r3]
            double r3 = (double) r1
            r8 = 4629137466983448576(0x403e000000000000, double:30.0)
            double r8 = r24 - r8
            r1 = r2[r5]
        L_0x0131:
            double r1 = (double) r1
            double r8 = r8 * r1
            double r1 = r8 + r3
            goto L_0x01ec
        L_0x0137:
            r20 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r1 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r1 > 0) goto L_0x014f
            r1 = r4[r5]
            double r3 = (double) r1
            r13 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r13 = r24 - r13
            r1 = r2[r8]
            double r1 = (double) r1
            double r13 = r13 * r1
            double r1 = r13 + r3
            goto L_0x01ec
        L_0x014f:
            r20 = 4638144666238189568(0x405e000000000000, double:120.0)
            int r1 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r1 > 0) goto L_0x0169
            r1 = r4[r8]
            double r3 = (double) r1
            r8 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r8 = r24 - r8
            r1 = 3
            r2 = r2[r1]
        L_0x0162:
            double r13 = (double) r2
            double r8 = r8 * r13
            double r2 = r8 + r3
            r1 = r2
            goto L_0x01ec
        L_0x0169:
            r1 = 3
            r8 = 4639481672377565184(0x4062c00000000000, double:150.0)
            int r3 = (r24 > r8 ? 1 : (r24 == r8 ? 0 : -1))
            if (r3 > 0) goto L_0x017d
            r3 = r4[r1]
            double r3 = (double) r3
            r8 = 4638144666238189568(0x405e000000000000, double:120.0)
            double r8 = r24 - r8
            r1 = r2[r10]
            goto L_0x0131
        L_0x017d:
            r8 = 4640537203540230144(0x4066800000000000, double:180.0)
            int r1 = (r24 > r8 ? 1 : (r24 == r8 ? 0 : -1))
            if (r1 > 0) goto L_0x0194
            r1 = r4[r10]
            double r3 = (double) r1
            r8 = 4639481672377565184(0x4062c00000000000, double:150.0)
            double r8 = r24 - r8
            r1 = 5
            r2 = r2[r1]
            goto L_0x0162
        L_0x0194:
            r1 = 5
            r8 = 4641592734702895104(0x406a400000000000, double:210.0)
            int r3 = (r24 > r8 ? 1 : (r24 == r8 ? 0 : -1))
            if (r3 > 0) goto L_0x01ab
            r3 = r4[r1]
            double r3 = (double) r3
            r8 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r8 = r24 - r8
            r1 = r2[r14]
            goto L_0x0131
        L_0x01ab:
            r8 = 4642648265865560064(0x406e000000000000, double:240.0)
            int r1 = (r24 > r8 ? 1 : (r24 == r8 ? 0 : -1))
            if (r1 > 0) goto L_0x01c0
            r1 = r4[r14]
            double r3 = (double) r1
            r8 = 4641592734702895104(0x406a400000000000, double:210.0)
            double r8 = r24 - r8
            r1 = 7
            r1 = r2[r1]
            goto L_0x0131
        L_0x01c0:
            r1 = 7
            r8 = 4643457506423603200(0x4070e00000000000, double:270.0)
            int r3 = (r24 > r8 ? 1 : (r24 == r8 ? 0 : -1))
            if (r3 > 0) goto L_0x01d5
            r1 = r4[r1]
            double r3 = (double) r1
            r8 = 4642648265865560064(0x406e000000000000, double:240.0)
            double r8 = r24 - r8
            r1 = r2[r16]
            goto L_0x0131
        L_0x01d5:
            r8 = 4643985272004935680(0x4072c00000000000, double:300.0)
            int r1 = (r24 > r8 ? 1 : (r24 == r8 ? 0 : -1))
            if (r1 > 0) goto L_0x011e
            r1 = r4[r16]
            double r3 = (double) r1
            r8 = 4643457506423603200(0x4070e00000000000, double:270.0)
            double r8 = r24 - r8
            r1 = r2[r17]
            goto L_0x0131
        L_0x01ec:
            boolean r3 = r23.j()
            if (r3 != 0) goto L_0x01fc
            java.util.Objects.requireNonNull(r7)
            r3 = 3
            if (r0 != r3) goto L_0x01fd
            r3 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r1 = r1 * r3
            return r1
        L_0x01fc:
            r3 = 3
        L_0x01fd:
            java.util.Objects.requireNonNull(r7)
            if (r0 == r10) goto L_0x0224
            java.util.Objects.requireNonNull(r7)
            if (r0 != r3) goto L_0x0208
            goto L_0x0224
        L_0x0208:
            java.util.Objects.requireNonNull(r7)
            r3 = 5
            if (r0 == r3) goto L_0x0221
            boolean r3 = r23.k()
            if (r3 == 0) goto L_0x021a
            java.util.Objects.requireNonNull(r7)
            if (r0 != r5) goto L_0x021a
            goto L_0x0221
        L_0x021a:
            r3 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r1 = r1 * r3
            r3 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r1 = r1 / r3
            return r1
        L_0x0221:
            r3 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r1 = r1 / r3
        L_0x0224:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.U1.h(double, int):double");
    }

    public final double i(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        double z2;
        s sVar = new s(this.f630h);
        int[] iArr = {4, 3, 0, 2, 8, 1, 9};
        int[] iArr2 = {4, 3, 7, 5, 11, 6, 10};
        int[] iArr3 = {2, 5, 3, 1, 0, 3, 5, 2, 4, 6, 6, 4};
        double[] dArr = new double[5];
        S1 s1 = this.f629f;
        if (s1.f590e) {
            System.arraycopy(new double[]{2.0d, 4.0d, 10.0d, 15.0d, 20.0d}, 0, dArr, 0, 5);
        } else {
            System.arraycopy(new double[]{1.875d, 3.75d, 7.5d, 15.0d, 22.5d}, 0, dArr, 0, 5);
        }
        C0003b bVar = this.f626c;
        switch (i3) {
            case 0:
                i4 = s1.f589d[i2];
                break;
            case 1:
                Objects.requireNonNull(bVar);
                i4 = (int) (sVar.z(s1.f586a[i2], 1) / 30.0d);
                break;
            case 2:
                Objects.requireNonNull(bVar);
                z2 = sVar.z(s1.f586a[i2], 2);
                break;
            case 3:
                Objects.requireNonNull(bVar);
                z2 = sVar.z(s1.f586a[i2], 4);
                break;
            case 4:
                Objects.requireNonNull(bVar);
                z2 = sVar.z(s1.f586a[i2], 5);
                break;
            case 5:
                Objects.requireNonNull(bVar);
                z2 = sVar.z(s1.f586a[i2], 7);
                break;
            case 6:
                Objects.requireNonNull(bVar);
                z2 = sVar.z(s1.f586a[i2], 12);
                break;
            default:
                i4 = -1;
                break;
        }
        i4 = (int) (z2 / 30.0d);
        if (i4 == iArr[i2] || i4 == iArr2[i2]) {
            return 30.0d;
        }
        int i7 = iArr3[i4];
        int[] iArr4 = s1.f589d;
        this.f628e.getClass();
        int[][] iArr5 = {new int[]{0, 1, 1, 0, 1, -1, -1, -1, -1}, new int[]{1, 0, 0, 1, 0, 0, 0, -1, -1}, new int[]{1, 1, 0, -1, 1, 0, 0, -1, 1}, new int[]{1, -1, 0, 0, 0, 1, 0, 0, 0}, new int[]{1, 1, 1, -1, 0, -1, 0, 1, 0}, new int[]{-1, -1, 0, 1, 0, 0, 1, 1, 1}, new int[]{-1, -1, -1, 1, 0, 1, 0, 1, -1}};
        int J02 = m.J0(iArr4[i2] - iArr4[i7], 12);
        if (J02 == 1 || J02 == 2 || J02 == 3 || J02 == 11 || J02 == 10 || J02 == 9) {
            i5 = iArr5[i2][i7];
            i6 = 1;
        } else {
            i5 = iArr5[i2][i7];
            i6 = -1;
        }
        return dArr[i5 + i6 + 2];
    }

    public final boolean j() {
        C0003b bVar = this.f626c;
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(bVar);
        int[] iArr = {0, 2, 6, 7, 8};
        S1 s1 = this.f629f;
        double[] dArr = s1.f586a;
        Objects.requireNonNull(bVar);
        int i2 = (int) (dArr[3] / 30.0d);
        for (int i3 = 0; i3 < 5; i3++) {
            if (((int) (s1.f586a[iArr[i3]] / 30.0d)) == i2) {
                return false;
            }
        }
        if (!k()) {
            double[] dArr2 = s1.f586a;
            Objects.requireNonNull(bVar);
            if (i2 == ((int) (dArr2[1] / 30.0d))) {
                return false;
            }
        }
        return true;
    }

    public final boolean k() {
        S1 s1 = this.f629f;
        double[] dArr = s1.f586a;
        Objects.requireNonNull(this.f626c);
        this.f628e.getClass();
        if (m.I0(dArr[1] - s1.f586a[0], 360) < 180.0d) {
            return true;
        }
        return false;
    }
}
