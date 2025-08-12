package H0;

import C0.m;
import C0.s;
import android.content.Context;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import java.util.Objects;
import s.f;

/* renamed from: H0.g0  reason: case insensitive filesystem */
public final class C0019g0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f854a;

    /* renamed from: b  reason: collision with root package name */
    public final m f855b;

    /* renamed from: c  reason: collision with root package name */
    public final C0003b f856c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f857d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f858e = false;

    /* renamed from: f  reason: collision with root package name */
    public int f859f = -1;
    public double g;

    public C0019g0(Context context) {
        this.f854a = context;
        this.f855b = new m(context);
        this.f856c = new C0003b(context);
    }

    public static String a(String str, String str2) {
        if (str.isEmpty()) {
            return str2;
        }
        return a.h(str, " ", str2);
    }

    public static String c(int i2, String str, int i3, double d2, double[] dArr, double d3) {
        String sb;
        StringBuilder sb2;
        String str2;
        StringBuilder sb3;
        String str3;
        if (str.isEmpty()) {
            return String.valueOf(i3);
        }
        int i4 = 0;
        String str4 = "";
        if (i2 < 6) {
            String[] split = str.trim().split(" ");
            boolean z2 = false;
            while (i4 < split.length) {
                int parseInt = Integer.parseInt(split[i4]);
                if (parseInt == 10 && d3 > d2 && !z2) {
                    sb3 = new StringBuilder();
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(i3);
                    sb3.append(" ");
                    str3 = split[i4];
                } else if (parseInt == 10 || dArr[parseInt] <= d2 || z2) {
                    StringBuilder c3 = f.c(str4, " ");
                    c3.append(split[i4]);
                    str4 = c3.toString();
                    i4++;
                } else {
                    sb3 = new StringBuilder();
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(i3);
                    sb3.append(" ");
                    str3 = split[i4];
                }
                sb3.append(str3);
                str4 = sb3.toString();
                z2 = true;
                i4++;
            }
            if (z2) {
                return str4;
            }
            return str4 + " " + i3;
        }
        String[] split2 = str.trim().split(" ");
        boolean z3 = false;
        while (i4 < split2.length) {
            int parseInt2 = Integer.parseInt(split2[i4]);
            if (parseInt2 == 10 && d3 < d2 && !z3) {
                sb2 = new StringBuilder();
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(i3);
                sb2.append(" ");
                str2 = split2[i4];
            } else if (parseInt2 == 10 || dArr[parseInt2] >= d2 || z3) {
                StringBuilder c4 = f.c(str4, " ");
                c4.append(split2[i4]);
                sb = c4.toString();
                i4++;
            } else {
                sb2 = new StringBuilder();
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(i3);
                sb2.append(" ");
                str2 = split2[i4];
            }
            sb2.append(str2);
            sb = sb2.toString();
            z3 = true;
            i4++;
        }
        if (z3) {
            return str4;
        }
        return str4 + " " + i3;
    }

    public static String[] d(int[] iArr) {
        String[] strArr = {"", "", "", "", "", "", "", "", "", "", "", ""};
        for (int i2 = 0; i2 < 12; i2++) {
            strArr[i2] = String.valueOf(iArr[i2]);
        }
        return strArr;
    }

    public final String b(String str, String str2, int i2, String str3, double[] dArr, double d2) {
        if (str2.isEmpty()) {
            return str3;
        }
        if (!str3.equals(this.f854a.getResources().getString(R.string.mandi))) {
            d2 = dArr[i2];
        }
        String[] split = str2.split(" ");
        String[] split2 = str.split(" ");
        String str4 = "";
        boolean z2 = false;
        for (int i3 = 0; i3 < split.length; i3++) {
            if (dArr[Integer.parseInt(split2[i3])] <= d2 || z2) {
                StringBuilder c3 = f.c(str4, " ");
                c3.append(split[i3]);
                str4 = c3.toString();
            } else {
                str4 = str4 + " " + str3 + " " + split[i3];
                z2 = true;
            }
        }
        if (!z2) {
            return a.h(str4, " ", str3);
        }
        return str4;
    }

    /* JADX WARNING: Removed duplicated region for block: B:188:0x04eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String[] e(boolean[] r45, boolean[] r46, double r47, double[] r49, double[] r50) {
        /*
            r44 = this;
            r7 = r44
            r4 = r47
            r6 = 12
            java.lang.String[] r3 = new java.lang.String[r6]
            r2 = 0
            java.lang.String r1 = ""
            r3[r2] = r1
            r16 = 1
            r3[r16] = r1
            r0 = 2
            r3[r0] = r1
            r17 = 3
            r3[r17] = r1
            r18 = 4
            r3[r18] = r1
            r19 = 5
            r3[r19] = r1
            r14 = 6
            r3[r14] = r1
            r15 = 7
            r3[r15] = r1
            r20 = 8
            r3[r20] = r1
            r13 = 9
            r3[r13] = r1
            r11 = 10
            r3[r11] = r1
            r21 = 11
            r3[r21] = r1
            C0.s r12 = new C0.s
            android.content.Context r10 = r7.f854a
            r12.<init>((android.content.Context) r10)
            r8 = r50
            double[] r22 = r12.A(r8, r2)
            r9 = r2
        L_0x0044:
            r23 = 4629137466983448576(0x403e000000000000, double:30.0)
            if (r9 >= r13) goto L_0x00b7
            android.content.res.Resources r8 = r10.getResources()
            r11 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r8 = r8.getStringArray(r11)
            r8 = r8[r9]
            r26 = r22[r9]
            double r13 = r26 / r23
            int r14 = (int) r13
            if (r9 >= r0) goto L_0x0079
            r11 = r3[r14]
            r8 = r14
            r13 = r9
            r9 = r11
            r11 = r10
            r10 = r13
            r31 = r11
            r0 = r12
            r11 = r26
            r6 = r13
            r29 = 9
            r13 = r22
            r23 = r14
            r2 = r15
            r14 = r47
            java.lang.String r8 = c(r8, r9, r10, r11, r13, r14)
            r3[r23] = r8
            goto L_0x00a7
        L_0x0079:
            r6 = r9
            r31 = r10
            r0 = r12
            r23 = r14
            r2 = r15
            r29 = 9
            if (r6 >= r2) goto L_0x0096
            r9 = r3[r23]
            r8 = r23
            r10 = r6
            r11 = r26
            r13 = r22
            r14 = r47
            java.lang.String r8 = c(r8, r9, r10, r11, r13, r14)
            r3[r23] = r8
            goto L_0x00a7
        L_0x0096:
            r9 = r3[r23]
            r8 = r23
            r10 = r6
            r11 = r26
            r13 = r22
            r14 = r47
            java.lang.String r8 = c(r8, r9, r10, r11, r13, r14)
            r3[r23] = r8
        L_0x00a7:
            int r9 = r6 + 1
            r12 = r0
            r15 = r2
            r13 = r29
            r10 = r31
            r0 = 2
            r2 = 0
            r6 = 12
            r11 = 10
            r14 = 6
            goto L_0x0044
        L_0x00b7:
            r6 = r2
            r31 = r10
            r0 = r12
            r29 = r13
            r2 = r15
            double r8 = r0.z(r4, r6)
            double r8 = r8 / r23
            int r6 = (int) r8
            r9 = r3[r6]
            r10 = 10
            r8 = r6
            r11 = r47
            r13 = r22
            r14 = r47
            java.lang.String r8 = c(r8, r9, r10, r11, r13, r14)
            r3[r6] = r8
            r6 = r49
            r8 = 0
            double[] r9 = r0.A(r6, r8)
            r0 = 0
        L_0x00de:
            java.lang.String r8 = " "
            java.lang.String r10 = "b"
            r6 = 12
            if (r0 >= r6) goto L_0x02b9
            r11 = r9[r0]
            double r11 = r11 / r23
            int r6 = (int) r11
            r11 = r3[r6]
            java.lang.String r12 = A.a.n(r0, r10)
            r13 = r9[r0]
            boolean r15 = r11.isEmpty()
            if (r15 == 0) goto L_0x00ff
            r27 = r0
            r34 = r1
            goto L_0x02ae
        L_0x00ff:
            r15 = 6
            if (r6 >= r15) goto L_0x01d7
            java.lang.String r11 = r11.trim()
            java.lang.String[] r11 = r11.split(r8)
            r15 = r1
            r34 = r15
            r2 = 0
            r27 = 0
        L_0x0110:
            int r1 = r11.length
            if (r2 >= r1) goto L_0x01ca
            r1 = r11[r2]     // Catch:{ NumberFormatException -> 0x0180 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x0180 }
            int r1 = r1.intValue()     // Catch:{ NumberFormatException -> 0x0180 }
            r7 = 10
            if (r1 != r7) goto L_0x0149
            int r7 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r7 <= 0) goto L_0x0147
            if (r27 != 0) goto L_0x0147
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0144 }
            r1.<init>()     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r15)     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r8)     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r12)     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r8)     // Catch:{ NumberFormatException -> 0x0144 }
            r7 = r11[r2]     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r7)     // Catch:{ NumberFormatException -> 0x0144 }
        L_0x013d:
            java.lang.String r1 = r1.toString()     // Catch:{ NumberFormatException -> 0x0144 }
            r27 = r16
            goto L_0x017e
        L_0x0144:
            r27 = r16
            goto L_0x0180
        L_0x0147:
            r7 = 10
        L_0x0149:
            if (r1 == r7) goto L_0x016a
            r35 = r22[r1]     // Catch:{ NumberFormatException -> 0x0180 }
            int r1 = (r35 > r13 ? 1 : (r35 == r13 ? 0 : -1))
            if (r1 <= 0) goto L_0x016a
            if (r27 != 0) goto L_0x016a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0144 }
            r1.<init>()     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r15)     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r8)     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r12)     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r8)     // Catch:{ NumberFormatException -> 0x0144 }
            r7 = r11[r2]     // Catch:{ NumberFormatException -> 0x0144 }
            r1.append(r7)     // Catch:{ NumberFormatException -> 0x0144 }
            goto L_0x013d
        L_0x016a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0180 }
            r1.<init>()     // Catch:{ NumberFormatException -> 0x0180 }
            r1.append(r15)     // Catch:{ NumberFormatException -> 0x0180 }
            r1.append(r8)     // Catch:{ NumberFormatException -> 0x0180 }
            r7 = r11[r2]     // Catch:{ NumberFormatException -> 0x0180 }
            r1.append(r7)     // Catch:{ NumberFormatException -> 0x0180 }
            java.lang.String r1 = r1.toString()     // Catch:{ NumberFormatException -> 0x0180 }
        L_0x017e:
            r15 = r1
            goto L_0x01c4
        L_0x0180:
            r1 = r11[r2]
            java.lang.String[] r1 = r1.split(r10)
            r1 = r1[r16]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r1 = r1.intValue()
            r35 = r9[r1]
            int r1 = (r35 > r13 ? 1 : (r35 == r13 ? 0 : -1))
            if (r1 <= 0) goto L_0x01b6
            if (r27 != 0) goto L_0x01b6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r15)
            r1.append(r8)
            r1.append(r12)
            r1.append(r8)
            r7 = r11[r2]
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r15 = r1
            r27 = r16
            goto L_0x01c4
        L_0x01b6:
            java.lang.StringBuilder r1 = s.f.c(r15, r8)
            r7 = r11[r2]
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            goto L_0x017e
        L_0x01c4:
            int r2 = r2 + 1
            r7 = r44
            goto L_0x0110
        L_0x01ca:
            if (r27 != 0) goto L_0x01d2
            java.lang.String r1 = com.google.common.math.a.h(r15, r8, r12)
            r12 = r1
            goto L_0x01d3
        L_0x01d2:
            r12 = r15
        L_0x01d3:
            r27 = r0
            goto L_0x02ae
        L_0x01d7:
            r34 = r1
            java.lang.String r1 = r11.trim()
            java.lang.String[] r1 = r1.split(r8)
            r11 = r34
            r2 = 0
            r7 = 0
        L_0x01e5:
            int r15 = r1.length
            if (r2 >= r15) goto L_0x02a3
            r15 = r1[r2]     // Catch:{ NumberFormatException -> 0x0257 }
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ NumberFormatException -> 0x0257 }
            int r15 = r15.intValue()     // Catch:{ NumberFormatException -> 0x0257 }
            r27 = r0
            r0 = 10
            if (r15 != r0) goto L_0x0220
            int r0 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x021e
            if (r7 != 0) goto L_0x021e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x021b }
            r0.<init>()     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r11)     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r8)     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r12)     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r8)     // Catch:{ NumberFormatException -> 0x021b }
            r7 = r1[r2]     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r7)     // Catch:{ NumberFormatException -> 0x021b }
        L_0x0214:
            java.lang.String r0 = r0.toString()     // Catch:{ NumberFormatException -> 0x021b }
            r7 = r16
            goto L_0x0255
        L_0x021b:
            r7 = r16
            goto L_0x0259
        L_0x021e:
            r0 = 10
        L_0x0220:
            if (r15 == r0) goto L_0x0241
            r35 = r22[r15]     // Catch:{ NumberFormatException -> 0x0259 }
            int r0 = (r35 > r13 ? 1 : (r35 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x0241
            if (r7 != 0) goto L_0x0241
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x021b }
            r0.<init>()     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r11)     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r8)     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r12)     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r8)     // Catch:{ NumberFormatException -> 0x021b }
            r7 = r1[r2]     // Catch:{ NumberFormatException -> 0x021b }
            r0.append(r7)     // Catch:{ NumberFormatException -> 0x021b }
            goto L_0x0214
        L_0x0241:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0259 }
            r0.<init>()     // Catch:{ NumberFormatException -> 0x0259 }
            r0.append(r11)     // Catch:{ NumberFormatException -> 0x0259 }
            r0.append(r8)     // Catch:{ NumberFormatException -> 0x0259 }
            r15 = r1[r2]     // Catch:{ NumberFormatException -> 0x0259 }
            r0.append(r15)     // Catch:{ NumberFormatException -> 0x0259 }
            java.lang.String r0 = r0.toString()     // Catch:{ NumberFormatException -> 0x0259 }
        L_0x0255:
            r11 = r0
            goto L_0x029d
        L_0x0257:
            r27 = r0
        L_0x0259:
            r0 = r1[r2]
            java.lang.String[] r0 = r0.split(r10)
            r0 = r0[r16]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = r0.intValue()
            r35 = r9[r0]
            int r0 = (r35 > r13 ? 1 : (r35 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x028f
            if (r7 != 0) goto L_0x028f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r11)
            r0.append(r8)
            r0.append(r12)
            r0.append(r8)
            r7 = r1[r2]
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            r11 = r0
            r7 = r16
            goto L_0x029d
        L_0x028f:
            java.lang.StringBuilder r0 = s.f.c(r11, r8)
            r11 = r1[r2]
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            goto L_0x0255
        L_0x029d:
            int r2 = r2 + 1
            r0 = r27
            goto L_0x01e5
        L_0x02a3:
            r27 = r0
            if (r7 != 0) goto L_0x02ad
            java.lang.String r0 = com.google.common.math.a.h(r11, r8, r12)
            r12 = r0
            goto L_0x02ae
        L_0x02ad:
            r12 = r11
        L_0x02ae:
            r3[r6] = r12
            int r0 = r27 + 1
            r2 = 7
            r7 = r44
            r1 = r34
            goto L_0x00de
        L_0x02b9:
            r34 = r1
            H0.b r11 = r7.f856c
            r0 = 12
            java.lang.String[] r12 = new java.lang.String[r0]
            r0 = 0
            r12[r0] = r34
            r12[r16] = r34
            r0 = 2
            r12[r0] = r34
            r12[r17] = r34
            r12[r18] = r34
            r12[r19] = r34
            r1 = 6
            r12[r1] = r34
            r2 = 7
            r12[r2] = r34
            r12[r20] = r34
            r12[r29] = r34
            r1 = 10
            r12[r1] = r34
            r12[r21] = r34
            H0.O1 r13 = new H0.O1
            r14 = r31
            r13.<init>(r14)
            java.lang.String r1 = "+"
            java.lang.String r6 = "#"
            java.lang.String r15 = "="
            r2 = r34
            java.lang.String[] r15 = new java.lang.String[]{r1, r6, r15, r2}
            r17 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r1 = 12
            r6 = 0
        L_0x02f7:
            if (r6 >= r1) goto L_0x0546
            r19 = r3[r6]
            java.lang.String r0 = r19.trim()
            java.lang.String[] r0 = r0.split(r8)
            r19 = r3
            int r3 = r0.length
            r34 = r2
            r20 = r12
            r12 = r34
            r2 = 0
        L_0x030d:
            if (r2 >= r3) goto L_0x0522
            r21 = r3
            r3 = r0[r2]
            boolean r23 = r3.isEmpty()
            if (r23 == 0) goto L_0x032f
            r30 = r0
            r25 = r1
            r26 = r2
            r31 = r6
            r32 = r34
            r23 = 0
            r29 = 10
            r33 = 2
            r35 = 7
            r34 = r11
            goto L_0x0510
        L_0x032f:
            int r1 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x04d6 }
            r49 = r0
            r0 = 10
            if (r1 != r0) goto L_0x0375
            boolean r0 = r7.f857d     // Catch:{ NumberFormatException -> 0x036d }
            if (r0 == 0) goto L_0x033f
            r17 = r4
        L_0x033f:
            android.content.res.Resources r0 = r14.getResources()     // Catch:{ NumberFormatException -> 0x036d }
            r23 = r2
            r2 = 2131886478(0x7f12018e, float:1.9407536E38)
            java.lang.String r0 = r0.getString(r2)     // Catch:{ NumberFormatException -> 0x0356 }
            r27 = r17
            r24 = r34
            r2 = 0
        L_0x0351:
            r17 = r0
            r0 = 10
            goto L_0x039f
        L_0x0356:
            r30 = r49
            r0 = r3
            r31 = r6
            r26 = r23
        L_0x035d:
            r32 = r34
            r23 = 0
            r25 = 12
            r29 = 10
            r33 = 2
            r35 = 7
            r34 = r11
            goto L_0x04dd
        L_0x036d:
            r30 = r49
            r26 = r2
            r0 = r3
            r31 = r6
            goto L_0x035d
        L_0x0375:
            r23 = r2
            boolean r0 = r7.f857d     // Catch:{ NumberFormatException -> 0x04c3 }
            if (r0 == 0) goto L_0x037d
            r17 = r22[r1]     // Catch:{ NumberFormatException -> 0x0356 }
        L_0x037d:
            android.content.res.Resources r0 = r14.getResources()     // Catch:{ NumberFormatException -> 0x04c3 }
            r2 = 2130903153(0x7f030071, float:1.7413116E38)
            java.lang.String[] r0 = r0.getStringArray(r2)     // Catch:{ NumberFormatException -> 0x04c3 }
            r0 = r0[r1]     // Catch:{ NumberFormatException -> 0x04c3 }
            java.util.Objects.requireNonNull(r11)     // Catch:{ NumberFormatException -> 0x04c3 }
            r37 = r22[r16]     // Catch:{ NumberFormatException -> 0x04c3 }
            r2 = 0
            r39 = r22[r2]     // Catch:{ NumberFormatException -> 0x04ad }
            r35 = r13
            r36 = r6
            int r24 = r35.b(r36, r37, r39)     // Catch:{ NumberFormatException -> 0x04ad }
            r24 = r15[r24]     // Catch:{ NumberFormatException -> 0x04ad }
            r27 = r17
            goto L_0x0351
        L_0x039f:
            if (r1 != r0) goto L_0x0407
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x03f3 }
            r1.<init>()     // Catch:{ NumberFormatException -> 0x03f3 }
            r1.append(r12)     // Catch:{ NumberFormatException -> 0x03f3 }
            r18 = 0
            r24 = 0
            r25 = 0
            r30 = r49
            r29 = r0
            r0 = r44
            r41 = r1
            r32 = r34
            r31 = 12
            r1 = r17
            r26 = r23
            r23 = r2
            r2 = r24
            r42 = r3
            r3 = r25
            r4 = r27
            r25 = r31
            r31 = r6
            r6 = r18
            java.lang.String r0 = r0.i(r1, r2, r3, r4, r6)     // Catch:{ NumberFormatException -> 0x03e7 }
            r1 = r41
            r1.append(r0)     // Catch:{ NumberFormatException -> 0x03e7 }
            r1.append(r8)     // Catch:{ NumberFormatException -> 0x03e7 }
            java.lang.String r0 = r1.toString()     // Catch:{ NumberFormatException -> 0x03e7 }
            r34 = r11
            r33 = 2
        L_0x03e3:
            r35 = 7
            goto L_0x04a8
        L_0x03e7:
            r34 = r11
            r17 = r27
            r0 = r42
        L_0x03ed:
            r33 = 2
        L_0x03ef:
            r35 = 7
            goto L_0x04dd
        L_0x03f3:
            r30 = r49
            r29 = r0
            r31 = r6
            r26 = r23
            r32 = r34
            r25 = 12
            r23 = r2
            r0 = r3
            r34 = r11
            r17 = r27
            goto L_0x03ed
        L_0x0407:
            r30 = r49
            r29 = r0
            r42 = r3
            r31 = r6
            r26 = r23
            r32 = r34
            r6 = 2
            r25 = 12
            r23 = r2
            if (r1 >= r6) goto L_0x044e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x044b }
            r4.<init>()     // Catch:{ NumberFormatException -> 0x044b }
            r4.append(r12)     // Catch:{ NumberFormatException -> 0x044b }
            boolean r3 = r46[r1]     // Catch:{ NumberFormatException -> 0x044b }
            r2 = 0
            r0 = r44
            r1 = r17
            r43 = r4
            r4 = r27
            r33 = r6
            r6 = r24
            java.lang.String r0 = r0.i(r1, r2, r3, r4, r6)     // Catch:{ NumberFormatException -> 0x0444 }
            r1 = r43
            r1.append(r0)     // Catch:{ NumberFormatException -> 0x0444 }
            r1.append(r8)     // Catch:{ NumberFormatException -> 0x0444 }
            java.lang.String r0 = r1.toString()     // Catch:{ NumberFormatException -> 0x0444 }
            r34 = r11
            goto L_0x03e3
        L_0x0444:
            r34 = r11
            r17 = r27
            r0 = r42
            goto L_0x03ef
        L_0x044b:
            r33 = r6
            goto L_0x0444
        L_0x044e:
            r33 = r6
            r6 = 7
            if (r1 >= r6) goto L_0x0486
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0481 }
            r4.<init>()     // Catch:{ NumberFormatException -> 0x0481 }
            r4.append(r12)     // Catch:{ NumberFormatException -> 0x0481 }
            boolean r2 = r45[r1]     // Catch:{ NumberFormatException -> 0x0481 }
            boolean r3 = r46[r1]     // Catch:{ NumberFormatException -> 0x0481 }
            r0 = r44
            r1 = r17
            r34 = r11
            r11 = r4
            r4 = r27
            r35 = r6
            r6 = r24
            java.lang.String r0 = r0.i(r1, r2, r3, r4, r6)     // Catch:{ NumberFormatException -> 0x047b }
            r11.append(r0)     // Catch:{ NumberFormatException -> 0x047b }
            r11.append(r8)     // Catch:{ NumberFormatException -> 0x047b }
        L_0x0476:
            java.lang.String r0 = r11.toString()     // Catch:{ NumberFormatException -> 0x047b }
            goto L_0x04a8
        L_0x047b:
            r17 = r27
            r0 = r42
            goto L_0x04dd
        L_0x0481:
            r35 = r6
            r34 = r11
            goto L_0x047b
        L_0x0486:
            r35 = r6
            r34 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x047b }
            r11.<init>()     // Catch:{ NumberFormatException -> 0x047b }
            r11.append(r12)     // Catch:{ NumberFormatException -> 0x047b }
            boolean r2 = r45[r1]     // Catch:{ NumberFormatException -> 0x047b }
            r3 = 0
            r0 = r44
            r1 = r17
            r4 = r27
            r6 = r24
            java.lang.String r0 = r0.i(r1, r2, r3, r4, r6)     // Catch:{ NumberFormatException -> 0x047b }
            r11.append(r0)     // Catch:{ NumberFormatException -> 0x047b }
            r11.append(r8)     // Catch:{ NumberFormatException -> 0x047b }
            goto L_0x0476
        L_0x04a8:
            r12 = r0
            r17 = r27
            goto L_0x0510
        L_0x04ad:
            r30 = r49
            r31 = r6
            r26 = r23
            r32 = r34
            r25 = 12
            r29 = 10
            r33 = 2
            r35 = 7
            r23 = r2
        L_0x04bf:
            r34 = r11
            r0 = r3
            goto L_0x04dd
        L_0x04c3:
            r30 = r49
            r31 = r6
            r26 = r23
        L_0x04c9:
            r32 = r34
            r23 = 0
            r25 = 12
            r29 = 10
            r33 = 2
            r35 = 7
            goto L_0x04bf
        L_0x04d6:
            r30 = r0
            r26 = r2
            r31 = r6
            goto L_0x04c9
        L_0x04dd:
            java.lang.String[] r0 = r0.split(r10)
            r0 = r0[r16]
            int r0 = java.lang.Integer.parseInt(r0)
            boolean r1 = r7.f857d
            if (r1 == 0) goto L_0x04ef
            r1 = r9[r0]
            r17 = r1
        L_0x04ef:
            android.content.res.Resources r1 = r14.getResources()
            r2 = 2130903053(0x7f03000d, float:1.7412913E38)
            java.lang.String[] r1 = r1.getStringArray(r2)
            r1 = r1[r0]
            java.lang.StringBuilder r11 = s.f.b(r12)
            r2 = 0
            r6 = 0
            r3 = 0
            r0 = r44
            r4 = r17
            java.lang.String r0 = r0.i(r1, r2, r3, r4, r6)
            java.lang.String r0 = com.google.common.math.a.j(r11, r0, r8)
            r12 = r0
        L_0x0510:
            int r2 = r26 + 1
            r4 = r47
            r3 = r21
            r1 = r25
            r0 = r30
            r6 = r31
            r11 = r34
            r34 = r32
            goto L_0x030d
        L_0x0522:
            r25 = r1
            r31 = r6
            r32 = r34
            r23 = 0
            r29 = 10
            r33 = 2
            r35 = 7
            r34 = r11
            java.lang.String r0 = r12.trim()
            r20[r31] = r0
            int r6 = r31 + 1
            r4 = r47
            r3 = r19
            r12 = r20
            r2 = r32
            r0 = r33
            goto L_0x02f7
        L_0x0546:
            r20 = r12
            return r20
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0019g0.e(boolean[], boolean[], double, double[], double[]):java.lang.String[]");
    }

    public final String[] f(boolean[] zArr, boolean[] zArr2, int[] iArr, double[] dArr) {
        StringBuilder sb;
        String[] strArr = {"", "", "", "", "", "", "", "", "", "", "", ""};
        Context context = this.f854a;
        new s(context).A(dArr, 0);
        for (int i2 = 0; i2 < 9; i2++) {
            String str = context.getResources().getStringArray(R.array.planets_shortform)[i2];
            if (i2 < 7) {
                int i3 = iArr[i2];
                sb.append(strArr[i3]);
                sb.append(" ");
                sb.append(i(str, zArr[i2], zArr2[i2], -1.0d, ""));
                strArr[i3] = sb.toString();
            } else {
                sb = new StringBuilder();
                int i4 = iArr[i2];
                sb.append(strArr[i4]);
                sb.append(" ");
                sb.append(i(str, zArr[i2], false, -1.0d, ""));
                strArr[i4] = sb.toString();
            }
            int i5 = iArr[i2];
            strArr[i5] = strArr[i5].trim();
        }
        return strArr;
    }

    public final String[] g(int i2, boolean[] zArr, boolean[] zArr2, double d2, double[] dArr) {
        C0003b bVar;
        O1 o12;
        String[] strArr;
        Context context;
        int i3;
        char c3;
        s sVar;
        int i4;
        C0019g0 g0Var = this;
        int i5 = i2;
        double d3 = d2;
        char c4 = 0;
        char c5 = 1;
        int i6 = 9;
        String[] strArr2 = {"", "", "", "", "", "", "", "", "", "", "", ""};
        String[] strArr3 = {"", "", "", "", "", "", "", "", "", "", "", ""};
        String[] strArr4 = {"+", "#", "=", ""};
        Context context2 = g0Var.f854a;
        s sVar2 = new s(context2);
        double[] A2 = sVar2.A(dArr, i5);
        g0Var.f855b.getClass();
        int[] i02 = m.i0(A2);
        O1 o13 = new O1(context2);
        int i7 = 0;
        double d4 = -1.0d;
        while (true) {
            bVar = g0Var.f856c;
            if (i7 >= i6) {
                break;
            }
            String str = context2.getResources().getStringArray(R.array.planets_shortform)[i7];
            Objects.requireNonNull(bVar);
            String str2 = strArr4[o13.b(i7, A2[c5], A2[c4])];
            if (g0Var.f857d) {
                d4 = A2[i7];
            }
            if (!g0Var.f858e) {
                str2 = "";
            }
            if (i7 < 2) {
                int i8 = i02[i7];
                strArr3[i8] = a(strArr3[i8], String.valueOf(i7));
                int i9 = i02[i7];
                strArr = strArr3;
                int i10 = i7;
                o12 = o13;
                context = context2;
                sVar = sVar2;
                i3 = 9;
                c3 = 2;
                strArr2[i9] = b(strArr3[i9], strArr2[i9], i10, i(str, false, zArr2[i7], d4, str2), A2, d2);
                i4 = i10;
            } else {
                strArr = strArr3;
                i4 = i7;
                o12 = o13;
                context = context2;
                sVar = sVar2;
                c3 = 2;
                i3 = 9;
                if (i4 < 7) {
                    int i11 = i02[i4];
                    strArr[i11] = a(strArr[i11], String.valueOf(i4));
                    int i12 = i02[i4];
                    strArr2[i12] = b(strArr[i12], strArr2[i12], i4, i(str, zArr[i4], zArr2[i4], d4, str2), A2, d2);
                } else {
                    int i13 = i02[i4];
                    strArr[i13] = a(strArr[i13], String.valueOf(i4));
                    int i14 = i02[i4];
                    strArr2[i14] = b(strArr[i14], strArr2[i14], i4, i(str, zArr[i4], false, d4, str2), A2, d2);
                }
            }
            int i15 = i02[i4];
            strArr2[i15] = strArr2[i15].trim();
            i7 = i4 + 1;
            g0Var = this;
            sVar2 = sVar;
            char c6 = c3;
            i6 = i3;
            context2 = context;
            strArr3 = strArr;
            o13 = o12;
            c4 = 0;
            c5 = 1;
        }
        String[] strArr5 = strArr3;
        Context context3 = context2;
        s sVar3 = sVar2;
        if (d3 != 0.0d) {
            int z2 = (int) (sVar3.z(d3, i5) / 30.0d);
            String str3 = strArr5[z2];
            String str4 = strArr2[z2];
            Objects.requireNonNull(bVar);
            String b3 = b(str3, str4, 10, context3.getResources().getString(R.string.mandi), A2, d2);
            strArr2[z2] = b3;
            strArr2[z2] = b3.trim();
        }
        return strArr2;
    }

    public final String[] h(int i2, boolean[] zArr, boolean[] zArr2, double[] dArr) {
        StringBuilder sb;
        String[] strArr = {"", "", "", "", "", "", "", "", "", "", "", ""};
        Context context = this.f854a;
        double[] A2 = new s(context).A(dArr, i2);
        this.f855b.getClass();
        int[] i02 = m.i0(A2);
        for (int i3 = 0; i3 < 9; i3++) {
            String str = context.getResources().getStringArray(R.array.planets_shortform)[i3];
            if (i3 < 7) {
                int i4 = i02[i3];
                sb.append(strArr[i4]);
                sb.append(" ");
                sb.append(i(str, zArr[i3], zArr2[i3], -1.0d, (String) null));
                strArr[i4] = sb.toString();
            } else {
                sb = new StringBuilder();
                int i5 = i02[i3];
                sb.append(strArr[i5]);
                sb.append(" ");
                sb.append(i(str, zArr[i3], false, -1.0d, (String) null));
                strArr[i5] = sb.toString();
            }
            int i6 = i02[i3];
            strArr[i6] = strArr[i6].trim();
        }
        return strArr;
    }

    public final String i(String str, boolean z2, boolean z3, double d2, String str2) {
        StringBuilder sb = new StringBuilder();
        m mVar = this.f855b;
        mVar.getClass();
        sb.append(String.valueOf((int) m.I0(d2, 30)));
        sb.append("°");
        sb.append(String.valueOf((int) ((d2 - ((double) ((int) d2))) * 60.0d)));
        sb.append("'");
        String sb2 = sb.toString();
        if (str2 != null) {
            str = a.g(str, str2);
        }
        if (mVar.Q("YOGI") && z3) {
            str = a.g(str, "*");
        }
        if (z2) {
            str = A.a.s("(", str, ")");
        }
        if (d2 != -1.0d) {
            str = a.g(str, sb2);
        }
        return str.trim();
    }
}
