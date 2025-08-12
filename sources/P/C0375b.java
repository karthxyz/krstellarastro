package p;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: p.b  reason: case insensitive filesystem */
public final class C0375b implements Iterator {

    /* renamed from: c  reason: collision with root package name */
    public int f5261c;

    /* renamed from: d  reason: collision with root package name */
    public int f5262d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5263f;
    public final /* synthetic */ int g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f5264i;

    public C0375b(int i2) {
        this.f5261c = i2;
    }

    public final Object a(int i2) {
        switch (this.g) {
            case 0:
                return ((C0379f) this.f5264i).f(i2);
            case 1:
                return ((C0379f) this.f5264i).i(i2);
            default:
                return ((C0380g) this.f5264i).f5273d[i2];
        }
    }

    public final void b(int i2) {
        switch (this.g) {
            case 0:
                ((C0379f) this.f5264i).g(i2);
                return;
            case 1:
                ((C0379f) this.f5264i).g(i2);
                return;
            default:
                ((C0380g) this.f5264i).a(i2);
                return;
        }
    }

    public final boolean hasNext() {
        if (this.f5262d < this.f5261c) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            Object a3 = a(this.f5262d);
            this.f5262d++;
            this.f5263f = true;
            return a3;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.f5263f) {
            int i2 = this.f5262d - 1;
            this.f5262d = i2;
            b(i2);
            this.f5261c--;
            this.f5263f = false;
            return;
        }
        throw new IllegalStateException("Call next() before removing an element.".toString());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0375b(C0379f fVar, int i2) {
        this(fVar.f5282f);
        this.g = i2;
        this.f5264i = fVar;
        switch (i2) {
            case 1:
                this(fVar.f5282f);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0375b(C0380g gVar) {
        this(gVar.f5274f);
        this.g = 2;
        this.f5264i = gVar;
    }
}
