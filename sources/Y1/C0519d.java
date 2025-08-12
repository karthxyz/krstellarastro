package Y1;

import c2.j;
import c2.o;
import c2.p;
import c2.q;
import c2.r;

/* renamed from: Y1.d  reason: case insensitive filesystem */
public final class C0519d extends w {
    public String n;

    public final void a(j jVar) {
        int i2 = this.f6219i;
        int i3 = this.f6220j;
        if (i2 != i3) {
            String str = this.n;
            r.u(o.d(str, this.f6212a, i2 + 1, (i3 - i2) - 1), jVar, str);
        }
    }

    public final void b(j jVar, String str) {
        int i2 = this.f6219i;
        int i3 = this.f6220j;
        if (i2 != i3) {
            if (str == null) {
                str = this.n;
            }
            r.u(o.d(str, this.f6212a, i2 + 1, (i3 - i2) - 1), jVar, str);
        }
    }

    public final String c() {
        int i2;
        int i3 = this.g;
        int i4 = this.f6218h;
        byte[] bArr = null;
        if (i3 == i4) {
            return null;
        }
        byte[] bArr2 = this.f6212a;
        int i5 = i4 - i3;
        int i6 = 0;
        int i7 = 0;
        while (i6 < i5) {
            String str = q.f6367c;
            int i8 = i6 + i3;
            byte b3 = bArr2[i8];
            if (b3 == 37 && (i2 = i6 + 2) < i5) {
                b3 = (byte) (p.c(i8 + 1, 2, bArr2, 16) & 255);
                i6 = i2;
            } else if (bArr == null) {
                i7++;
                i6++;
            }
            if (bArr == null) {
                bArr = new byte[i5];
                for (int i9 = 0; i9 < i7; i9++) {
                    bArr[i9] = bArr2[i9 + i3];
                }
            }
            bArr[i7] = b3;
            i7++;
            i6++;
        }
        String str2 = q.f6367c;
        if (bArr == null) {
            return o.d(str2, bArr2, i3, i5);
        }
        return o.d(str2, bArr, 0, i7);
    }

    public final String d() {
        int i2 = this.f6216e;
        int i3 = this.f6217f;
        if (i2 == i3) {
            return null;
        }
        return o.d(this.n, this.f6212a, i2, i3 - i2);
    }

    public final String e() {
        int i2 = this.g;
        int i3 = this.f6219i;
        if (i2 == i3) {
            return null;
        }
        return o.d(this.n, this.f6212a, i2, i3 - i2);
    }

    public final int f() {
        int i2 = this.f6217f;
        int i3 = this.g;
        if (i2 == i3) {
            return -1;
        }
        return p.c(i2 + 1, (i3 - i2) - 1, this.f6212a, 10);
    }

    public final boolean g() {
        if (this.f6220j > this.f6219i) {
            return true;
        }
        return false;
    }

    public final String toString() {
        if (this.f6213b == null) {
            byte[] bArr = this.f6212a;
            int i2 = this.f6214c;
            this.f6213b = o.d(this.n, bArr, i2, this.f6221k - i2);
        }
        return this.f6213b;
    }
}
