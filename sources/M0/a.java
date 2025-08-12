package M0;

public final class a extends f {

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1692b;

    /* renamed from: c  reason: collision with root package name */
    public final l f1693c;

    public a(boolean z2, l lVar) {
        this.f1692b = z2;
        this.f1693c = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f1692b == ((a) fVar).f1692b) {
            l lVar = this.f1693c;
            l lVar2 = ((a) fVar).f1693c;
            if (lVar == null) {
                if (lVar2 == null) {
                    return true;
                }
            } else if (lVar.equals(lVar2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3;
        if (this.f1692b) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i4 = (i2 ^ 1000003) * 1000003;
        l lVar = this.f1693c;
        if (lVar == null) {
            i3 = 0;
        } else {
            i3 = lVar.hashCode();
        }
        return i4 ^ i3;
    }

    public final String toString() {
        return "EndSpanOptions{sampleToLocalSpanStore=" + this.f1692b + ", status=" + this.f1693c + "}";
    }
}
