package W1;

import java.io.InputStream;
import java.io.OutputStream;

public class h extends a {

    /* renamed from: t  reason: collision with root package name */
    public byte[] f6074t;

    public h(int i2) {
        this(new byte[i2], i2, 2);
        y(0);
    }

    public final void C(byte[] bArr) {
        if (j()) {
            throw new IllegalStateException("READONLY");
        } else if (!r()) {
            this.f6074t = bArr;
            x(0);
            y(bArr.length);
        } else {
            throw new IllegalStateException("IMMUTABLE");
        }
    }

    public final int a() {
        return this.f6074t.length;
    }

    public final int d(int i2, int i3, byte[] bArr, int i4) {
        this.f6063i = 0;
        int i5 = i2 + i4;
        byte[] bArr2 = this.f6074t;
        if (i5 > bArr2.length) {
            i4 = bArr2.length - i2;
        }
        System.arraycopy(bArr, i3, bArr2, i2, i4);
        return i4;
    }

    public final int e(InputStream inputStream, int i2) {
        if (i2 < 0 || i2 > i()) {
            i2 = i();
        }
        int i3 = this.g;
        int i4 = 0;
        int i5 = i2;
        int i6 = 0;
        while (i4 < i2) {
            i6 = inputStream.read(this.f6074t, i3, i5);
            if (i6 < 0) {
                break;
            }
            if (i6 > 0) {
                i3 += i6;
                i4 += i6;
                i5 -= i6;
                y(i3);
            }
            if (inputStream.available() <= 0) {
                break;
            }
        }
        if (i6 >= 0 || i4 != 0) {
            return i4;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        int i2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        if (obj instanceof b) {
            return k((c) obj);
        }
        c cVar = (c) obj;
        a aVar = (a) cVar;
        if (aVar.s() != s()) {
            return false;
        }
        int i3 = this.f6063i;
        if (i3 != 0 && (obj instanceof a) && (i2 = ((a) obj).f6063i) != 0 && i3 != i2) {
            return false;
        }
        int i4 = this.f6062f;
        int i5 = aVar.g;
        int i6 = this.g;
        while (true) {
            int i7 = i6 - 1;
            if (i6 <= i4) {
                return true;
            }
            i5--;
            if (this.f6074t[i7] != cVar.l(i5)) {
                return false;
            }
            i6 = i7;
        }
    }

    public final void g() {
        if (!j()) {
            int i2 = this.f6066p;
            if (i2 < 0) {
                i2 = this.f6062f;
            }
            if (i2 > 0) {
                int i3 = this.g - i2;
                if (i3 > 0) {
                    byte[] bArr = this.f6074t;
                    System.arraycopy(bArr, i2, bArr, 0, i3);
                }
                int i4 = this.f6066p;
                if (i4 > 0) {
                    this.f6066p = i4 - i2;
                }
                x(this.f6062f - i2);
                y(this.g - i2);
                return;
            }
            return;
        }
        throw new IllegalStateException("READONLY");
    }

    public final byte get() {
        byte[] bArr = this.f6074t;
        int i2 = this.f6062f;
        this.f6062f = i2 + 1;
        return bArr[i2];
    }

    public final int hashCode() {
        if (!(this.f6063i != 0 && this.f6064j == this.f6062f && this.f6065o == this.g)) {
            int i2 = this.f6062f;
            int i3 = this.g;
            while (true) {
                int i4 = i3 - 1;
                if (i3 <= i2) {
                    break;
                }
                byte b3 = this.f6074t[i4];
                if (97 <= b3 && b3 <= 122) {
                    b3 = (byte) (b3 - 32);
                }
                this.f6063i = (this.f6063i * 31) + b3;
                i3 = i4;
            }
            if (this.f6063i == 0) {
                this.f6063i = -1;
            }
            this.f6064j = this.f6062f;
            this.f6065o = this.g;
        }
        return this.f6063i;
    }

    public final int i() {
        return this.f6074t.length - this.g;
    }

    public final boolean k(c cVar) {
        int i2;
        if (cVar == this) {
            return true;
        }
        if (cVar != null) {
            a aVar = (a) cVar;
            if (aVar.s() == s()) {
                int i3 = this.f6063i;
                if (i3 != 0 && (cVar instanceof a) && (i2 = ((a) cVar).f6063i) != 0 && i3 != i2) {
                    return false;
                }
                int i4 = this.f6062f;
                int i5 = aVar.g;
                byte[] p2 = cVar.p();
                if (p2 != null) {
                    int i6 = this.g;
                    while (true) {
                        int i7 = i6 - 1;
                        if (i6 <= i4) {
                            break;
                        }
                        byte b3 = this.f6074t[i7];
                        i5--;
                        byte b4 = p2[i5];
                        if (b3 != b4) {
                            if (97 <= b3 && b3 <= 122) {
                                b3 = (byte) (b3 - 32);
                            }
                            if (97 <= b4 && b4 <= 122) {
                                b4 = (byte) (b4 - 32);
                            }
                            if (b3 != b4) {
                                return false;
                            }
                        }
                        i6 = i7;
                    }
                } else {
                    int i8 = this.g;
                    while (true) {
                        int i9 = i8 - 1;
                        if (i8 <= i4) {
                            break;
                        }
                        byte b5 = this.f6074t[i9];
                        i5--;
                        byte l2 = cVar.l(i5);
                        if (b5 != l2) {
                            if (97 <= b5 && b5 <= 122) {
                                b5 = (byte) (b5 - 32);
                            }
                            if (97 <= l2 && l2 <= 122) {
                                l2 = (byte) (l2 - 32);
                            }
                            if (b5 != l2) {
                                return false;
                            }
                        }
                        i8 = i9;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final byte l(int i2) {
        return this.f6074t[i2];
    }

    public final int m(int i2, c cVar) {
        int i3 = 0;
        this.f6063i = 0;
        a aVar = (a) cVar;
        int s2 = aVar.s();
        int i4 = i2 + s2;
        byte[] bArr = this.f6074t;
        if (i4 > bArr.length) {
            s2 = bArr.length - i2;
        }
        byte[] p2 = aVar.p();
        if (p2 != null) {
            System.arraycopy(p2, aVar.f6062f, this.f6074t, i2, s2);
        } else if (p2 != null) {
            int i5 = aVar.f6062f;
            while (i3 < s2) {
                int i6 = i5 + 1;
                this.f6074t[i2] = p2[i5];
                i3++;
                i2++;
                i5 = i6;
            }
        } else {
            int i7 = aVar.f6062f;
            while (i3 < s2) {
                this.f6074t[i2] = aVar.l(i7);
                i3++;
                i2++;
                i7++;
            }
        }
        return s2;
    }

    public final void n(byte b3, int i2) {
        this.f6074t[i2] = b3;
    }

    public final int o(int i2, int i3, byte[] bArr, int i4) {
        int i5 = i2 + i4;
        byte[] bArr2 = this.f6074t;
        if ((i5 > bArr2.length && (i4 = bArr2.length - i2) == 0) || i4 < 0) {
            return -1;
        }
        System.arraycopy(bArr2, i2, bArr, i3, i4);
        return i4;
    }

    public final byte[] p() {
        return this.f6074t;
    }

    public final void writeTo(OutputStream outputStream) {
        outputStream.write(this.f6074t, this.f6062f, s());
        clear();
    }

    public h(String str) {
        super(2, false);
        this.f6074t = f.a(str);
        x(0);
        y(this.f6074t.length);
        this.f6060c = 0;
        this.f6067q = str;
    }

    public h(byte[] bArr, int i2, int i3) {
        super(2, false);
        this.f6074t = bArr;
        y(i2);
        x(0);
        this.f6060c = i3;
    }
}
