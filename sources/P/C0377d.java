package p;

import f1.g;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: p.d  reason: case insensitive filesystem */
public final class C0377d implements Iterator, Map.Entry {

    /* renamed from: c  reason: collision with root package name */
    public int f5266c;

    /* renamed from: d  reason: collision with root package name */
    public int f5267d = -1;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5268f;
    public final /* synthetic */ C0379f g;

    public C0377d(C0379f fVar) {
        this.g = fVar;
        this.f5266c = fVar.f5282f - 1;
    }

    public final boolean equals(Object obj) {
        if (!this.f5268f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        } else if (!(obj instanceof Map.Entry)) {
            return false;
        } else {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i2 = this.f5267d;
            C0379f fVar = this.g;
            if (!g.a(key, fVar.f(i2)) || !g.a(entry.getValue(), fVar.i(this.f5267d))) {
                return false;
            }
            return true;
        }
    }

    public final Object getKey() {
        if (this.f5268f) {
            return this.g.f(this.f5267d);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final Object getValue() {
        if (this.f5268f) {
            return this.g.i(this.f5267d);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final boolean hasNext() {
        if (this.f5267d < this.f5266c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        if (this.f5268f) {
            int i3 = this.f5267d;
            C0379f fVar = this.g;
            Object f2 = fVar.f(i3);
            Object i4 = fVar.i(this.f5267d);
            int i5 = 0;
            if (f2 == null) {
                i2 = 0;
            } else {
                i2 = f2.hashCode();
            }
            if (i4 != null) {
                i5 = i4.hashCode();
            }
            return i2 ^ i5;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final Object next() {
        if (hasNext()) {
            this.f5267d++;
            this.f5268f = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.f5268f) {
            this.g.g(this.f5267d);
            this.f5267d--;
            this.f5266c--;
            this.f5268f = false;
            return;
        }
        throw new IllegalStateException();
    }

    public final Object setValue(Object obj) {
        if (this.f5268f) {
            return this.g.h(this.f5267d, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
