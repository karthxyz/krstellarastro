package i1;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class b implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public final int f5104c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5105d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5106f;
    public int g;

    public b(int i2, int i3, int i4) {
        this.f5104c = i4;
        this.f5105d = i3;
        boolean z2 = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z2 = true;
        }
        this.f5106f = z2;
        this.g = !z2 ? i3 : i2;
    }

    public final int a() {
        int i2 = this.g;
        if (i2 != this.f5105d) {
            this.g = this.f5104c + i2;
        } else if (this.f5106f) {
            this.f5106f = false;
        } else {
            throw new NoSuchElementException();
        }
        return i2;
    }

    public final boolean hasNext() {
        return this.f5106f;
    }

    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
