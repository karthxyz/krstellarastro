package k1;

import K1.C0512d;
import W0.d;
import W0.i;
import W0.j;
import f1.g;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class c implements Iterator, d {

    /* renamed from: c  reason: collision with root package name */
    public int f5183c;

    /* renamed from: d  reason: collision with root package name */
    public Object f5184d;

    /* renamed from: f  reason: collision with root package name */
    public Iterator f5185f;
    public d g;

    public final RuntimeException a() {
        int i2 = this.f5183c;
        if (i2 == 4) {
            return new NoSuchElementException();
        }
        if (i2 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f5183c);
    }

    public final i g() {
        return j.f1848c;
    }

    public final boolean hasNext() {
        while (true) {
            int i2 = this.f5183c;
            if (i2 != 0) {
                if (i2 == 1) {
                    Iterator it = this.f5185f;
                    g.b(it);
                    if (it.hasNext()) {
                        this.f5183c = 2;
                        return true;
                    }
                    this.f5185f = null;
                } else if (i2 == 2 || i2 == 3) {
                    return true;
                } else {
                    if (i2 == 4) {
                        return false;
                    }
                    throw a();
                }
            }
            this.f5183c = 5;
            d dVar = this.g;
            g.b(dVar);
            this.g = null;
            dVar.i(T0.i.f1776a);
        }
    }

    public final void i(Object obj) {
        C0512d.G(obj);
        this.f5183c = 4;
    }

    public final Object next() {
        int i2 = this.f5183c;
        if (i2 == 0 || i2 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        } else if (i2 == 2) {
            this.f5183c = 1;
            Iterator it = this.f5185f;
            g.b(it);
            return it.next();
        } else if (i2 == 3) {
            this.f5183c = 0;
            Object obj = this.f5184d;
            this.f5184d = null;
            return obj;
        } else {
            throw a();
        }
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
