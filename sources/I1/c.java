package i1;

public final class c extends a {
    public static final c g = new a(1, 0, 1);

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        r3 = (i1.c) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof i1.c
            if (r0 == 0) goto L_0x0023
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x0013
            r0 = r3
            i1.c r0 = (i1.c) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0021
        L_0x0013:
            i1.c r3 = (i1.c) r3
            int r0 = r3.f5101c
            int r1 = r2.f5101c
            if (r1 != r0) goto L_0x0023
            int r3 = r3.f5102d
            int r0 = r2.f5102d
            if (r0 != r3) goto L_0x0023
        L_0x0021:
            r3 = 1
            goto L_0x0024
        L_0x0023:
            r3 = 0
        L_0x0024:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.c.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f5101c * 31) + this.f5102d;
    }

    public final boolean isEmpty() {
        if (this.f5101c > this.f5102d) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.f5101c + ".." + this.f5102d;
    }
}
