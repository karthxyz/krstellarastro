package H0;

import A.a;
import C0.m;
import C0.s;
import android.content.Context;
import com.guruvashishta.brahmaved.R;
import java.util.Objects;

public final class U {

    /* renamed from: a  reason: collision with root package name */
    public I f604a;

    /* renamed from: b  reason: collision with root package name */
    public final m f605b;

    /* renamed from: c  reason: collision with root package name */
    public final C0003b f606c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f607d;

    /* renamed from: e  reason: collision with root package name */
    public int f608e;

    /* renamed from: f  reason: collision with root package name */
    public int f609f;
    public int g;

    /* renamed from: h  reason: collision with root package name */
    public int f610h;

    /* renamed from: i  reason: collision with root package name */
    public final int[][] f611i = {new int[]{1, 3, 0, 0, 0, 0, 0, 0, 17, 0}, new int[]{1, 2, 1, 1, 0, 1, 1, 1, 16, 1}, new int[]{1, 1, 2, 2, -1, 2, 2, 1, 15, 2}, new int[]{1, 0, 1, 3, 1, 2, 3, 0, 14, 3}, new int[]{1, 4, 0, 3, -1, 1, 4, 2, -1, 4}, new int[]{3, 5, 1, 4, 2, 0, 5, 1, 21, 3}, new int[]{3, 3, 0, 6, -1, 0, 6, 0, 20, 2}, new int[]{3, 2, 0, 2, 3, 1, 0, 0, 19, 1}, new int[]{3, 1, 2, 6, 3, 2, 1, 1, 18, 0}, new int[]{3, 0, 2, 5, 4, 2, 2, 1, 26, 0}, new int[]{3, 4, 1, 5, 4, 1, 3, 1, 25, 1}, new int[]{0, 5, 1, 10, -1, 0, 4, 1, 24, 2}, new int[]{0, 3, 0, 8, 5, 0, 5, 0, 23, 3}, new int[]{0, 2, 2, 7, -1, 1, 6, 1, -1, 4}, new int[]{0, 1, 0, 8, 6, 2, 0, 1, 3, 3}, new int[]{0, 0, 2, 7, -1, 2, 1, 1, 2, 2}, new int[]{2, 4, 0, 9, 7, 1, 2, 0, 1, 1}, new int[]{2, 5, 2, 9, 7, 0, 3, 1, 0, 0}, new int[]{2, 3, 2, 4, 8, 0, 4, 2, 8, 0}, new int[]{2, 2, 1, 12, 8, 1, 5, 1, 7, 1}, new int[]{2, 1, 1, 11, -1, 2, 6, 1, 6, 2}, new int[]{2, 0, 0, 12, 9, 2, 1, 0, 5, 3}, new int[]{4, 4, 2, 13, -1, 1, 2, 1, -1, 4}, new int[]{4, 5, 2, 0, 10, 0, 3, 2, 12, 3}, new int[]{4, 3, 1, 13, -1, 0, 4, 0, 11, 2}, new int[]{4, 2, 1, 10, 11, 1, 5, 0, 10, 1}, new int[]{4, 1, 0, 1, 11, 2, 6, 1, 9, 0}};

    public U(Context context) {
        Context context2 = context;
        Context context3 = context;
        this.f606c = new C0003b(context3);
        this.f605b = new m(context3);
        this.f607d = context3;
    }

    public static int b(int i2, int i3) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    return -1;
                }
                if (i3 == 0) {
                    return 2;
                }
                if (i3 == 1) {
                    return 0;
                }
                return 1;
            } else if (i3 == 0) {
                return 1;
            } else {
                if (i3 == 1) {
                    return 2;
                }
                return 0;
            }
        } else if (i3 == 0) {
            return 0;
        } else {
            if (i3 == 1) {
                return 1;
            }
            return 2;
        }
    }

    public static int[] m(double[] dArr) {
        int[] iArr = new int[10];
        for (int i2 = 0; i2 < 10; i2++) {
            iArr[i2] = (int) (dArr[i2] / 30.0d);
        }
        return iArr;
    }

    public static String n(double[] dArr, int i2) {
        String str = "";
        for (int i3 = 0; i3 < 9; i3++) {
            double d2 = dArr[i3];
            int i4 = i2 * 30;
            if (d2 >= ((double) i4) && d2 < ((double) (i4 + 30))) {
                str = str + " " + i3;
            }
        }
        return str;
    }

    public final float a(int i2, int[] iArr) {
        float f2;
        float[] fArr = {1.0f, 2.0f, 1.5f, 1.0f, 1.0f};
        Objects.requireNonNull(this.f606c);
        int[] iArr2 = {0, 2, 6, 7, 8};
        float f3 = 0.0f;
        for (int i3 = 0; i3 < 5; i3++) {
            int i4 = iArr[iArr2[i3]];
            if (i4 == i2) {
                f2 = fArr[i3];
            } else {
                this.f605b.getClass();
                if (i4 == m.J0(i2 + 1, 12)) {
                    f2 = fArr[i3];
                } else if (iArr[iArr2[i3]] == m.J0(i2 + 3, 12)) {
                    f2 = fArr[i3];
                } else if (iArr[iArr2[i3]] == m.J0(i2 + 6, 12)) {
                    f2 = fArr[i3];
                } else if (iArr[iArr2[i3]] == m.J0(i2 + 7, 12)) {
                    f2 = fArr[i3];
                } else if (iArr[iArr2[i3]] == m.J0(i2 + 11, 12)) {
                    f2 = fArr[i3];
                }
            }
            f3 += f2;
        }
        return f3;
    }

    public final float[] c(double[] dArr) {
        int[] m2 = m(dArr);
        Objects.requireNonNull(this.f606c);
        return new float[]{a(m2[9], m2), a(m2[1], m2), a(m2[5], m2)};
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x012e, code lost:
        if (r5.equals(java.lang.String.valueOf((int) (r2.z(r21[9], 5) / 30.0d))) != false) goto L_0x0130;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(double[] r21, double[] r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = 6
            r2 = 4
            r3 = 2
            r5 = 3
            r6 = 1
            r7 = 0
            r8 = 12
            int[] r8 = new int[r8]
            r8 = {2, 5, 3, 1, 0, 3, 5, 2, 4, 6, 6, 4} // fill-array
            java.lang.String r14 = "11"
            java.lang.String r15 = "6"
            java.lang.String r9 = "0"
            java.lang.String r10 = "1"
            java.lang.String r11 = "9"
            java.lang.String r12 = "5"
            java.lang.String r13 = "3"
            java.lang.String[] r9 = new java.lang.String[]{r9, r10, r11, r12, r13, r14, r15}
            java.lang.String r15 = "5"
            java.lang.String r16 = "0"
            java.lang.String r10 = "6"
            java.lang.String r11 = "7"
            java.lang.String r12 = "3"
            java.lang.String r13 = "11"
            java.lang.String r14 = "9"
            java.lang.String[] r10 = new java.lang.String[]{r10, r11, r12, r13, r14, r15, r16}
            java.lang.String[] r11 = r20.f(r21)
            r12 = r22
            java.lang.String[] r12 = r0.f(r12)
            r13 = r12[r1]
            r14 = r11[r6]
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L_0x0054
            r13 = r12[r7]
            r14 = r11[r6]
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r13 = r7
            goto L_0x0055
        L_0x0054:
            r13 = r6
        L_0x0055:
            r14 = r12[r1]
            r15 = 9
            r4 = r11[r15]
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x006b
            r4 = r12[r7]
            r14 = r11[r15]
            boolean r4 = r4.equals(r14)
            if (r4 == 0) goto L_0x006c
        L_0x006b:
            int r13 = r13 + r6
        L_0x006c:
            r4 = r12[r1]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r8[r4]
            r14 = r11[r5]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            int r14 = r14.intValue()
            r17 = 11
            if (r4 == r14) goto L_0x00cf
            r4 = r12[r7]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r8[r4]
            r14 = r11[r5]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            int r14 = r14.intValue()
            if (r4 != r14) goto L_0x009f
            goto L_0x00cf
        L_0x009f:
            r4 = r12[r1]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r8[r4]
            r14 = r11[r17]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            int r14 = r14.intValue()
            if (r4 == r14) goto L_0x00cf
            r4 = r12[r7]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r8[r4]
            r14 = r11[r17]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            int r14 = r14.intValue()
            if (r4 != r14) goto L_0x00d0
        L_0x00cf:
            int r13 = r13 + r6
        L_0x00d0:
            r4 = r12[r2]
            r14 = r11[r3]
            boolean r4 = r4.equals(r14)
            r14 = 7
            if (r4 != 0) goto L_0x00e5
            r4 = r12[r14]
            r5 = r11[r3]
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x00e6
        L_0x00e5:
            int r13 = r13 + r6
        L_0x00e6:
            r2 = r12[r2]
            r4 = 10
            r5 = r11[r4]
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x00fc
            r2 = r12[r14]
            r5 = r11[r4]
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x00fd
        L_0x00fc:
            int r13 = r13 + r6
        L_0x00fd:
            C0.s r2 = new C0.s
            android.content.Context r5 = r0.f607d
            r2.<init>((android.content.Context) r5)
            r5 = r12[r7]
            r14 = 8
            r14 = r11[r14]
            boolean r5 = r5.equals(r14)
            if (r5 != 0) goto L_0x0130
            r5 = r12[r7]
            H0.b r14 = r0.f606c
            java.util.Objects.requireNonNull(r14)
            java.util.Objects.requireNonNull(r14)
            r14 = r21[r15]
            r4 = 5
            double r14 = r2.z(r14, r4)
            r18 = 4629137466983448576(0x403e000000000000, double:30.0)
            double r14 = r14 / r18
            int r2 = (int) r14
            java.lang.String r2 = java.lang.String.valueOf(r2)
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x0131
        L_0x0130:
            int r13 = r13 + r6
        L_0x0131:
            r2 = r12[r7]
            r4 = r11[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r9[r4]
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x01d5
            r2 = r12[r1]
            r4 = r11[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r9[r4]
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x01d5
            r2 = r12[r7]
            r4 = 10
            r5 = r11[r4]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r5 = r5.intValue()
            r5 = r9[r5]
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x01d5
            r2 = r12[r1]
            r5 = r11[r4]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            int r4 = r4.intValue()
            r4 = r9[r4]
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x01d5
            r2 = r12[r7]
            r4 = r11[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r10[r4]
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x01d5
            r2 = r12[r1]
            r3 = r11[r3]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            r3 = r10[r3]
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x01d5
            r2 = r12[r7]
            r3 = 10
            r4 = r11[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r10[r4]
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x01d5
            r2 = r12[r1]
            r3 = r11[r3]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            r3 = r10[r3]
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x01d6
        L_0x01d5:
            int r13 = r13 + r6
        L_0x01d6:
            r2 = r12[r7]
            r3 = 3
            r4 = r11[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r9[r4]
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x027b
            r2 = r12[r1]
            r4 = r11[r3]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            int r3 = r3.intValue()
            r3 = r9[r3]
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x027b
            r2 = r12[r7]
            r3 = r11[r17]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            r3 = r9[r3]
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x027b
            r2 = r12[r1]
            r3 = r11[r17]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            r3 = r9[r3]
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x027b
            r2 = r12[r7]
            r3 = 3
            r4 = r11[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r10[r4]
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x027b
            r2 = r12[r1]
            r3 = r11[r3]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            r3 = r10[r3]
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x027b
            r2 = r12[r7]
            r3 = r11[r17]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            r3 = r10[r3]
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x027b
            r2 = r12[r1]
            r3 = r11[r17]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            r3 = r10[r3]
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0279
            goto L_0x027b
        L_0x0279:
            r2 = 5
            goto L_0x027d
        L_0x027b:
            int r13 = r13 + r6
            goto L_0x0279
        L_0x027d:
            r3 = r11[r2]
            r4 = r12[r1]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r4 = r4.intValue()
            r4 = r8[r4]
            java.lang.String r4 = java.lang.String.valueOf(r4)
            boolean r3 = r3.contains(r4)
            r4 = 13
            if (r3 != 0) goto L_0x02e3
            r3 = r11[r2]
            r2 = r12[r7]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r2 = r2.intValue()
            r2 = r8[r2]
            java.lang.String r2 = java.lang.String.valueOf(r2)
            boolean r2 = r3.contains(r2)
            if (r2 == 0) goto L_0x02b0
            goto L_0x02e3
        L_0x02b0:
            r2 = r11[r4]
            r1 = r12[r1]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r1 = r1.intValue()
            r1 = r8[r1]
            java.lang.String r1 = java.lang.String.valueOf(r1)
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L_0x02e3
            r1 = r11[r4]
            r2 = r12[r7]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r2 = r2.intValue()
            r2 = r8[r2]
            java.lang.String r2 = java.lang.String.valueOf(r2)
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L_0x02e1
            goto L_0x02e3
        L_0x02e1:
            r1 = 5
            goto L_0x02e5
        L_0x02e3:
            int r13 = r13 + r6
            goto L_0x02e1
        L_0x02e5:
            r2 = r11[r1]
            boolean r2 = r2.isEmpty()
            java.lang.String r3 = " "
            if (r2 != 0) goto L_0x0321
            r2 = r12[r1]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x02ff
            r2 = r12[r4]
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0321
        L_0x02ff:
            r2 = r11[r1]
            java.lang.String[] r2 = r2.split(r3)
            int r5 = r2.length
            r8 = r7
            r9 = r8
        L_0x0308:
            if (r8 >= r5) goto L_0x0322
            r10 = r2[r8]
            r14 = r12[r1]
            boolean r1 = r14.contains(r10)
            if (r1 != 0) goto L_0x031c
            r1 = r12[r4]
            boolean r1 = r1.contains(r10)
            if (r1 == 0) goto L_0x031e
        L_0x031c:
            int r13 = r13 + r6
            r9 = r6
        L_0x031e:
            int r8 = r8 + r6
            r1 = 5
            goto L_0x0308
        L_0x0321:
            r9 = r7
        L_0x0322:
            if (r9 != 0) goto L_0x035c
            r1 = r11[r4]
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x035c
            r1 = 5
            r2 = r12[r1]
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L_0x033d
            r1 = r12[r4]
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x035c
        L_0x033d:
            r1 = r11[r4]
            java.lang.String[] r1 = r1.split(r3)
            int r2 = r1.length
        L_0x0344:
            if (r7 >= r2) goto L_0x035c
            r3 = r1[r7]
            r5 = 5
            r8 = r12[r5]
            boolean r8 = r8.contains(r3)
            if (r8 != 0) goto L_0x0359
            r8 = r12[r4]
            boolean r3 = r8.contains(r3)
            if (r3 == 0) goto L_0x035a
        L_0x0359:
            int r13 = r13 + r6
        L_0x035a:
            int r7 = r7 + r6
            goto L_0x0344
        L_0x035c:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.U.d(double[], double[]):int");
    }

    public final int[] e(double[] dArr) {
        int[] iArr = {2, 5, 3, 1, 0, 3, 5, 2, 4, 6, 6, 4};
        Objects.requireNonNull(this.f606c);
        int i2 = (int) (dArr[9] / 30.0d);
        this.f605b.getClass();
        int b3 = b(m.J0((int) (dArr[iArr[i2]] / 30.0d), 3), m.J0((int) (dArr[iArr[m.J0(i2 + 7, 12)]] / 30.0d), 3));
        int b4 = b(m.J0((int) (dArr[1] / 30.0d), 3), m.J0((int) (dArr[6] / 30.0d), 3));
        int i3 = (int) (dArr[9] / 30.0d);
        int I02 = (int) (m.I0(((dArr[11] * 30.0d) / 2.5d) + dArr[10], 360) / 30.0d);
        if (I02 % 2 != 0) {
            I02 = 13 - I02;
        }
        return new int[]{b3, b4, b(m.J0(i3, 3), m.J0(I02, 3))};
    }

    public final String[] f(double[] dArr) {
        double[] dArr2 = dArr;
        int[] iArr = {2, 5, 3, 1, 0, 3, 5, 2, 4, 6, 6, 4};
        int[] iArr2 = {8, 5, 0, 1, 2, 7, 4, 6, 3};
        String[] strArr = new String[14];
        Objects.requireNonNull(this.f606c);
        strArr[6] = String.valueOf((int) (dArr2[1] / 30.0d));
        this.f605b.getClass();
        strArr[7] = String.valueOf(iArr2[m.J0((int) ((dArr2[1] * 60.0d) / 800.0d), 9)]);
        int i2 = (int) (dArr2[9] / 30.0d);
        strArr[0] = String.valueOf(i2);
        int J02 = m.J0(6 + i2, 12);
        strArr[8] = String.valueOf(J02);
        strArr[1] = String.valueOf((int) (dArr2[iArr[i2]] / 30.0d));
        strArr[9] = String.valueOf((int) (dArr2[iArr[J02]] / 30.0d));
        strArr[2] = String.valueOf(iArr[Integer.valueOf(strArr[1]).intValue()]);
        strArr[10] = String.valueOf(iArr[Integer.valueOf(strArr[9]).intValue()]);
        s sVar = new s(this.f607d);
        strArr[3] = String.valueOf(iArr[(int) (sVar.z(dArr2[iArr[i2]], 5) / 30.0d)]);
        strArr[11] = String.valueOf(iArr[(int) (sVar.z(dArr2[iArr[J02]], 5) / 30.0d)]);
        strArr[4] = String.valueOf(iArr2[m.J0((int) ((dArr2[9] * 60.0d) / 800.0d), 9)]);
        strArr[12] = String.valueOf(iArr2[m.J0((int) ((dArr2[iArr[J02]] * 60.0d) / 800.0d), 9)]);
        strArr[5] = n(dArr2, i2);
        strArr[13] = n(dArr2, J02);
        return strArr;
    }

    public final boolean g() {
        int i2 = this.f610h - this.f609f;
        this.f605b.getClass();
        int J02 = m.J0(i2, 9);
        String[] strArr = new String[3];
        this.f604a.f465c = strArr;
        Context context = this.f607d;
        strArr[0] = context.getResources().getStringArray(R.array.tara)[m.J0(9 - J02, 9)];
        this.f604a.f465c[1] = context.getResources().getStringArray(R.array.tara)[J02];
        if (J02 == 1 || J02 == 3 || J02 == 5 || J02 == 7 || J02 == 8) {
            this.f604a.f465c[2] = String.valueOf(3);
            return true;
        }
        this.f604a.f465c[2] = String.valueOf(0);
        if (!p() || !h()) {
            return false;
        }
        return true;
    }

    public final boolean h() {
        int[][] iArr = {new int[]{6, 4, 2}, new int[]{5, 6, 1}, new int[]{0, 0, 6}};
        int i2 = this.f609f;
        int[][] iArr2 = this.f611i;
        int i3 = iArr2[i2][2];
        int i4 = iArr2[this.f610h][2];
        String[] strArr = new String[3];
        this.f604a.f468f = strArr;
        Context context = this.f607d;
        strArr[0] = context.getResources().getStringArray(R.array.gana)[i4];
        this.f604a.f468f[1] = context.getResources().getStringArray(R.array.gana)[i3];
        this.f604a.f468f[2] = String.valueOf(iArr[i3][i4]);
        if (iArr[i3][i4] != 0) {
            return true;
        }
        if (!i() || !o()) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        float[][] fArr = {new float[]{5.0f, 5.0f, 5.0f, 4.0f, 5.0f, 0.0f, 0.0f}, new float[]{5.0f, 5.0f, 4.0f, 1.0f, 4.0f, 0.5f, 0.5f}, new float[]{5.0f, 4.0f, 5.0f, 0.5f, 5.0f, 3.0f, 0.5f}, new float[]{4.0f, 1.0f, 0.5f, 5.0f, 0.5f, 5.0f, 4.0f}, new float[]{5.0f, 4.0f, 5.0f, 0.5f, 5.0f, 0.5f, 3.0f}, new float[]{0.0f, 0.5f, 3.0f, 5.0f, 0.5f, 5.0f, 5.0f}, new float[]{0.0f, 0.5f, 0.5f, 4.0f, 3.0f, 5.0f, 5.0f}};
        int[] iArr = this.f606c.f719c;
        int i2 = iArr[this.f608e];
        int i3 = iArr[this.g];
        String[] strArr = new String[3];
        this.f604a.f467e = strArr;
        Context context = this.f607d;
        strArr[0] = context.getResources().getStringArray(R.array.planets)[i3];
        this.f604a.f467e[1] = context.getResources().getStringArray(R.array.planets)[i2];
        this.f604a.f467e[2] = String.valueOf(fArr[i2][i3]);
        float f2 = fArr[i2][i3];
        if (f2 == 0.0f || f2 == 0.5f || f2 == 1.0f) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r1v8, types: [H0.I, java.lang.Object] */
    public final I j(double d2, double d3) {
        int i2;
        this.f608e = (int) (d2 / 30.0d);
        this.g = (int) (d3 / 30.0d);
        this.f609f = (int) ((d2 * 60.0d) / 800.0d);
        this.f610h = (int) ((60.0d * d3) / 800.0d);
        this.f604a = new Object();
        int[] iArr = {1, 0, 1, 3, 2, 0, 2, 3, 2, 0, 1, 3};
        if (this.f605b.Q("MESHA_IS_KSHATRIYA")) {
            System.arraycopy(new int[]{2, 1, 0, 3, 2, 1, 0, 3, 2, 1, 0, 3}, 0, iArr, 0, 12);
        }
        String[] strArr = new String[3];
        this.f604a.f463a = strArr;
        Context context = this.f607d;
        strArr[0] = context.getResources().getStringArray(R.array.jaathi)[iArr[this.g]];
        String[] strArr2 = this.f604a.f463a;
        String[] stringArray = context.getResources().getStringArray(R.array.jaathi);
        int i3 = iArr[this.f608e];
        strArr2[1] = stringArray[i3];
        if (iArr[this.g] >= i3) {
            this.f604a.f463a[2] = String.valueOf(1);
        } else {
            this.f604a.f463a[2] = String.valueOf(0);
        }
        q();
        g();
        Context context2 = context;
        int[][] iArr2 = {new int[]{4, 2, 3, 2, 2, 3, 3, 1, 0, 3, 3, 2, 2, 1}, new int[]{2, 4, 3, 2, 2, 3, 3, 1, 3, 3, 3, 2, 2, 0}, new int[]{3, 3, 4, 2, 2, 3, 3, 1, 3, 3, 3, 2, 0, 1}, new int[]{2, 2, 2, 4, 2, 1, 1, 2, 2, 2, 2, 0, 1, 2}, new int[]{2, 2, 2, 2, 4, 2, 1, 2, 2, 0, 2, 2, 2, 2}, new int[]{3, 3, 3, 1, 2, 4, 0, 2, 3, 3, 3, 1, 2, 1}, new int[]{3, 2, 3, 1, 1, 0, 4, 2, 3, 3, 3, 2, 2, 2}, new int[]{1, 3, 1, 2, 2, 2, 2, 4, 1, 1, 0, 2, 2, 3}, new int[]{0, 3, 3, 2, 2, 3, 3, 1, 4, 3, 3, 2, 2, 3}, new int[]{3, 3, 3, 2, 0, 3, 3, 1, 3, 4, 3, 2, 2, 1}, new int[]{3, 3, 3, 2, 2, 3, 3, 0, 3, 3, 4, 2, 2, 1}, new int[]{2, 2, 2, 0, 2, 1, 2, 2, 2, 2, 2, 4, 2, 2}, new int[]{2, 2, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 4, 2}, new int[]{1, 0, 1, 1, 2, 2, 2, 3, 1, 1, 1, 2, 2, 4}};
        int i4 = this.f609f;
        int[][] iArr3 = this.f611i;
        int i5 = iArr3[i4][3];
        int i6 = iArr3[this.f610h][3];
        String[] strArr3 = new String[3];
        this.f604a.f466d = strArr3;
        strArr3[0] = context2.getResources().getStringArray(R.array.yoni)[i6];
        this.f604a.f466d[1] = context2.getResources().getStringArray(R.array.yoni)[i5];
        this.f604a.f466d[2] = String.valueOf(iArr2[i5][i6]);
        if (!o() || !q()) {
            int i7 = iArr2[i5][i6];
        }
        i();
        h();
        o();
        int i8 = iArr3[this.f609f][5];
        int i9 = iArr3[this.f610h][5];
        String[] strArr4 = new String[3];
        this.f604a.f469h = strArr4;
        strArr4[0] = context2.getResources().getStringArray(R.array.nadi)[i9];
        this.f604a.f469h[1] = context2.getResources().getStringArray(R.array.nadi)[i8];
        if (i8 != i9) {
            this.f604a.f469h[2] = String.valueOf(8);
        } else {
            int i10 = this.f608e;
            int i11 = this.g;
            if (i10 == i11 && this.f609f != this.f610h) {
                this.f604a.f469h[2] = String.valueOf(8);
            } else if (i10 != i11 && this.f609f == this.f610h) {
                this.f604a.f469h[2] = String.valueOf(8);
            } else if (!g() || !h() || !l() || !i()) {
                int i12 = this.f609f;
                int i13 = this.f610h;
                if (i12 == i13 || !(i12 == 4 || i12 == 7 || i12 == 10 || i12 == 13 || i12 == 16 || i12 == 19 || i12 == 22)) {
                    i2 = 1;
                } else {
                    i2 = 1;
                    if (i9 == 1) {
                        this.f604a.f469h[2] = String.valueOf(8);
                    }
                }
                if (i12 != i13 && i12 == i2 && i13 != 25 && i9 == i2) {
                    this.f604a.f469h[2] = String.valueOf(8);
                } else if (i12 == i13 || i12 != 25 || i13 == 1 || i9 != 1) {
                    this.f604a.f469h[2] = String.valueOf(0);
                } else {
                    this.f604a.f469h[2] = String.valueOf(8);
                }
            } else {
                this.f604a.f469h[2] = String.valueOf(0);
            }
        }
        p();
        l();
        String[] strArr5 = new String[3];
        this.f604a.f470i = strArr5;
        strArr5[0] = context2.getResources().getStringArray(R.array.rajju)[iArr3[this.f610h][9]];
        this.f604a.f470i[1] = context2.getResources().getStringArray(R.array.rajju)[iArr3[this.f609f][9]];
        this.f604a.f470i[2] = context2.getResources().getString(R.string.absent);
        if (iArr3[this.f609f][9] != iArr3[this.f610h][9]) {
            String[] strArr6 = this.f604a.f470i;
            String string = context2.getResources().getString(R.string.present);
            strArr6[2] = string;
            strArr6[2] = string;
        } else {
            this.f604a.f470i[2] = context2.getResources().getString(R.string.absent);
        }
        r();
        k(d2, d3);
        return this.f604a;
    }

    public final void k(double d2, double d3) {
        I i2;
        int i3;
        m mVar = this.f605b;
        int[][] iArr = {new int[]{0, 1, 0, 1, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 1, 1, 0, 0, 0}, new int[]{0, 1, 1, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0}, new int[]{0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 1, 1, 0, 0}, new int[]{0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1}, new int[]{0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1}, new int[]{0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{1, 0, 1, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 1, 0, 1, 0, 0, 1, 1, 1, 1, 0}, new int[]{1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 1, 1, 0, 0, 0, 0, 0, 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 0, 1}, new int[]{0, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0}, new int[]{0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0}, new int[]{0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 0, 1, 0, 1, 1, 1, 0, 0, 1, 1, 0, 0, 1}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}, new int[]{0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 0}, new int[]{1, 0, 1, 0, 0, 0, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0}, new int[]{1, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 0}, new int[]{1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1}, new int[]{0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 0, 1}, new int[]{0, 0, 1, 1, 1, 0, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{1, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0}, new int[]{1, 0, 0, 0, 0, 1, 1, 1, 1, 1, 0, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0}, new int[]{0, 0, 1, 1, 1, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 1, 1, 0, 0}, new int[]{0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0}, new int[]{0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0}, new int[]{1, 1, 0, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0}, new int[]{1, 1, 0, 0, 0, 1, 1, 0, 1, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 1, 1}, new int[]{1, 1, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, new int[]{1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 0, 1, 1, 0, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1}, new int[]{0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, new int[]{0, 0, 0, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 0, 1, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}};
        mVar.getClass();
        int e02 = m.e0(d2);
        int g02 = ((((e02 * 4) + m.g0(d2)) / 9) - (e02 / 9)) + e02;
        mVar.getClass();
        int e03 = m.e0(d3);
        int g03 = ((((4 * e03) + m.g0(d3)) / 9) - (e03 / 9)) + e03;
        if (this.f609f == this.f610h) {
            mVar.getClass();
            if (m.g0(d2) <= m.g0(d3)) {
                i2 = this.f604a;
                i3 = 1;
                i2.f474m = i3;
            }
        }
        i2 = this.f604a;
        i3 = iArr[g02][g03];
        i2.f474m = i3;
    }

    public final boolean l() {
        int i2 = this.f610h - this.f609f;
        this.f605b.getClass();
        int J02 = m.J0(i2, 27);
        Context context = this.f607d;
        if (J02 == 3 || J02 == 6 || J02 == 9 || J02 == 12 || J02 == 15 || J02 == 18 || J02 == 21 || J02 == 24 || (o() && i())) {
            this.f604a.f472k = context.getResources().getString(R.string.present);
            return true;
        }
        this.f604a.f472k = context.getResources().getString(R.string.absent);
        return false;
    }

    public final boolean o() {
        int i2 = this.g - this.f608e;
        this.f605b.getClass();
        m.J0(i2, 12);
        String[] strArr = new String[3];
        this.f604a.g = strArr;
        Context context = this.f607d;
        strArr[0] = context.getResources().getStringArray(R.array.sign)[this.g];
        this.f604a.g[1] = context.getResources().getStringArray(R.array.sign)[this.f608e];
        int[][] iArr = {new int[]{7, 0, 0, 7, 7, 7, 7, 7, 7, 0, 0, 7}, new int[]{7, 7, 7, 0, 0, 7, 7, 7, 0, 7, 7, 0}, new int[]{0, 7, 7, 0, 7, 7, 7, 7, 0, 7, 0, 0}, new int[]{7, 0, 7, 7, 7, 0, 0, 7, 7, 0, 0, 0}, new int[]{7, 0, 7, 7, 7, 0, 0, 7, 7, 7, 0, 7}, new int[]{0, 7, 7, 0, 7, 7, 7, 0, 0, 0, 7, 0}, new int[]{7, 7, 7, 0, 0, 7, 7, 0, 0, 7, 7, 7}, new int[]{7, 7, 0, 7, 7, 0, 7, 7, 7, 0, 0, 7}, new int[]{7, 7, 0, 7, 7, 0, 0, 7, 7, 0, 7, 7}, new int[]{0, 7, 7, 0, 0, 0, 7, 0, 7, 7, 7, 7}, new int[]{0, 7, 0, 7, 0, 7, 7, 0, 7, 7, 7, 0}, new int[]{7, 0, 0, 0, 7, 0, 0, 7, 7, 7, 7, 7}};
        if (r()) {
            this.f604a.g[2] = String.valueOf(0);
            return false;
        }
        this.f604a.g[2] = String.valueOf(iArr[this.f608e][this.g]);
        if (!i() || iArr[this.f608e][this.g] == 0) {
            return false;
        }
        return true;
    }

    public final boolean p() {
        I i2;
        String str;
        int i3 = this.f610h - this.f609f;
        this.f605b.getClass();
        int J02 = m.J0(i3, 27);
        Context context = this.f607d;
        if (J02 >= 18) {
            i2 = this.f604a;
            str = context.getResources().getStringArray(R.array.sthridheerga)[2];
        } else if (J02 >= 9) {
            i2 = this.f604a;
            str = context.getResources().getStringArray(R.array.sthridheerga)[1];
        } else if (!o() || !i()) {
            this.f604a.f471j = context.getResources().getStringArray(R.array.sthridheerga)[0];
            return false;
        } else {
            i2 = this.f604a;
            str = context.getResources().getStringArray(R.array.sthridheerga)[0];
        }
        i2.f471j = str;
        return true;
    }

    public final boolean q() {
        int[][] iArr = {new int[]{2, 0, 0, 0, 1, 0, 0, 1, 0, 2, 2, 0}, new int[]{0, 2, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0}, new int[]{0, 0, 2, 0, 0, 2, 0, 0, 0, 0, 0, 0}, new int[]{0, 2, 0, 2, 0, 0, 0, 2, 1, 0, 0, 0}, new int[]{2, 0, 0, 0, 2, 0, 1, 0, 0, 0, 0, 0}, new int[]{0, 0, 2, 0, 0, 2, 2, 0, 0, 0, 0, 1}, new int[]{0, 2, 0, 0, 2, 1, 2, 0, 0, 1, 0, 0}, new int[]{2, 0, 0, 2, 0, 0, 0, 2, 0, 0, 0, 0}, new int[]{0, 0, 0, 2, 0, 0, 0, 0, 2, 0, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 2, 0, 0, 2, 1, 2}, new int[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0}, new int[]{0, 0, 0, 0, 0, 2, 0, 0, 2, 1, 0, 2}};
        String[] strArr = new String[3];
        this.f604a.f464b = strArr;
        Context context = this.f607d;
        strArr[0] = context.getResources().getStringArray(R.array.sign)[this.g];
        String[] strArr2 = this.f604a.f464b;
        String[] stringArray = context.getResources().getStringArray(R.array.sign);
        int i2 = this.f608e;
        strArr2[1] = stringArray[i2];
        this.f604a.f464b[2] = String.valueOf(iArr[i2][this.g]);
        if (iArr[this.f608e][this.g] != 0) {
            return true;
        }
        return false;
    }

    public final boolean r() {
        int i2 = this.f609f;
        int[][] iArr = this.f611i;
        int i3 = iArr[i2][8];
        Context context = this.f607d;
        if ((i3 == -1 && iArr[this.f610h][8] == -1) || i3 == this.f610h) {
            this.f604a.f473l = context.getResources().getString(R.string.present);
            return true;
        }
        this.f604a.f473l = context.getResources().getString(R.string.absent);
        return false;
    }

    public final int s(double[] dArr, double[] dArr2) {
        m mVar;
        int[] m2 = m(dArr);
        int[] m3 = m(dArr2);
        Objects.requireNonNull(this.f606c);
        int i2 = m2[9];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            mVar = this.f605b;
            if (i3 >= 9) {
                break;
            }
            if (m3[i3] == a.j(i2, 5, mVar, 12) || m3[i3] == m.J0(i2 + 7, 12) || m3[i3] == m.J0(i2 + 11, 12)) {
                i4++;
            }
            i3++;
        }
        int i5 = m3[9];
        for (int i6 = 0; i6 < 9; i6++) {
            if (m2[i6] == a.j(i5, 5, mVar, 12) || m2[i6] == m.J0(i5 + 7, 12) || m2[i6] == m.J0(i5 + 11, 12)) {
                i4++;
            }
        }
        return i4;
    }
}
