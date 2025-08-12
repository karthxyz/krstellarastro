package m1;

public final class E implements N {

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6375c;

    public E(boolean z2) {
        this.f6375c = z2;
    }

    public final c0 g() {
        return null;
    }

    public final boolean isActive() {
        return this.f6375c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (this.f6375c) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
