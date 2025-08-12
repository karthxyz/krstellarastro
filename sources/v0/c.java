package V0;

import f1.g;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class c implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public final e f1820c;

    /* renamed from: d  reason: collision with root package name */
    public int f1821d;

    /* renamed from: f  reason: collision with root package name */
    public int f1822f = -1;
    public final /* synthetic */ int g;

    public c(e eVar, int i2) {
        this.g = i2;
        g.e(eVar, "map");
        this.f1820c = eVar;
        a();
    }

    public final void a() {
        while (true) {
            int i2 = this.f1821d;
            e eVar = this.f1820c;
            if (i2 < eVar.f1829j && eVar.f1827f[i2] < 0) {
                this.f1821d = i2 + 1;
            } else {
                return;
            }
        }
    }

    public final boolean hasNext() {
        if (this.f1821d < this.f1820c.f1829j) {
            return true;
        }
        return false;
    }

    public final Object next() {
        switch (this.g) {
            case 0:
                int i2 = this.f1821d;
                e eVar = this.f1820c;
                if (i2 < eVar.f1829j) {
                    this.f1821d = i2 + 1;
                    this.f1822f = i2;
                    d dVar = new d(eVar, i2);
                    a();
                    return dVar;
                }
                throw new NoSuchElementException();
            case 1:
                int i3 = this.f1821d;
                e eVar2 = this.f1820c;
                if (i3 < eVar2.f1829j) {
                    this.f1821d = i3 + 1;
                    this.f1822f = i3;
                    Object obj = eVar2.f1825c[i3];
                    a();
                    return obj;
                }
                throw new NoSuchElementException();
            default:
                int i4 = this.f1821d;
                e eVar3 = this.f1820c;
                if (i4 < eVar3.f1829j) {
                    this.f1821d = i4 + 1;
                    this.f1822f = i4;
                    Object[] objArr = eVar3.f1826d;
                    g.b(objArr);
                    Object obj2 = objArr[this.f1822f];
                    a();
                    return obj2;
                }
                throw new NoSuchElementException();
        }
    }

    public final void remove() {
        if (this.f1822f != -1) {
            e eVar = this.f1820c;
            eVar.b();
            eVar.j(this.f1822f);
            this.f1822f = -1;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
    }
}
