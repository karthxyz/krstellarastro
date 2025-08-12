package c2;

import com.google.common.base.Ascii;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final StringBuffer f6369a;

    /* renamed from: b  reason: collision with root package name */
    public int f6370b;

    /* renamed from: c  reason: collision with root package name */
    public int f6371c;

    public s() {
        this.f6369a = new StringBuffer();
    }

    public final void a(byte b3) {
        byte b4;
        byte b5;
        StringBuffer stringBuffer = this.f6369a;
        int i2 = this.f6370b;
        if (b3 >= 0) {
            if (i2 <= 0) {
                b4 = b3 & Ascii.DEL;
                stringBuffer.append((char) b4);
                return;
            }
        } else if (i2 == 0) {
            if ((b3 & 192) == 192) {
                if ((b3 & 224) == 192) {
                    this.f6370b = 1;
                    b5 = b3 & Ascii.US;
                } else if ((b3 & 240) == 224) {
                    this.f6370b = 2;
                    b5 = b3 & Ascii.SI;
                } else if ((b3 & 248) == 240) {
                    this.f6370b = 3;
                    b5 = b3 & 7;
                } else if ((b3 & 252) == 248) {
                    this.f6370b = 4;
                    b5 = b3 & 3;
                } else if ((b3 & 254) == 252) {
                    this.f6370b = 5;
                    b5 = b3 & 1;
                } else {
                    return;
                }
                this.f6371c = b5;
                return;
            }
        } else if ((b3 & 192) != 192) {
            b4 = (b3 & 63) | (this.f6371c << 6);
            this.f6371c = b4;
            int i3 = i2 - 1;
            this.f6370b = i3;
            if (i3 != 0) {
                return;
            }
            stringBuffer.append((char) b4);
            return;
        }
        stringBuffer.append('?');
        this.f6370b = 0;
        this.f6371c = 0;
    }

    public final void b() {
        this.f6369a.setLength(0);
        this.f6370b = 0;
        this.f6371c = 0;
    }

    public final String toString() {
        return this.f6369a.toString();
    }

    public s(int i2) {
        this.f6369a = new StringBuffer(i2);
    }
}
