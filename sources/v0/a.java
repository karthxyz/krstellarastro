package V0;

import f1.g;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class a implements ListIterator {

    /* renamed from: c  reason: collision with root package name */
    public final b f1812c;

    /* renamed from: d  reason: collision with root package name */
    public int f1813d;

    /* renamed from: f  reason: collision with root package name */
    public int f1814f = -1;

    public a(b bVar, int i2) {
        g.e(bVar, "list");
        this.f1812c = bVar;
        this.f1813d = i2;
    }

    public final void add(Object obj) {
        int i2 = this.f1813d;
        this.f1813d = i2 + 1;
        this.f1812c.add(i2, obj);
        this.f1814f = -1;
    }

    public final boolean hasNext() {
        if (this.f1813d < this.f1812c.f1817f) {
            return true;
        }
        return false;
    }

    public final boolean hasPrevious() {
        if (this.f1813d > 0) {
            return true;
        }
        return false;
    }

    public final Object next() {
        int i2 = this.f1813d;
        b bVar = this.f1812c;
        if (i2 < bVar.f1817f) {
            this.f1813d = i2 + 1;
            this.f1814f = i2;
            return bVar.f1815c[bVar.f1816d + i2];
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.f1813d;
    }

    public final Object previous() {
        int i2 = this.f1813d;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.f1813d = i3;
            this.f1814f = i3;
            b bVar = this.f1812c;
            return bVar.f1815c[bVar.f1816d + i3];
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.f1813d - 1;
    }

    public final void remove() {
        int i2 = this.f1814f;
        if (i2 != -1) {
            this.f1812c.b(i2);
            this.f1813d = this.f1814f;
            this.f1814f = -1;
            return;
        }
        throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
    }

    public final void set(Object obj) {
        int i2 = this.f1814f;
        if (i2 != -1) {
            this.f1812c.set(i2, obj);
            return;
        }
        throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
    }
}
