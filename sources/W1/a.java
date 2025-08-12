package W1;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.InputStream;
import java.io.OutputStream;

public abstract class a implements c {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ Class f6059s = a.class;

    /* renamed from: c  reason: collision with root package name */
    public int f6060c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f6061d;

    /* renamed from: f  reason: collision with root package name */
    public int f6062f;
    public int g;

    /* renamed from: i  reason: collision with root package name */
    public int f6063i;

    /* renamed from: j  reason: collision with root package name */
    public int f6064j;

    /* renamed from: o  reason: collision with root package name */
    public int f6065o;

    /* renamed from: p  reason: collision with root package name */
    public int f6066p;

    /* renamed from: q  reason: collision with root package name */
    public String f6067q;

    /* renamed from: r  reason: collision with root package name */
    public j f6068r;

    static {
        if (f6059s == null) {
        }
    }

    public a(int i2, boolean z2) {
        if (i2 != 0 || !z2) {
            this.f6066p = -1;
            this.f6060c = i2;
            this.f6061d = z2;
            return;
        }
        throw new IllegalArgumentException("IMMUTABLE && VOLATILE");
    }

    public final c A() {
        int i2 = this.f6062f;
        int i3 = this.f6066p;
        int i4 = (i2 - i3) - 1;
        if (i3 < 0) {
            return null;
        }
        c f2 = f(i3, i4);
        this.f6066p = -1;
        return f2;
    }

    public final String B() {
        String str;
        String str2;
        StringBuffer stringBuffer = new StringBuffer("[");
        stringBuffer.append(super.hashCode());
        stringBuffer.append(",");
        stringBuffer.append(p().hashCode());
        stringBuffer.append(",m=");
        stringBuffer.append(this.f6066p);
        stringBuffer.append(",g=");
        stringBuffer.append(this.f6062f);
        stringBuffer.append(",p=");
        stringBuffer.append(this.g);
        stringBuffer.append(",c=");
        stringBuffer.append(a());
        stringBuffer.append("]={");
        int i2 = this.f6066p;
        if (i2 >= 0) {
            while (i2 < this.f6062f) {
                char l2 = (char) l(i2);
                if (Character.isISOControl(l2)) {
                    if (l2 < 16) {
                        str2 = "\\0";
                    } else {
                        str2 = "\\";
                    }
                    stringBuffer.append(str2);
                    stringBuffer.append(Integer.toString(l2, 16));
                } else {
                    stringBuffer.append(l2);
                }
                i2++;
            }
            stringBuffer.append("}{");
        }
        int i3 = this.f6062f;
        int i4 = 0;
        while (i3 < this.g) {
            char l3 = (char) l(i3);
            if (Character.isISOControl(l3)) {
                if (l3 < 16) {
                    str = "\\0";
                } else {
                    str = "\\";
                }
                stringBuffer.append(str);
                stringBuffer.append(Integer.toString(l3, 16));
            } else {
                stringBuffer.append(l3);
            }
            int i5 = i4 + 1;
            if (i4 == 50 && this.g - i3 > 20) {
                stringBuffer.append(" ... ");
                i3 = this.g - 20;
            }
            i3++;
            i4 = i5;
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public final byte[] b() {
        int s2 = s();
        byte[] bArr = new byte[s2];
        byte[] p2 = p();
        if (p2 != null) {
            System.arraycopy(p2, this.f6062f, bArr, 0, s2);
        } else {
            o(this.f6062f, 0, bArr, s());
        }
        return bArr;
    }

    public void clear() {
        this.f6066p = -1;
        x(0);
        y(0);
    }

    public int e(InputStream inputStream, int i2) {
        byte[] p2 = p();
        int i3 = i();
        if (i3 <= i2) {
            i2 = i3;
        }
        if (p2 != null) {
            int read = inputStream.read(p2, this.g, i2);
            if (read > 0) {
                this.g += read;
            }
            return read;
        }
        int i4 = UserVerificationMethods.USER_VERIFY_ALL;
        if (i2 <= 1024) {
            i4 = i2;
        }
        byte[] bArr = new byte[i4];
        while (i2 > 0) {
            int read2 = inputStream.read(bArr, 0, i4);
            if (read2 < 0) {
                return -1;
            }
            int i5 = this.g;
            y(d(i5, 0, bArr, read2) + i5);
            i2 -= read2;
        }
        return 0;
    }

    public boolean equals(Object obj) {
        int i2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if ((this instanceof b) || (cVar instanceof b)) {
            return k(cVar);
        }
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
            if (l(i7) != cVar.l(i5)) {
                return false;
            }
            i6 = i7;
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [W1.a, W1.j] */
    public c f(int i2, int i3) {
        int i4;
        j jVar = this.f6068r;
        if (jVar == null) {
            int i5 = i3 + i2;
            if (j()) {
                i4 = 1;
            } else {
                i4 = 2;
            }
            ? aVar = new a(2, true ^ r());
            aVar.f6075t = c();
            aVar.y(i5);
            aVar.x(i2);
            aVar.f6066p = -1;
            aVar.f6060c = i4;
            this.f6068r = aVar;
        } else {
            jVar.D(c());
            j jVar2 = this.f6068r;
            jVar2.f6066p = -1;
            jVar2.x(0);
            this.f6068r.y(i3 + i2);
            this.f6068r.x(i2);
        }
        return this.f6068r;
    }

    public byte get() {
        int i2 = this.f6062f;
        this.f6062f = i2 + 1;
        return l(i2);
    }

    public final boolean h() {
        if (this.g > this.f6062f) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (!(this.f6063i != 0 && this.f6064j == this.f6062f && this.f6065o == this.g)) {
            int i2 = this.f6062f;
            byte[] p2 = p();
            if (p2 != null) {
                int i3 = this.g;
                while (true) {
                    int i4 = i3 - 1;
                    if (i3 <= i2) {
                        break;
                    }
                    byte b3 = p2[i4];
                    if (97 <= b3 && b3 <= 122) {
                        b3 = (byte) (b3 - 32);
                    }
                    this.f6063i = (this.f6063i * 31) + b3;
                    i3 = i4;
                }
            } else {
                int i5 = this.g;
                while (true) {
                    int i6 = i5 - 1;
                    if (i5 <= i2) {
                        break;
                    }
                    byte l2 = l(i6);
                    if (97 <= l2 && l2 <= 122) {
                        l2 = (byte) (l2 - 32);
                    }
                    this.f6063i = (this.f6063i * 31) + l2;
                    i5 = i6;
                }
            }
            if (this.f6063i == 0) {
                this.f6063i = -1;
            }
            this.f6064j = this.f6062f;
            this.f6065o = this.g;
        }
        return this.f6063i;
    }

    public int i() {
        return a() - this.g;
    }

    public boolean j() {
        if (this.f6060c <= 1) {
            return true;
        }
        return false;
    }

    public boolean k(c cVar) {
        int i2;
        if (cVar == this) {
            return true;
        }
        a aVar = (a) cVar;
        if (aVar.s() != s()) {
            return false;
        }
        int i3 = this.f6063i;
        if (i3 != 0 && (i2 = aVar.f6063i) != 0 && i3 != i2) {
            return false;
        }
        int i4 = this.f6062f;
        int i5 = aVar.g;
        byte[] p2 = p();
        byte[] p3 = aVar.p();
        if (p2 != null && p3 != null) {
            int i6 = this.g;
            while (true) {
                int i7 = i6 - 1;
                if (i6 <= i4) {
                    break;
                }
                byte b3 = p2[i7];
                i5--;
                byte b4 = p3[i5];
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
                byte l2 = l(i9);
                i5--;
                byte l3 = aVar.l(i5);
                if (l2 != l3) {
                    if (97 <= l2 && l2 <= 122) {
                        l2 = (byte) (l2 - 32);
                    }
                    if (97 <= l3 && l3 <= 122) {
                        l3 = (byte) (l3 - 32);
                    }
                    if (l2 != l3) {
                        return false;
                    }
                }
                i8 = i9;
            }
        }
        return true;
    }

    public boolean q() {
        return this.f6061d;
    }

    public final boolean r() {
        if (this.f6060c <= 0) {
            return true;
        }
        return false;
    }

    public final int s() {
        return this.g - this.f6062f;
    }

    public final void t() {
        this.f6066p = this.f6062f - 1;
    }

    public String toString() {
        if (!r()) {
            return new String(b(), 0, s());
        }
        if (this.f6067q == null) {
            this.f6067q = new String(b(), 0, s());
        }
        return this.f6067q;
    }

    public final int u(c cVar) {
        int i2 = this.g;
        int m2 = m(i2, cVar);
        y(i2 + m2);
        return m2;
    }

    public final int v(byte[] bArr) {
        int i2 = this.g;
        int d2 = d(i2, 0, bArr, bArr.length);
        y(i2 + d2);
        return d2;
    }

    public final void w(byte b3) {
        int i2 = this.g;
        n(b3, i2);
        y(i2 + 1);
    }

    public void writeTo(OutputStream outputStream) {
        int i2;
        byte[] p2 = p();
        if (p2 != null) {
            outputStream.write(p2, this.f6062f, s());
        } else {
            int s2 = s();
            int i3 = UserVerificationMethods.USER_VERIFY_ALL;
            if (s2 <= 1024) {
                i3 = s2;
            }
            byte[] bArr = new byte[i3];
            int i4 = this.f6062f;
            while (s2 > 0) {
                if (s2 > i3) {
                    i2 = i3;
                } else {
                    i2 = s2;
                }
                int o2 = o(i4, 0, bArr, i2);
                outputStream.write(bArr, 0, o2);
                i4 += o2;
                s2 -= o2;
            }
        }
        clear();
    }

    public final void x(int i2) {
        this.f6062f = i2;
        this.f6063i = 0;
    }

    public final void y(int i2) {
        this.g = i2;
        this.f6063i = 0;
    }

    public final int z(int i2) {
        if (s() < i2) {
            i2 = s();
        }
        x(this.f6062f + i2);
        return i2;
    }

    public c c() {
        return this;
    }
}
