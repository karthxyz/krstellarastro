package S1;

public abstract class a implements c {
    public final boolean r(String str, boolean z2) {
        Object h2 = h(str);
        if (h2 == null) {
            return z2;
        }
        return ((Boolean) h2).booleanValue();
    }

    public final int s(int i2, String str) {
        Object h2 = h(str);
        if (h2 == null) {
            return i2;
        }
        return ((Integer) h2).intValue();
    }
}
