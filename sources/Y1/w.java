package Y1;

import c2.j;
import c2.o;
import c2.p;
import c2.r;
import c2.s;

public class w {

    /* renamed from: m  reason: collision with root package name */
    public static final byte[] f6211m = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    public byte[] f6212a = f6211m;

    /* renamed from: b  reason: collision with root package name */
    public String f6213b;

    /* renamed from: c  reason: collision with root package name */
    public int f6214c;

    /* renamed from: d  reason: collision with root package name */
    public int f6215d;

    /* renamed from: e  reason: collision with root package name */
    public int f6216e;

    /* renamed from: f  reason: collision with root package name */
    public int f6217f;
    public int g;

    /* renamed from: h  reason: collision with root package name */
    public int f6218h;

    /* renamed from: i  reason: collision with root package name */
    public int f6219i;

    /* renamed from: j  reason: collision with root package name */
    public int f6220j;

    /* renamed from: k  reason: collision with root package name */
    public int f6221k;

    /* renamed from: l  reason: collision with root package name */
    public s f6222l = new s(64);

    public void a(j jVar) {
        if (this.f6219i != this.f6220j) {
            s sVar = this.f6222l;
            sVar.b();
            byte[] bArr = this.f6212a;
            int i2 = this.f6219i;
            r.w(bArr, i2 + 1, (this.f6220j - i2) - 1, jVar, sVar);
        }
    }

    public void b(j jVar, String str) {
        if (this.f6219i != this.f6220j) {
            if (str == null || o.b(str)) {
                byte[] bArr = this.f6212a;
                int i2 = this.f6219i;
                String str2 = r.f6368c;
                r.w(bArr, i2 + 1, (this.f6220j - i2) - 1, jVar, new s());
                return;
            }
            int i3 = this.f6219i;
            r.u(i(i3 + 1, (this.f6220j - i3) - 1), jVar, str);
        }
    }

    public String c() {
        int i2;
        int i3 = this.g;
        int i4 = this.f6218h;
        byte[] bArr = null;
        if (i3 == i4) {
            return null;
        }
        int i5 = i4 - i3;
        int i6 = 0;
        while (true) {
            int i7 = this.f6218h;
            if (i3 >= i7) {
                break;
            }
            byte[] bArr2 = this.f6212a;
            byte b3 = bArr2[i3];
            if (b3 == 37 && (i2 = i3 + 2) < i7) {
                b3 = (byte) (p.c(i3 + 1, 2, bArr2, 16) & 255);
                i3 = i2;
            } else if (bArr == null) {
                i6++;
                i3++;
            }
            if (bArr == null) {
                bArr = new byte[i5];
                for (int i8 = 0; i8 < i6; i8++) {
                    bArr[i8] = this.f6212a[this.g + i8];
                }
            }
            bArr[i6] = b3;
            i6++;
            i3++;
        }
        if (bArr == null) {
            return i(this.g, i5);
        }
        s sVar = this.f6222l;
        sVar.b();
        for (int i9 = 0; i9 < i6; i9++) {
            sVar.a(bArr[i9]);
        }
        return sVar.f6369a.toString();
    }

    public String d() {
        int i2 = this.f6216e;
        int i3 = this.f6217f;
        if (i2 == i3) {
            return null;
        }
        return i(i2, i3 - i2);
    }

    public String e() {
        int i2 = this.g;
        int i3 = this.f6219i;
        if (i2 == i3) {
            return null;
        }
        return i(i2, i3 - i2);
    }

    public int f() {
        int i2 = this.f6217f;
        int i3 = this.g;
        if (i2 == i3) {
            return -1;
        }
        return p.c(i2 + 1, (i3 - i2) - 1, this.f6212a, 10);
    }

    public boolean g() {
        if (this.f6220j > this.f6219i) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0052, code lost:
        r0.f6219i = r5;
        r4 = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0056, code lost:
        r5 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0058, code lost:
        r0.f6219i = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007a, code lost:
        r5 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007b, code lost:
        r4 = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0048, code lost:
        if (r8 == '#') goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x004a, code lost:
        r0.f6220j = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0169, code lost:
        r5 = r9;
        r4 = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0171, code lost:
        r5 = r9;
        r4 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0178, code lost:
        r4 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004f, code lost:
        if (r8 != '?') goto L_0x0056;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(byte[] r18, int r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = 0
            r0.f6213b = r3
            r3 = r18
            r0.f6212a = r3
            int r3 = r1 + r2
            r0.f6221k = r3
            r0.f6214c = r1
            r0.f6215d = r1
            r0.f6216e = r1
            r0.f6217f = r1
            r0.g = r1
            r0.f6218h = r3
            r0.f6219i = r3
            r0.f6220j = r3
            r4 = 0
            r5 = r1
            r6 = r5
        L_0x0024:
            if (r5 >= r3) goto L_0x0187
            byte[] r7 = r0.f6212a
            byte r8 = r7[r5]
            r8 = r8 & 255(0xff, float:3.57E-43)
            char r8 = (char) r8
            int r9 = r5 + 1
            r10 = 6
            r14 = 59
            r11 = 63
            r16 = 7
            r12 = 35
            r13 = 47
            r15 = 58
            switch(r4) {
                case 0: goto L_0x013e;
                case 1: goto L_0x011a;
                case 2: goto L_0x00c1;
                case 3: goto L_0x003f;
                case 4: goto L_0x00a3;
                case 5: goto L_0x007e;
                case 6: goto L_0x006d;
                case 7: goto L_0x005b;
                case 8: goto L_0x004d;
                case 9: goto L_0x0048;
                case 10: goto L_0x0040;
                default: goto L_0x003f;
            }
        L_0x003f:
            goto L_0x0056
        L_0x0040:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "only '*'"
            r1.<init>(r2)
            throw r1
        L_0x0048:
            if (r8 != r12) goto L_0x0056
        L_0x004a:
            r0.f6220j = r5
            goto L_0x0056
        L_0x004d:
            if (r8 == r12) goto L_0x0058
            if (r8 == r11) goto L_0x0052
            goto L_0x0056
        L_0x0052:
            r0.f6219i = r5
            r4 = 9
        L_0x0056:
            r5 = r9
            goto L_0x0024
        L_0x0058:
            r0.f6219i = r5
            goto L_0x004a
        L_0x005b:
            if (r8 == r12) goto L_0x006a
            if (r8 == r14) goto L_0x0065
            if (r8 == r11) goto L_0x0062
            goto L_0x0056
        L_0x0062:
            r0.f6218h = r5
            goto L_0x0052
        L_0x0065:
            r0.f6218h = r5
            r4 = 8
            goto L_0x0056
        L_0x006a:
            r0.f6218h = r5
            goto L_0x0058
        L_0x006d:
            if (r8 != r13) goto L_0x0056
            r0.g = r5
            int r4 = r0.f6217f
            int r6 = r0.f6215d
            if (r4 > r6) goto L_0x0079
            r0.f6217f = r5
        L_0x0079:
            r6 = r5
        L_0x007a:
            r5 = r9
        L_0x007b:
            r4 = r16
            goto L_0x0024
        L_0x007e:
            if (r8 == r13) goto L_0x0087
            r5 = 93
            if (r8 == r5) goto L_0x0085
            goto L_0x0056
        L_0x0085:
            r4 = 4
            goto L_0x0056
        L_0x0087:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            java.lang.String r5 = "No closing ']' for "
            r4.<init>(r5)
            byte[] r5 = r0.f6212a
            java.lang.String r6 = c2.q.f6367c
            java.lang.String r1 = c2.o.d(r6, r5, r1, r2)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.<init>(r1)
            throw r3
        L_0x00a3:
            if (r8 == r13) goto L_0x00b9
            if (r8 == r15) goto L_0x00b5
            r5 = 64
            if (r8 == r5) goto L_0x00b2
            r5 = 91
            if (r8 == r5) goto L_0x00b0
            goto L_0x0056
        L_0x00b0:
            r4 = 5
            goto L_0x0056
        L_0x00b2:
            r0.f6216e = r9
            goto L_0x0056
        L_0x00b5:
            r0.f6217f = r5
            r4 = r10
            goto L_0x0056
        L_0x00b9:
            r0.g = r5
            r0.f6217f = r5
            r6 = r5
            r4 = r16
            goto L_0x0056
        L_0x00c1:
            if (r2 <= r10) goto L_0x00e4
            r10 = 116(0x74, float:1.63E-43)
            if (r8 != r10) goto L_0x00e4
            int r10 = r1 + 3
            byte r14 = r7[r10]
            if (r14 != r15) goto L_0x00d2
            int r9 = r1 + 4
        L_0x00cf:
            r5 = r10
            r8 = r15
            goto L_0x00e4
        L_0x00d2:
            int r10 = r1 + 4
            byte r14 = r7[r10]
            if (r14 != r15) goto L_0x00db
            int r9 = r1 + 5
            goto L_0x00cf
        L_0x00db:
            int r10 = r1 + 5
            byte r14 = r7[r10]
            if (r14 != r15) goto L_0x00e4
            int r9 = r1 + 6
            goto L_0x00cf
        L_0x00e4:
            if (r8 == r12) goto L_0x0114
            if (r8 == r13) goto L_0x007a
            if (r8 == r11) goto L_0x010f
            if (r8 == r15) goto L_0x00f6
            r10 = 59
            if (r8 == r10) goto L_0x00f2
            goto L_0x0056
        L_0x00f2:
            r0.f6218h = r5
            goto L_0x0171
        L_0x00f6:
            int r4 = r9 + 1
            r0.f6215d = r9
            r0.g = r9
            byte r5 = r7[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            char r5 = (char) r5
            if (r5 != r13) goto L_0x0107
            r5 = r4
            r6 = r9
            goto L_0x0178
        L_0x0107:
            r0.f6216e = r9
            r0.f6217f = r9
            r5 = r4
            r6 = r9
            goto L_0x007b
        L_0x010f:
            r0.f6218h = r5
            r0.f6219i = r5
            goto L_0x0169
        L_0x0114:
            r0.f6218h = r5
            r0.f6219i = r5
            goto L_0x004a
        L_0x011a:
            int r4 = r0.f6214c
            int r7 = r0.f6215d
            if (r4 == r7) goto L_0x012e
            if (r8 != r13) goto L_0x012e
            r0.f6216e = r9
            int r4 = r0.f6221k
            r0.f6217f = r4
            r0.g = r4
            r5 = r9
            r4 = 4
            goto L_0x0024
        L_0x012e:
            r4 = 59
            if (r8 == r4) goto L_0x007b
            if (r8 == r11) goto L_0x007b
            if (r8 != r12) goto L_0x0138
            goto L_0x007b
        L_0x0138:
            r0.f6216e = r6
            r0.f6217f = r6
            goto L_0x007a
        L_0x013e:
            if (r8 == r12) goto L_0x0180
            r4 = 42
            if (r8 == r4) goto L_0x017b
            if (r8 == r13) goto L_0x0176
            r4 = 59
            if (r8 == r4) goto L_0x016e
            if (r8 == r11) goto L_0x0164
            boolean r4 = java.lang.Character.isLetterOrDigit(r8)
            if (r4 == 0) goto L_0x0156
            r4 = 2
        L_0x0153:
            r6 = r5
            goto L_0x0056
        L_0x0156:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            byte[] r4 = r0.f6212a
            java.lang.String r5 = c2.q.f6367c
            java.lang.String r1 = c2.o.d(r5, r4, r1, r2)
            r3.<init>(r1)
            throw r3
        L_0x0164:
            r0.f6218h = r5
            r0.f6219i = r5
            r6 = r5
        L_0x0169:
            r5 = r9
            r4 = 9
            goto L_0x0024
        L_0x016e:
            r0.f6218h = r5
            r6 = r5
        L_0x0171:
            r5 = r9
            r4 = 8
            goto L_0x0024
        L_0x0176:
            r6 = r5
            r5 = r9
        L_0x0178:
            r4 = 1
            goto L_0x0024
        L_0x017b:
            r0.g = r5
            r4 = 10
            goto L_0x0153
        L_0x0180:
            r0.f6218h = r5
            r0.f6219i = r5
            r0.f6220j = r5
            goto L_0x0153
        L_0x0187:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.w.h(byte[], int, int):void");
    }

    public final String i(int i2, int i3) {
        s sVar = this.f6222l;
        sVar.b();
        byte[] bArr = this.f6212a;
        int i4 = i3 + i2;
        while (i2 < i4) {
            sVar.a(bArr[i2]);
            i2++;
        }
        return sVar.f6369a.toString();
    }

    public String toString() {
        if (this.f6213b == null) {
            int i2 = this.f6214c;
            this.f6213b = i(i2, this.f6221k - i2);
        }
        return this.f6213b;
    }
}
