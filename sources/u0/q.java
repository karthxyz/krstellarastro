package U0;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final int f1790a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1791b;

    public q(int i2, Object obj) {
        this.f1790a = i2;
        this.f1791b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (U0.q) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof U0.q
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            U0.q r5 = (U0.q) r5
            int r1 = r5.f1790a
            int r3 = r4.f1790a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            java.lang.Object r1 = r4.f1791b
            java.lang.Object r5 = r5.f1791b
            boolean r5 = f1.g.a(r1, r5)
            if (r5 != 0) goto L_0x001e
            return r2
        L_0x001e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U0.q.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i2;
        int i3 = this.f1790a * 31;
        Object obj = this.f1791b;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f1790a + ", value=" + this.f1791b + ')';
    }
}
