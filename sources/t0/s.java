package t0;

public final class s extends v {

    /* renamed from: a  reason: collision with root package name */
    public final C0413i f5497a = C0413i.f5477b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        return this.f5497a.equals(((s) obj).f5497a);
    }

    public final int hashCode() {
        return this.f5497a.hashCode() + (s.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f5497a + '}';
    }
}
