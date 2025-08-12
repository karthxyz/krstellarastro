package W1;

public class j extends a {

    /* renamed from: t  reason: collision with root package name */
    public c f6075t;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j(W1.c r4) {
        /*
            r3 = this;
            W1.a r4 = (W1.a) r4
            boolean r0 = r4.r()
            r1 = 1
            r0 = r0 ^ r1
            r2 = 2
            r3.<init>(r2, r0)
            W1.c r0 = r4.c()
            r3.f6075t = r0
            int r0 = r4.g
            r3.y(r0)
            int r0 = r4.f6062f
            r3.x(r0)
            int r0 = r4.f6066p
            r3.f6066p = r0
            boolean r4 = r4.j()
            if (r4 == 0) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            r1 = r2
        L_0x0028:
            r3.f6060c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.j.<init>(W1.c):void");
    }

    public final void C(int i2, int i3) {
        int i4 = this.f6060c;
        this.f6060c = 2;
        x(0);
        y(i3);
        x(i2);
        this.f6066p = -1;
        this.f6060c = i4;
    }

    public final void D(c cVar) {
        int i2 = 2;
        this.f6060c = 2;
        this.f6075t = cVar.c();
        x(0);
        a aVar = (a) cVar;
        y(aVar.g);
        x(aVar.f6062f);
        this.f6066p = aVar.f6066p;
        if (cVar.j()) {
            i2 = 1;
        }
        this.f6060c = i2;
    }

    public final int a() {
        return this.f6075t.a();
    }

    public final c c() {
        return this.f6075t.c();
    }

    public final void clear() {
        this.f6066p = -1;
        x(0);
        y(((a) this.f6075t).f6062f);
        x(((a) this.f6075t).f6062f);
    }

    public final int d(int i2, int i3, byte[] bArr, int i4) {
        return this.f6075t.d(i2, i3, bArr, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj || (((obj instanceof c) && ((c) obj).equals(this)) || super.equals(obj))) {
            return true;
        }
        return false;
    }

    public final c f(int i2, int i3) {
        return this.f6075t.f(i2, i3);
    }

    public final boolean j() {
        return this.f6075t.j();
    }

    public final byte l(int i2) {
        return this.f6075t.l(i2);
    }

    public final int m(int i2, c cVar) {
        return this.f6075t.m(i2, cVar);
    }

    public final void n(byte b3, int i2) {
        this.f6075t.n(b3, i2);
    }

    public final int o(int i2, int i3, byte[] bArr, int i4) {
        return this.f6075t.o(i2, i3, bArr, i4);
    }

    public final byte[] p() {
        return this.f6075t.p();
    }

    public final boolean q() {
        return true;
    }

    public final String toString() {
        if (this.f6075t == null) {
            return "INVALID";
        }
        return super.toString();
    }

    public final void g() {
    }
}
