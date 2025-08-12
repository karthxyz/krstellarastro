package v1;

import android.support.v4.media.session.b;
import com.fasterxml.jackson.core.JsonPointer;
import java.io.Serializable;

public abstract class n implements Serializable, Cloneable {

    /* renamed from: c  reason: collision with root package name */
    public final String f6735c = "HTTP";

    /* renamed from: d  reason: collision with root package name */
    public final int f6736d;

    /* renamed from: f  reason: collision with root package name */
    public final int f6737f;

    public n(int i2, int i3) {
        b.u(i2, "Protocol minor version");
        this.f6736d = i2;
        b.u(i3, "Protocol minor version");
        this.f6737f = i3;
    }

    public final Object clone() {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f6735c.equals(nVar.f6735c) && this.f6736d == nVar.f6736d && this.f6737f == nVar.f6737f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f6735c.hashCode() ^ (this.f6736d * 100000)) ^ this.f6737f;
    }

    public final String toString() {
        return this.f6735c + JsonPointer.SEPARATOR + Integer.toString(this.f6736d) + '.' + Integer.toString(this.f6737f);
    }
}
