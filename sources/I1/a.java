package i1;

import java.util.Iterator;

public class a implements Iterable {

    /* renamed from: c  reason: collision with root package name */
    public final int f5101c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5102d;

    /* renamed from: f  reason: collision with root package name */
    public final int f5103f;

    public a(int i2, int i3, int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i4 != Integer.MIN_VALUE) {
            this.f5101c = i2;
            if (i4 > 0) {
                if (i2 < i3) {
                    int i5 = i3 % i4;
                    int i6 = i2 % i4;
                    int i7 = ((i5 < 0 ? i5 + i4 : i5) - (i6 < 0 ? i6 + i4 : i6)) % i4;
                    i3 -= i7 < 0 ? i7 + i4 : i7;
                }
            } else if (i4 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            } else if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                int i10 = i3 % i8;
                int i11 = ((i9 < 0 ? i9 + i8 : i9) - (i10 < 0 ? i10 + i8 : i10)) % i8;
                i3 += i11 < 0 ? i11 + i8 : i11;
            }
            this.f5102d = i3;
            this.f5103f = i4;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        r3 = (i1.a) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof i1.a
            if (r0 == 0) goto L_0x0029
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x0013
            r0 = r3
            i1.a r0 = (i1.a) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0027
        L_0x0013:
            i1.a r3 = (i1.a) r3
            int r0 = r3.f5101c
            int r1 = r2.f5101c
            if (r1 != r0) goto L_0x0029
            int r0 = r2.f5102d
            int r1 = r3.f5102d
            if (r0 != r1) goto L_0x0029
            int r0 = r2.f5103f
            int r3 = r3.f5103f
            if (r0 != r3) goto L_0x0029
        L_0x0027:
            r3 = 1
            goto L_0x002a
        L_0x0029:
            r3 = 0
        L_0x002a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.a.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f5101c * 31) + this.f5102d) * 31) + this.f5103f;
    }

    public boolean isEmpty() {
        int i2 = this.f5103f;
        int i3 = this.f5102d;
        int i4 = this.f5101c;
        if (i2 > 0) {
            if (i4 <= i3) {
                return false;
            }
        } else if (i4 >= i3) {
            return false;
        }
        return true;
    }

    public final Iterator iterator() {
        return new b(this.f5101c, this.f5102d, this.f5103f);
    }

    public String toString() {
        StringBuilder sb;
        int i2 = this.f5102d;
        int i3 = this.f5101c;
        int i4 = this.f5103f;
        if (i4 > 0) {
            sb.append(i3);
            sb.append("..");
            sb.append(i2);
            sb.append(" step ");
            sb.append(i4);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i2);
            sb.append(" step ");
            sb.append(-i4);
        }
        return sb.toString();
    }
}
