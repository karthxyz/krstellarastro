package Y1;

import W1.j;
import Z1.a;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;

public final class s extends InputStream {

    /* renamed from: c  reason: collision with root package name */
    public t f6186c;

    /* renamed from: d  reason: collision with root package name */
    public a f6187d;

    /* renamed from: f  reason: collision with root package name */
    public j f6188f;

    public final boolean a() {
        j jVar = this.f6188f;
        if (jVar.s() > 0) {
            return true;
        }
        t tVar = this.f6186c;
        if (tVar.f6201o <= 0) {
            return false;
        }
        a aVar = this.f6187d;
        if (aVar == null) {
            tVar.c();
        } else {
            do {
                try {
                    tVar.c();
                    if (jVar.s() != 0) {
                        break;
                    } else if (tVar.b(0)) {
                        break;
                    }
                } catch (IOException e2) {
                    aVar.a();
                    throw e2;
                }
            } while (!aVar.d());
        }
        if (jVar.s() > 0) {
            return true;
        }
        return false;
    }

    public final int available() {
        j jVar = this.f6188f;
        if (jVar != null && jVar.s() > 0) {
            return jVar.s();
        }
        this.f6187d.getClass();
        if (jVar == null) {
            return 0;
        }
        return jVar.s();
    }

    public final int read() {
        if (a()) {
            return this.f6188f.get() & UnsignedBytes.MAX_VALUE;
        }
        return -1;
    }

    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = -1;
        if (a()) {
            j jVar = this.f6188f;
            int i5 = jVar.f6062f;
            int s2 = jVar.s();
            if (s2 != 0) {
                if (i3 > s2) {
                    i3 = s2;
                }
                i4 = jVar.o(i5, i2, bArr, i3);
                if (i4 > 0) {
                    jVar.x(i5 + i4);
                }
            }
        }
        return i4;
    }
}
