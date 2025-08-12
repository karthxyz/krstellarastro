package H1;

import K1.C0512d;
import android.support.v4.media.session.b;
import java.util.Locale;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final String f6014a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6015b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6016c;

    /* renamed from: d  reason: collision with root package name */
    public String f6017d;

    public d(String str, int i2, f fVar) {
        b.d("Port is invalid", i2 > 0 && i2 <= 65535);
        b.v(fVar, "Socket factory");
        this.f6014a = str.toLowerCase(Locale.ENGLISH);
        this.f6015b = i2;
        if (fVar instanceof e) {
            this.f6016c = true;
        } else if (fVar instanceof b) {
            this.f6016c = true;
            b bVar = (b) fVar;
        } else {
            this.f6016c = false;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f6014a.equals(dVar.f6014a) && this.f6015b == dVar.f6015b && this.f6016c == dVar.f6016c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return C0512d.s(C0512d.t(C0512d.s(17, this.f6015b), this.f6014a), this.f6016c ? 1 : 0);
    }

    public final String toString() {
        if (this.f6017d == null) {
            this.f6017d = this.f6014a + ':' + Integer.toString(this.f6015b);
        }
        return this.f6017d;
    }

    public d(String str, g gVar, int i2) {
        b.v(gVar, "Socket factory");
        b.d("Port is invalid", i2 > 0 && i2 <= 65535);
        this.f6014a = str.toLowerCase(Locale.ENGLISH);
        if (gVar instanceof c) {
            c cVar = (c) gVar;
            this.f6016c = true;
        } else {
            this.f6016c = false;
        }
        this.f6015b = i2;
    }
}
