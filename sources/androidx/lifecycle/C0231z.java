package androidx.lifecycle;

/* renamed from: androidx.lifecycle.z  reason: case insensitive filesystem */
public abstract class C0231z {

    /* renamed from: c  reason: collision with root package name */
    public final C f3483c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3484d;

    /* renamed from: f  reason: collision with root package name */
    public int f3485f = -1;
    public final /* synthetic */ A g;

    public C0231z(A a3, C c3) {
        this.g = a3;
        this.f3483c = c3;
    }

    public final void b(boolean z2) {
        int i2;
        boolean z3;
        boolean z4;
        if (z2 != this.f3484d) {
            this.f3484d = z2;
            if (z2) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            A a3 = this.g;
            int i3 = a3.f3395c;
            a3.f3395c = i2 + i3;
            if (!a3.f3396d) {
                a3.f3396d = true;
                while (true) {
                    try {
                        int i4 = a3.f3395c;
                        if (i3 == i4) {
                            break;
                        }
                        if (i3 != 0 || i4 <= 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (i3 <= 0 || i4 != 0) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z3) {
                            a3.f();
                        } else if (z4) {
                            a3.g();
                        }
                        i3 = i4;
                    } catch (Throwable th) {
                        a3.f3396d = false;
                        throw th;
                    }
                }
                a3.f3396d = false;
            }
            if (this.f3484d) {
                a3.c(this);
            }
        }
    }

    public void c() {
    }

    public boolean d(C0225t tVar) {
        return false;
    }

    public abstract boolean e();
}
