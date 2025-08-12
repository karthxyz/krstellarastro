package y0;

/* renamed from: y0.h  reason: case insensitive filesystem */
public final class C0481h {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5929a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5930b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5931c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5932d;

    public C0481h(boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f5929a = z2;
        this.f5930b = z3;
        this.f5931c = z4;
        this.f5932d = z5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (y0.C0481h) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof y0.C0481h
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            y0.h r5 = (y0.C0481h) r5
            boolean r1 = r5.f5929a
            boolean r3 = r4.f5929a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            boolean r1 = r4.f5930b
            boolean r3 = r5.f5930b
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            boolean r1 = r4.f5931c
            boolean r3 = r5.f5931c
            if (r1 == r3) goto L_0x0021
            return r2
        L_0x0021:
            boolean r1 = r4.f5932d
            boolean r5 = r5.f5932d
            if (r1 == r5) goto L_0x0028
            return r2
        L_0x0028:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.C0481h.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i2;
        int i3;
        int i4;
        int i5 = 1237;
        if (this.f5929a) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i6 = i2 * 31;
        if (this.f5930b) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i7 = (i6 + i3) * 31;
        if (this.f5931c) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int i8 = (i7 + i4) * 31;
        if (this.f5932d) {
            i5 = 1231;
        }
        return i8 + i5;
    }

    public final String toString() {
        return "NetworkState(isConnected=" + this.f5929a + ", isValidated=" + this.f5930b + ", isMetered=" + this.f5931c + ", isNotRoaming=" + this.f5932d + ')';
    }
}
