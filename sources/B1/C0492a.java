package B1;

import E1.C0493a;
import E1.C0496d;
import G1.C0502b;
import H0.C0061u1;
import H1.f;
import H1.g;
import K1.C0512d;
import L1.C0513a;
import R1.b;
import R1.d;
import v1.C0574a;
import v1.j;
import x1.k;
import x1.n;

/* renamed from: B1.a  reason: case insensitive filesystem */
public class C0492a implements j, C0061u1, g, f, C0574a, C0496d, k, n, C0502b, C0493a, C0513a {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5995c;

    public C0492a(int i2) {
        int i3 = i2;
        this.f5995c = i3;
        switch (i3) {
            case 19:
                new d(1, (String[]) null);
                return;
            case 21:
                new d((String[]) null);
                return;
            case 23:
                new d(false, (String[]) null);
                return;
            case 28:
                new d(false, new C0513a[]{new C0492a(29, false), new C0492a(16, false), new C0492a(26, false), new C0492a(27, false), new b(2), new b(3), new b(0), new b(d.f6050d), new C0492a(24, false), new C0492a(25, false)});
                return;
            default:
                new C0492a(false, (String[]) null);
                return;
        }
    }

    public C0512d a() {
        return null;
    }

    public String c() {
        switch (this.f5995c) {
            case 15:
                return "domain";
            case 16:
                return "path";
            case 22:
                return "domain";
            case 24:
                return "commenturl";
            case 25:
                return "discard";
            case 26:
                return "domain";
            case 27:
                return "port";
            default:
                return "version";
        }
    }

    public int d(Object obj) {
        return ((H.j) obj).f321c;
    }

    public boolean e(Object obj) {
        return ((H.j) obj).f322d;
    }

    public void finalize() {
        switch (this.f5995c) {
            case 14:
                try {
                    throw null;
                } catch (Throwable th) {
                    super.finalize();
                    throw th;
                }
            default:
                super.finalize();
                return;
        }
    }

    public void shutdown() {
        throw null;
    }

    public String toString() {
        switch (this.f5995c) {
            case 17:
                return "best-match";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0492a(int i2, boolean z2) {
        this.f5995c = i2;
    }

    public C0492a(C0512d dVar) {
        this.f5995c = 13;
        android.support.v4.media.session.b.v(dVar, "Scheme registry");
    }

    public C0492a(boolean z2, String[] strArr) {
        boolean z3 = z2;
        this.f5995c = 17;
        new d(z3, new C0513a[]{new C0492a(29, false), new C0492a(16, false), new C0492a(26, false), new C0492a(27, false), new b(2), new b(3), new b(0), new C0492a(24, false), new C0492a(25, false)});
        new d(z3, new C0513a[]{new b(5), new C0492a(16, false), new C0492a(22, false), new b(2), new b(3), new b(0)});
        new d(new C0513a[]{new C0492a(15, false), new C0492a(16, false), new b(3), new b(0), new b(strArr != null ? (String[]) strArr.clone() : new String[]{"EEE, dd-MMM-yy HH:mm:ss z"})});
    }

    public void b(int i2, int i3, int i4) {
    }
}
