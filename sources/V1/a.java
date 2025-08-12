package V1;

import android.support.v4.media.session.b;
import java.io.Serializable;
import java.nio.CharBuffer;

public final class a implements CharSequence, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public char[] f6057c;

    /* renamed from: d  reason: collision with root package name */
    public int f6058d;

    public a(int i2) {
        b.u(i2, "Buffer capacity");
        this.f6057c = new char[i2];
    }

    public final void a(char c3) {
        int i2 = this.f6058d + 1;
        if (i2 > this.f6057c.length) {
            d(i2);
        }
        this.f6057c[this.f6058d] = c3;
        this.f6058d = i2;
    }

    public final void b(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i2 = this.f6058d + length;
        if (i2 > this.f6057c.length) {
            d(i2);
        }
        str.getChars(0, length, this.f6057c, this.f6058d);
        this.f6058d = i2;
    }

    public final void c(int i2) {
        if (i2 > 0) {
            int length = this.f6057c.length;
            int i3 = this.f6058d;
            if (i2 > length - i3) {
                d(i3 + i2);
            }
        }
    }

    public final char charAt(int i2) {
        return this.f6057c[i2];
    }

    public final void d(int i2) {
        char[] cArr = new char[Math.max(this.f6057c.length << 1, i2)];
        System.arraycopy(this.f6057c, 0, cArr, 0, this.f6058d);
        this.f6057c = cArr;
    }

    public final boolean isEmpty() {
        if (this.f6058d == 0) {
            return true;
        }
        return false;
    }

    public final int length() {
        return this.f6058d;
    }

    public final CharSequence subSequence(int i2, int i3) {
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(A.a.n(i2, "Negative beginIndex: "));
        } else if (i3 > this.f6058d) {
            throw new IndexOutOfBoundsException("endIndex: " + i3 + " > length: " + this.f6058d);
        } else if (i2 <= i3) {
            return CharBuffer.wrap(this.f6057c, i2, i3);
        } else {
            throw new IndexOutOfBoundsException(com.google.common.math.a.f("beginIndex: ", i2, i3, " > endIndex: "));
        }
    }

    public final String toString() {
        return new String(this.f6057c, 0, this.f6058d);
    }
}
