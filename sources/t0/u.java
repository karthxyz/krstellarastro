package t0;

public final class u extends v {

    /* renamed from: a  reason: collision with root package name */
    public final C0413i f5498a = C0413i.f5477b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        return this.f5498a.equals(((u) obj).f5498a);
    }

    public final int hashCode() {
        return this.f5498a.hashCode() + (u.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f5498a + '}';
    }
}
