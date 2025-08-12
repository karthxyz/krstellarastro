package Y1;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.Writer;

public final class i extends Writer {

    /* renamed from: c  reason: collision with root package name */
    public final h f6122c;

    /* renamed from: d  reason: collision with root package name */
    public int f6123d;

    public i(j jVar) {
        h hVar = jVar.f6138p;
        this.f6122c = hVar;
        C0518c cVar = hVar.f6115c;
    }

    public final void close() {
        this.f6122c.close();
    }

    public final void flush() {
        this.f6122c.flush();
    }

    public final void write(String str, int i2, int i3) {
        while (true) {
            byte[] bArr = C0518c.f6096s;
            if (i3 <= 512) {
                break;
            }
            write(str, i2, (int) UserVerificationMethods.USER_VERIFY_NONE);
            i2 += UserVerificationMethods.USER_VERIFY_NONE;
            i3 -= UserVerificationMethods.USER_VERIFY_NONE;
        }
        h hVar = this.f6122c;
        if (hVar.f6119j == null) {
            hVar.f6119j = new char[UserVerificationMethods.USER_VERIFY_NONE];
        }
        char[] cArr = hVar.f6119j;
        str.getChars(i2, i2 + i3, cArr, 0);
        write(cArr, 0, i3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0109, code lost:
        r8 = r10;
     */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x014d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x014f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void write(char[] r18, int r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 2
            r3 = 63
            r4 = 1
            r5 = r19
            r6 = r20
        L_0x000c:
            if (r6 <= 0) goto L_0x01ae
            Y1.h r7 = r0.f6122c
            c2.b r8 = r7.f6120o
            r8.reset()
            byte[] r8 = Y1.C0518c.f6096s
            r8 = 512(0x200, float:7.175E-43)
            if (r6 <= r8) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r8 = r6
        L_0x001d:
            int r9 = r0.f6123d
            if (r9 == 0) goto L_0x018d
            r10 = 0
            if (r9 == r4) goto L_0x015f
            if (r9 != r2) goto L_0x0159
            c2.b r9 = r7.f6120o
            byte[] r9 = r9.a()
            c2.b r11 = r7.f6120o
            int r11 = r11.getCount()
            int r12 = r11 + r8
            int r13 = r9.length
            if (r12 <= r13) goto L_0x0039
            int r8 = r9.length
            int r8 = r8 - r11
        L_0x0039:
            if (r10 >= r8) goto L_0x0153
            int r12 = r5 + r10
            char r12 = r1[r12]
            r13 = r12 & -128(0xffffffffffffff80, float:NaN)
            if (r13 != 0) goto L_0x0050
            int r13 = r11 + 1
            int r14 = r9.length
            if (r13 <= r14) goto L_0x004a
            goto L_0x0109
        L_0x004a:
            byte r12 = (byte) r12
            r9[r11] = r12
            r11 = r13
            goto L_0x014f
        L_0x0050:
            r13 = r12 & -2048(0xfffffffffffff800, float:NaN)
            if (r13 != 0) goto L_0x006e
            int r13 = r11 + 2
            int r14 = r9.length
            if (r13 <= r14) goto L_0x005b
            goto L_0x0109
        L_0x005b:
            int r14 = r11 + 1
            int r15 = r12 >> 6
            r15 = r15 | 192(0xc0, float:2.69E-43)
            byte r15 = (byte) r15
            r9[r11] = r15
            r11 = r12 & 63
            r11 = r11 | 128(0x80, float:1.794E-43)
            byte r11 = (byte) r11
            r9[r14] = r11
        L_0x006b:
            r11 = r13
            goto L_0x014a
        L_0x006e:
            r13 = -65536(0xffffffffffff0000, float:NaN)
            r13 = r13 & r12
            if (r13 != 0) goto L_0x0093
            int r13 = r11 + 3
            int r14 = r9.length
            if (r13 <= r14) goto L_0x007a
            goto L_0x0109
        L_0x007a:
            int r14 = r11 + 1
            int r15 = r12 >> 12
            r15 = r15 | 224(0xe0, float:3.14E-43)
            byte r15 = (byte) r15
            r9[r11] = r15
            int r11 = r11 + r2
            int r15 = r12 >> 6
            r15 = r15 & r3
            r15 = r15 | 128(0x80, float:1.794E-43)
            byte r15 = (byte) r15
            r9[r14] = r15
            r12 = r12 & r3
            r12 = r12 | 128(0x80, float:1.794E-43)
            byte r12 = (byte) r12
            r9[r11] = r12
            goto L_0x006b
        L_0x0093:
            r13 = -14680064(0xffffffffff200000, float:-2.1267648E38)
            r13 = r13 & r12
            if (r13 != 0) goto L_0x00c4
            int r13 = r11 + 4
            int r14 = r9.length
            if (r13 <= r14) goto L_0x009e
            goto L_0x0109
        L_0x009e:
            int r14 = r11 + 1
            int r15 = r12 >> 18
            r15 = r15 | 240(0xf0, float:3.36E-43)
            byte r15 = (byte) r15
            r9[r11] = r15
            int r15 = r11 + 2
            int r16 = r12 >> 12
            r2 = r16 & 63
            r2 = r2 | 128(0x80, float:1.794E-43)
            byte r2 = (byte) r2
            r9[r14] = r2
            int r11 = r11 + 3
            int r2 = r12 >> 6
            r2 = r2 & r3
            r2 = r2 | 128(0x80, float:1.794E-43)
            byte r2 = (byte) r2
            r9[r15] = r2
            r2 = r12 & 63
            r2 = r2 | 128(0x80, float:1.794E-43)
            byte r2 = (byte) r2
            r9[r11] = r2
            goto L_0x006b
        L_0x00c4:
            r2 = -201326592(0xfffffffff4000000, float:-4.056482E31)
            r2 = r2 & r12
            if (r2 != 0) goto L_0x00ff
            int r2 = r11 + 5
            int r13 = r9.length
            if (r2 <= r13) goto L_0x00cf
            goto L_0x0109
        L_0x00cf:
            int r13 = r11 + 1
            int r14 = r12 >> 24
            r14 = r14 | 248(0xf8, float:3.48E-43)
            byte r14 = (byte) r14
            r9[r11] = r14
            r14 = 2
            int r15 = r11 + 2
            int r14 = r12 >> 18
            r14 = r14 & r3
            r14 = r14 | 128(0x80, float:1.794E-43)
            byte r14 = (byte) r14
            r9[r13] = r14
            int r13 = r11 + 3
            int r14 = r12 >> 12
            r14 = r14 & r3
            r14 = r14 | 128(0x80, float:1.794E-43)
            byte r14 = (byte) r14
            r9[r15] = r14
            int r11 = r11 + 4
            int r14 = r12 >> 6
            r14 = r14 & r3
            r14 = r14 | 128(0x80, float:1.794E-43)
            byte r14 = (byte) r14
            r9[r13] = r14
            r12 = r12 & r3
            r12 = r12 | 128(0x80, float:1.794E-43)
            byte r12 = (byte) r12
            r9[r11] = r12
        L_0x00fd:
            r11 = r2
            goto L_0x014a
        L_0x00ff:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r12
            if (r2 != 0) goto L_0x0145
            int r2 = r11 + 6
            int r13 = r9.length
            if (r2 <= r13) goto L_0x010b
        L_0x0109:
            r8 = r10
            goto L_0x0153
        L_0x010b:
            int r13 = r11 + 1
            int r14 = r12 >> 30
            r14 = r14 | 252(0xfc, float:3.53E-43)
            byte r14 = (byte) r14
            r9[r11] = r14
            r14 = 2
            int r15 = r11 + 2
            int r16 = r12 >> 24
            r14 = r16 & 63
            r14 = r14 | 128(0x80, float:1.794E-43)
            byte r14 = (byte) r14
            r9[r13] = r14
            int r13 = r11 + 3
            int r14 = r12 >> 18
            r14 = r14 & r3
            r14 = r14 | 128(0x80, float:1.794E-43)
            byte r14 = (byte) r14
            r9[r15] = r14
            int r14 = r11 + 4
            int r15 = r12 >> 12
            r15 = r15 & r3
            r15 = r15 | 128(0x80, float:1.794E-43)
            byte r15 = (byte) r15
            r9[r13] = r15
            int r11 = r11 + 5
            int r13 = r12 >> 6
            r13 = r13 & r3
            r13 = r13 | 128(0x80, float:1.794E-43)
            byte r13 = (byte) r13
            r9[r14] = r13
            r12 = r12 & r3
            r12 = r12 | 128(0x80, float:1.794E-43)
            byte r12 = (byte) r12
            r9[r11] = r12
            goto L_0x00fd
        L_0x0145:
            int r2 = r11 + 1
            r9[r11] = r3
            goto L_0x00fd
        L_0x014a:
            int r2 = r9.length
            if (r11 != r2) goto L_0x014f
            int r10 = r10 + r4
            goto L_0x0109
        L_0x014f:
            int r10 = r10 + r4
            r2 = 2
            goto L_0x0039
        L_0x0153:
            c2.b r2 = r7.f6120o
            r2.b(r11)
            goto L_0x01a4
        L_0x0159:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x015f:
            c2.b r2 = r7.f6120o
            byte[] r2 = r2.a()
            c2.b r9 = r7.f6120o
            int r9 = r9.getCount()
            int r11 = r2.length
            int r11 = r11 - r9
            if (r8 <= r11) goto L_0x0171
            int r8 = r2.length
            int r8 = r8 - r9
        L_0x0171:
            if (r10 >= r8) goto L_0x0185
            int r11 = r5 + r10
            char r11 = r1[r11]
            int r12 = r9 + 1
            r13 = 256(0x100, float:3.59E-43)
            if (r11 >= r13) goto L_0x017e
            goto L_0x017f
        L_0x017e:
            r11 = r3
        L_0x017f:
            byte r11 = (byte) r11
            r2[r9] = r11
            int r10 = r10 + r4
            r9 = r12
            goto L_0x0171
        L_0x0185:
            if (r9 < 0) goto L_0x01a4
            c2.b r2 = r7.f6120o
            r2.b(r9)
            goto L_0x01a4
        L_0x018d:
            java.io.OutputStreamWriter r2 = r7.f6118i
            if (r2 != 0) goto L_0x019c
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter
            c2.b r9 = r7.f6120o
            java.lang.String r10 = r7.g
            r2.<init>(r9, r10)
            r7.f6118i = r2
        L_0x019c:
            java.io.OutputStreamWriter r2 = r7.f6118i
            r2.write(r1, r5, r8)
            r2.flush()
        L_0x01a4:
            c2.b r2 = r7.f6120o
            r2.writeTo(r7)
            int r6 = r6 - r8
            int r5 = r5 + r8
            r2 = 2
            goto L_0x000c
        L_0x01ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.i.write(char[], int, int):void");
    }
}
