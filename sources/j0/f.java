package J0;

import M0.d;
import java.util.Arrays;

public final class f implements g {

    /* renamed from: a  reason: collision with root package name */
    public final int f1661a;

    /* renamed from: b  reason: collision with root package name */
    public final g[] f1662b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1663c;

    public f(int i2, g[] gVarArr, int i3) {
        this.f1661a = i2;
        this.f1662b = gVarArr;
        this.f1663c = i3;
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [J0.g] */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0022, code lost:
        if (r2 <= r4) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0024, code lost:
        r6 = r9;
        r9 = r7;
        r7 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003e, code lost:
        return new J0.f(r3 | r5, new J0.g[]{r7, r9}, r9.size() + r7.size());
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static J0.f c(J0.e r7, int r8, J0.g r9, int r10, int r11) {
        /*
            r0 = 0
            r1 = 1
            int r2 = r8 >>> r11
            r2 = r2 & 31
            int r3 = r1 << r2
            int r4 = r10 >>> r11
            r4 = r4 & 31
            int r5 = r1 << r4
            if (r3 != r5) goto L_0x0022
            int r11 = r11 + 5
            J0.f r7 = c(r7, r8, r9, r10, r11)
            J0.g[] r8 = new J0.g[r1]
            r8[r0] = r7
            J0.f r9 = new J0.f
            int r7 = r7.f1663c
            r9.<init>(r3, r8, r7)
            return r9
        L_0x0022:
            if (r2 <= r4) goto L_0x0027
            r6 = r9
            r9 = r7
            r7 = r6
        L_0x0027:
            r8 = 2
            J0.g[] r8 = new J0.g[r8]
            r8[r0] = r7
            r8[r1] = r9
            J0.f r10 = new J0.f
            r11 = r3 | r5
            int r7 = r7.size()
            int r9 = r9.size()
            int r9 = r9 + r7
            r10.<init>(r11, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: J0.f.c(J0.e, int, J0.g, int, int):J0.f");
    }

    public final g a(a aVar, d dVar, int i2, int i3) {
        int i4 = 1 << ((i2 >>> i3) & 31);
        int i5 = this.f1661a;
        int bitCount = Integer.bitCount((i4 - 1) & i5);
        int i6 = i5 & i4;
        int i7 = this.f1663c;
        g[] gVarArr = this.f1662b;
        if (i6 == 0) {
            int i8 = i5 | i4;
            g[] gVarArr2 = new g[(gVarArr.length + 1)];
            System.arraycopy(gVarArr, 0, gVarArr2, 0, bitCount);
            gVarArr2[bitCount] = new e(1, aVar, dVar);
            System.arraycopy(gVarArr, bitCount, gVarArr2, bitCount + 1, gVarArr.length - bitCount);
            return new f(i8, gVarArr2, i7 + 1);
        }
        g[] gVarArr3 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length);
        g a3 = gVarArr[bitCount].a(aVar, dVar, i2, i3 + 5);
        gVarArr3[bitCount] = a3;
        return new f(i5, gVarArr3, (a3.size() + i7) - gVarArr[bitCount].size());
    }

    public final Object b(a aVar, int i2, int i3) {
        int i4 = 1 << ((i2 >>> i3) & 31);
        int i5 = this.f1661a;
        if ((i5 & i4) == 0) {
            return null;
        }
        return this.f1662b[Integer.bitCount((i4 - 1) & i5)].b(aVar, i2, i3 + 5);
    }

    public final int size() {
        return this.f1663c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompressedIndex(");
        sb.append("bitmap=" + Integer.toBinaryString(this.f1661a) + " ");
        for (g append : this.f1662b) {
            sb.append(append);
            sb.append(" ");
        }
        sb.append(")");
        return sb.toString();
    }
}
