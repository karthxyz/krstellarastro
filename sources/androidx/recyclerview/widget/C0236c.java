package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.c  reason: case insensitive filesystem */
public final class C0236c {

    /* renamed from: a  reason: collision with root package name */
    public long f3578a = 0;

    /* renamed from: b  reason: collision with root package name */
    public C0236c f3579b;

    public final void a(int i2) {
        if (i2 >= 64) {
            C0236c cVar = this.f3579b;
            if (cVar != null) {
                cVar.a(i2 - 64);
                return;
            }
            return;
        }
        this.f3578a &= ~(1 << i2);
    }

    public final int b(int i2) {
        long j2;
        C0236c cVar = this.f3579b;
        if (cVar == null) {
            if (i2 >= 64) {
                j2 = this.f3578a;
            }
            j2 = this.f3578a & ((1 << i2) - 1);
        } else {
            if (i2 >= 64) {
                return Long.bitCount(this.f3578a) + cVar.b(i2 - 64);
            }
            j2 = this.f3578a & ((1 << i2) - 1);
        }
        return Long.bitCount(j2);
    }

    public final void c() {
        if (this.f3579b == null) {
            this.f3579b = new C0236c();
        }
    }

    public final boolean d(int i2) {
        if (i2 < 64) {
            return (this.f3578a & (1 << i2)) != 0;
        }
        c();
        return this.f3579b.d(i2 - 64);
    }

    public final void e(int i2, boolean z2) {
        if (i2 >= 64) {
            c();
            this.f3579b.e(i2 - 64, z2);
            return;
        }
        long j2 = this.f3578a;
        boolean z3 = (Long.MIN_VALUE & j2) != 0;
        long j3 = (1 << i2) - 1;
        this.f3578a = ((j2 & (~j3)) << 1) | (j2 & j3);
        if (z2) {
            h(i2);
        } else {
            a(i2);
        }
        if (z3 || this.f3579b != null) {
            c();
            this.f3579b.e(0, z3);
        }
    }

    public final boolean f(int i2) {
        if (i2 >= 64) {
            c();
            return this.f3579b.f(i2 - 64);
        }
        long j2 = 1 << i2;
        long j3 = this.f3578a;
        boolean z2 = (j3 & j2) != 0;
        long j4 = j3 & (~j2);
        this.f3578a = j4;
        long j5 = j2 - 1;
        this.f3578a = (j4 & j5) | Long.rotateRight((~j5) & j4, 1);
        C0236c cVar = this.f3579b;
        if (cVar != null) {
            if (cVar.d(0)) {
                h(63);
            }
            this.f3579b.f(0);
        }
        return z2;
    }

    public final void g() {
        this.f3578a = 0;
        C0236c cVar = this.f3579b;
        if (cVar != null) {
            cVar.g();
        }
    }

    public final void h(int i2) {
        if (i2 >= 64) {
            c();
            this.f3579b.h(i2 - 64);
            return;
        }
        this.f3578a |= 1 << i2;
    }

    public final String toString() {
        if (this.f3579b == null) {
            return Long.toBinaryString(this.f3578a);
        }
        return this.f3579b.toString() + "xx" + Long.toBinaryString(this.f3578a);
    }
}
