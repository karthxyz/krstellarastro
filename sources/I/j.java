package I;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1243a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1244b;

    public j(i iVar, boolean z2) {
        this.f1244b = iVar;
        this.f1243a = z2;
    }

    public boolean a() {
        return this.f1243a;
    }

    public boolean b(CharSequence charSequence, int i2) {
        if (charSequence == null || i2 < 0 || charSequence.length() - i2 < 0) {
            throw new IllegalArgumentException();
        }
        i iVar = (i) this.f1244b;
        if (iVar == null) {
            return a();
        }
        int a3 = iVar.a(charSequence, i2);
        if (a3 == 0) {
            return true;
        }
        if (a3 != 1) {
            return a();
        }
        return false;
    }

    public j(boolean z2, String str) {
        this.f1243a = z2;
        this.f1244b = str;
    }
}
