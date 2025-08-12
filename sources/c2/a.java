package c2;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

public final class a extends Writer {

    /* renamed from: c  reason: collision with root package name */
    public byte[] f6317c = new byte[2048];

    /* renamed from: d  reason: collision with root package name */
    public int f6318d;

    /* renamed from: f  reason: collision with root package name */
    public b f6319f = null;
    public OutputStreamWriter g = null;

    public final void a(int i2) {
        int i3 = this.f6318d;
        int i4 = i3 + i2;
        byte[] bArr = this.f6317c;
        if (i4 > bArr.length) {
            byte[] bArr2 = new byte[(((bArr.length + i2) * 4) / 3)];
            System.arraycopy(bArr, 0, bArr2, 0, i3);
            this.f6317c = bArr2;
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.io.ByteArrayOutputStream, c2.b] */
    public final void b(char[] cArr, int i2, int i3) {
        b bVar = this.f6319f;
        if (bVar == null) {
            this.f6319f = new ByteArrayOutputStream(i3 * 2);
            this.g = new OutputStreamWriter(this.f6319f, o.f6355a);
        } else {
            bVar.reset();
        }
        this.g.write(cArr, i2, i3);
        this.g.flush();
        a(this.f6319f.getCount());
        System.arraycopy(this.f6319f.a(), 0, this.f6317c, this.f6318d, this.f6319f.getCount());
        this.f6318d = this.f6319f.getCount() + this.f6318d;
    }

    public final void write(String str) {
        if (str == null) {
            write("null", 0, 4);
            return;
        }
        int length = str.length();
        a(length);
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt < 0 || charAt > 127) {
                b(str.toCharArray(), i2, length - i2);
                return;
            }
            byte[] bArr = this.f6317c;
            int i3 = this.f6318d;
            this.f6318d = i3 + 1;
            bArr[i3] = (byte) charAt;
        }
    }

    public final void write(String str, int i2, int i3) {
        a(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i2 + i4;
            char charAt = str.charAt(i5);
            if (charAt < 0 || charAt > 127) {
                b(str.toCharArray(), i5, i3 - i4);
                return;
            }
            byte[] bArr = this.f6317c;
            int i6 = this.f6318d;
            this.f6318d = i6 + 1;
            bArr[i6] = (byte) charAt;
        }
    }

    public final void write(char[] cArr) {
        a(cArr.length);
        for (int i2 = 0; i2 < cArr.length; i2++) {
            char c3 = cArr[i2];
            if (c3 < 0 || c3 > 127) {
                b(cArr, i2, cArr.length - i2);
                return;
            }
            byte[] bArr = this.f6317c;
            int i3 = this.f6318d;
            this.f6318d = i3 + 1;
            bArr[i3] = (byte) c3;
        }
    }

    public final void write(char[] cArr, int i2, int i3) {
        a(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i2 + i4;
            char c3 = cArr[i5];
            if (c3 < 0 || c3 > 127) {
                b(cArr, i5, i3 - i4);
                return;
            }
            byte[] bArr = this.f6317c;
            int i6 = this.f6318d;
            this.f6318d = i6 + 1;
            bArr[i6] = (byte) c3;
        }
    }

    public final void close() {
    }

    public final void flush() {
    }
}
