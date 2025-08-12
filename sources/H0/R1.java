package H0;

import I0.d;

public final class R1 {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f574a;

    public R1(int i2) {
        switch (i2) {
            case 1:
                this.f574a = new int[50];
                return;
            default:
                this.f574a = new int[]{190, 213, 118, 345, 275, 177, 20};
                return;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(13:1|2|(3:(2:5|(2:9|(3:49|11|48)(1:12))(1:47))|13|3)|45|(2:17|(2:18|(2:22|(2:52|24)(1:25))(1:51)))(0)|26|(1:28)(2:29|(1:31)(2:38|39))|32|33|34|35|36|37) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x007b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static double[] a(I0.r r7, java.lang.String r8, java.lang.String r9, boolean r10) {
        /*
            r0 = 2
            r1 = 0
            r2 = 1
            r3 = -1
            r4 = 0
            I0.d r4 = r7.A(r3, r8, r9, r4)     // Catch:{ Exception -> 0x0028 }
            r7 = r1
            r8 = r7
            r9 = r8
        L_0x000c:
            r3 = 3
            r5 = 10
            r6 = 13
            if (r7 >= r3) goto L_0x002a
        L_0x0013:
            char r8 = (char) r8     // Catch:{ Exception -> 0x0028 }
            byte r3 = r4.e()     // Catch:{ Exception -> 0x0028 }
            int r9 = r9 + r2
            if (r8 == r6) goto L_0x0025
            char r8 = (char) r3     // Catch:{ Exception -> 0x0028 }
            if (r8 == r5) goto L_0x0025
            r8 = 256(0x100, float:3.59E-43)
            if (r9 < r8) goto L_0x0023
            goto L_0x0025
        L_0x0023:
            r8 = r3
            goto L_0x0013
        L_0x0025:
            int r7 = r7 + r2
            r8 = r3
            goto L_0x000c
        L_0x0028:
            r7 = move-exception
            goto L_0x008a
        L_0x002a:
            if (r10 == 0) goto L_0x003f
            r7 = r1
        L_0x002d:
            char r7 = (char) r7     // Catch:{ Exception -> 0x0028 }
            byte r8 = r4.e()     // Catch:{ Exception -> 0x0028 }
            int r9 = r9 + r2
            if (r7 == r6) goto L_0x003f
            char r7 = (char) r8     // Catch:{ Exception -> 0x0028 }
            if (r7 == r5) goto L_0x003f
            r7 = 512(0x200, float:7.175E-43)
            if (r9 < r7) goto L_0x003d
            goto L_0x003f
        L_0x003d:
            r7 = r8
            goto L_0x002d
        L_0x003f:
            int r7 = r4.f()     // Catch:{ Exception -> 0x0028 }
            r8 = 6382179(0x616263, float:8.943338E-39)
            if (r7 != r8) goto L_0x004a
            r7 = r1
            goto L_0x006a
        L_0x004a:
            r8 = r7 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 24
            r9 = 65280(0xff00, float:9.1477E-41)
            r9 = r9 & r7
            int r9 = r9 << 8
            int r8 = r8 + r9
            r9 = 16711680(0xff0000, float:2.3418052E-38)
            r9 = r9 & r7
            int r9 = r9 >> 8
            int r8 = r8 + r9
            r9 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r7 = r7 & r9
            int r7 = r7 >> 24
            int r8 = r8 + r7
            long r7 = (long) r8     // Catch:{ Exception -> 0x0028 }
            r9 = 6382179(0x616263, double:3.1532154E-317)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x0082
            r7 = r0
        L_0x006a:
            r4.f()     // Catch:{ Exception -> 0x0028 }
            r4.f()     // Catch:{ Exception -> 0x0028 }
            double r8 = b(r4, r7)     // Catch:{ Exception -> 0x0028 }
            double r5 = b(r4, r7)     // Catch:{ Exception -> 0x0028 }
            r4.c()     // Catch:{ Exception -> 0x007b }
        L_0x007b:
            double[] r7 = new double[r0]     // Catch:{ Exception -> 0x0028 }
            r7[r1] = r8     // Catch:{ Exception -> 0x0028 }
            r7[r2] = r5     // Catch:{ Exception -> 0x0028 }
            return r7
        L_0x0082:
            I0.t r7 = new I0.t     // Catch:{ Exception -> 0x0028 }
            java.lang.String r8 = "File is damaged: byte ordering info not correct."
            r7.<init>(r8)     // Catch:{ Exception -> 0x0028 }
            throw r7     // Catch:{ Exception -> 0x0028 }
        L_0x008a:
            r4.c()     // Catch:{ Exception -> 0x008d }
        L_0x008d:
            I0.t r8 = new I0.t
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.R1.a(I0.r, java.lang.String, java.lang.String, boolean):double[]");
    }

    public static double b(d dVar, int i2) {
        double d2;
        if (dVar.f1257d != null) {
            d2 = dVar.f1258f.getDouble();
        } else {
            d2 = Double.longBitsToDouble((((long) dVar.h()) << 56) + (((long) dVar.h()) << 48) + (((long) dVar.h()) << 40) + (((long) dVar.h()) << 32) + (((long) dVar.h()) << 24) + (((long) dVar.h()) << 16) + (((long) dVar.h()) << 8) + ((long) dVar.h()));
        }
        long doubleToLongBits = Double.doubleToLongBits(d2);
        if (i2 != 0) {
            doubleToLongBits = ((255 & doubleToLongBits) << 56) + ((65280 & doubleToLongBits) << 40) + ((16711680 & doubleToLongBits) << 24) + ((4278190080L & doubleToLongBits) << 8) + ((1095216660480L & doubleToLongBits) >> 8) + ((280375465082880L & doubleToLongBits) >> 24) + ((71776119061217280L & doubleToLongBits) >> 40) + ((-72057594037927936L & doubleToLongBits) >> 56);
        }
        return Double.longBitsToDouble(doubleToLongBits);
    }
}
