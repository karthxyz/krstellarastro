package H0;

import A.a;
import A0.o;
import C0.m;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: H0.b0  reason: case insensitive filesystem */
public final class C0004b0 {

    /* renamed from: a  reason: collision with root package name */
    public C0003b f741a;

    /* renamed from: b  reason: collision with root package name */
    public m f742b;

    /* renamed from: c  reason: collision with root package name */
    public o f743c;

    /* renamed from: d  reason: collision with root package name */
    public o f744d;

    /* renamed from: e  reason: collision with root package name */
    public String[] f745e;

    /* renamed from: f  reason: collision with root package name */
    public int f746f;
    public int[][] g;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.util.ArrayList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(java.lang.String[] r8, int r9, int r10, int r11) {
        /*
            r7 = this;
            r9 = r8[r9]
            r10 = r8[r10]
            r8 = r8[r11]
            java.lang.String r11 = ".*?\\(([\\d, ]+)\\).*"
            java.util.regex.Pattern r11 = java.util.regex.Pattern.compile(r11)
            java.lang.String r9 = r9.trim()
            java.util.regex.Matcher r9 = r11.matcher(r9)
            java.lang.String r10 = r10.trim()
            java.util.regex.Matcher r10 = r11.matcher(r10)
            java.lang.String r8 = r8.trim()
            java.util.regex.Matcher r8 = r11.matcher(r8)
            r9.matches()
            r10.matches()
            r8.matches()
            java.lang.String r11 = ""
            r0 = 1
            java.lang.String r9 = r9.group(r0)     // Catch:{ Exception -> 0x0035 }
            goto L_0x0036
        L_0x0035:
            r9 = r11
        L_0x0036:
            java.lang.String r10 = r10.group(r0)     // Catch:{ Exception -> 0x003b }
            goto L_0x003c
        L_0x003b:
            r10 = r11
        L_0x003c:
            java.lang.String r11 = r8.group(r0)     // Catch:{ Exception -> 0x0040 }
        L_0x0040:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r9)
            java.lang.String r1 = ", "
            r8.append(r1)
            r8.append(r10)
            r8.append(r1)
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            C0.m r2 = r7.f742b
            r2.getClass()
            java.util.ArrayList r8 = C0.m.a0(r8)
            int r2 = r8.size()
            if (r2 != 0) goto L_0x01aa
            java.util.ArrayList r8 = C0.m.a0(r10)
            java.util.ArrayList r2 = C0.m.a0(r11)
            java.util.ArrayList r3 = C0.m.a0(r9)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r8.size()
            if (r5 == 0) goto L_0x00ba
            int r5 = r2.size()
            if (r5 == 0) goto L_0x00ba
            int r5 = r3.size()
            if (r5 == 0) goto L_0x00ba
            C0.m.i(r8)
            C0.m.i(r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r3 = C0.m.i(r3)
            r4.append(r3)
            r4.append(r1)
            java.lang.String r3 = C0.m.i(r8)
            r4.append(r3)
            r4.append(r1)
            java.lang.String r3 = C0.m.i(r2)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.util.ArrayList r4 = C0.m.a0(r3)
        L_0x00ba:
            int r3 = r4.size()
            if (r3 == 0) goto L_0x00cc
            int r8 = r8.size()
            if (r8 == 0) goto L_0x00cc
            int r8 = r2.size()
            if (r8 != 0) goto L_0x01a9
        L_0x00cc:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r10)
            r8.append(r1)
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            C0.m.o(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r9)
            r8.append(r1)
            r8.append(r10)
            r8.append(r1)
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            java.util.ArrayList r8 = C0.m.o(r8)
            java.lang.Object r10 = r8.clone()
            r4 = r10
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            int r10 = r8.size()
            r11 = 12
            if (r10 != r11) goto L_0x0144
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r10 = 2
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r8.add(r10)
            r10 = 4
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r8.add(r10)
            r10 = 6
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r8.add(r10)
            r10 = 8
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r8.add(r10)
            r10 = 10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r8.add(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            r8.add(r10)
            goto L_0x01aa
        L_0x0144:
            java.util.Iterator r8 = r8.iterator()
        L_0x0148:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x01a9
            java.lang.Object r10 = r8.next()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r1 = r10.intValue()
            boolean r10 = r4.contains(r10)
            if (r10 != 0) goto L_0x015f
            goto L_0x0148
        L_0x015f:
            r10 = r1
        L_0x0160:
            r2 = -1
            if (r1 == r2) goto L_0x017a
            int r10 = r1 + 10
            int r10 = C0.m.J0(r10, r11)
            int r10 = r10 + r0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            boolean r3 = r4.contains(r3)
            if (r3 == 0) goto L_0x0175
            goto L_0x0176
        L_0x0175:
            r10 = r2
        L_0x0176:
            r6 = r1
            r1 = r10
            r10 = r6
            goto L_0x0160
        L_0x017a:
            int r1 = r10 + 4
            int r1 = C0.m.J0(r1, r11)
            int r1 = r1 + r0
            int r10 = C0.m.J0(r10, r11)
            int r10 = r10 + r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            boolean r2 = r4.contains(r2)
            if (r2 == 0) goto L_0x0197
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4.remove(r1)
        L_0x0197:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            boolean r1 = r4.contains(r1)
            if (r1 == 0) goto L_0x0148
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r4.remove(r10)
            goto L_0x0148
        L_0x01a9:
            r8 = r4
        L_0x01aa:
            java.lang.String r8 = C0.m.C0(r8, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0004b0.a(java.lang.String[], int, int, int):java.lang.String");
    }

    public final String b(String str) {
        String str2 = "";
        for (String str3 : str.split(",")) {
            if (str2.isEmpty()) {
                try {
                    str2 = this.f745e[Integer.valueOf(str3).intValue()];
                } catch (NumberFormatException unused) {
                    Log.d("Brahma Ved", "Number exception for " + str3);
                    str2 = "";
                }
            } else {
                try {
                    str2 = str2 + "," + this.f745e[Integer.valueOf(str3).intValue()];
                } catch (NumberFormatException unused2) {
                    Log.d("Brahma Ved", "Number exception for " + str3);
                }
            }
        }
        return str2;
    }

    public final String c(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        ArrayList arrayList = new ArrayList();
        N1 n12 = (N1) this.f743c.f27e;
        int[] iArr = new int[n12.f538c.length];
        int i21 = 0;
        while (true) {
            double[] dArr = n12.f538c;
            if (i21 >= dArr.length) {
                break;
            }
            iArr[i21] = (int) (dArr[i21] / 30.0d);
            i21++;
        }
        Objects.requireNonNull(this.f741a);
        m mVar = this.f742b;
        if (i2 != 0 && ((i19 = iArr[i2]) == (i20 = iArr[0]) || i19 == a.j(i20, 6, mVar, 12))) {
            arrayList.add(0);
        }
        if (i2 != 1 && ((i17 = iArr[i2]) == (i18 = iArr[1]) || i17 == a.j(i18, 6, mVar, 12))) {
            arrayList.add(1);
        }
        if (i2 != 2 && ((i15 = iArr[i2]) == (i16 = iArr[2]) || i15 == a.j(i16, 3, mVar, 12) || iArr[i2] == m.J0(iArr[2] + 6, 12) || iArr[i2] == m.J0(iArr[2] + 7, 12))) {
            arrayList.add(2);
        }
        if (i2 != 3 && ((i13 = iArr[i2]) == (i14 = iArr[3]) || i13 == a.j(i14, 6, mVar, 12))) {
            arrayList.add(3);
        }
        if (i2 != 4 && ((i11 = iArr[i2]) == (i12 = iArr[4]) || i11 == a.j(i12, 4, mVar, 12) || iArr[i2] == m.J0(iArr[4] + 6, 12) || iArr[i2] == m.J0(iArr[4] + 8, 12))) {
            arrayList.add(4);
        }
        if (i2 != 5 && ((i9 = iArr[i2]) == (i10 = iArr[5]) || i9 == a.j(i10, 6, mVar, 12))) {
            arrayList.add(5);
        }
        if (i2 != 6 && ((i7 = iArr[i2]) == (i8 = iArr[6]) || i7 == a.j(i8, 2, mVar, 12) || iArr[i2] == m.J0(iArr[6] + 6, 12) || iArr[i2] == m.J0(iArr[6] + 9, 12))) {
            arrayList.add(6);
        }
        if (!(i2 == 7 || i2 == 8 || ((i5 = iArr[i2]) != (i6 = iArr[7]) && i5 != a.j(i6, 4, mVar, 12) && iArr[i2] != m.J0(iArr[7] + 8, 12)))) {
            arrayList.add(7);
        }
        if (!(i2 == 7 || i2 == 8 || ((i3 = iArr[i2]) != (i4 = iArr[8]) && i3 != a.j(i4, 4, mVar, 12) && iArr[i2] != m.J0(iArr[8] + 8, 12)))) {
            arrayList.add(8);
        }
        return TextUtils.join(",", arrayList);
    }
}
