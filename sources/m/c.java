package m;

import java.util.Map;

public final class c implements Map.Entry {

    /* renamed from: c  reason: collision with root package name */
    public final Object f5240c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f5241d;

    /* renamed from: f  reason: collision with root package name */
    public c f5242f;
    public c g;

    public c(Object obj, Object obj2) {
        this.f5240c = obj;
        this.f5241d = obj2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.f5240c.equals(cVar.f5240c) || !this.f5241d.equals(cVar.f5241d)) {
            return false;
        }
        return true;
    }

    public final Object getKey() {
        return this.f5240c;
    }

    public final Object getValue() {
        return this.f5241d;
    }

    public final int hashCode() {
        return this.f5240c.hashCode() ^ this.f5241d.hashCode();
    }

    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f5240c + "=" + this.f5241d;
    }
}
