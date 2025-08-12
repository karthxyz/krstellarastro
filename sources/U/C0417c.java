package u;

import com.google.common.math.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import s.f;
import s.g;
import v.C0452h;
import v.n;

/* renamed from: u.c  reason: case insensitive filesystem */
public final class C0417c {

    /* renamed from: a  reason: collision with root package name */
    public HashSet f5526a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f5527b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5528c;

    /* renamed from: d  reason: collision with root package name */
    public final d f5529d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5530e;

    /* renamed from: f  reason: collision with root package name */
    public C0417c f5531f;
    public int g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f5532h = Integer.MIN_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public g f5533i;

    public C0417c(d dVar, int i2) {
        this.f5529d = dVar;
        this.f5530e = i2;
    }

    public final void a(C0417c cVar, int i2) {
        b(cVar, i2, Integer.MIN_VALUE, false);
    }

    public final boolean b(C0417c cVar, int i2, int i3, boolean z2) {
        if (cVar == null) {
            j();
            return true;
        } else if (!z2 && !i(cVar)) {
            return false;
        } else {
            this.f5531f = cVar;
            if (cVar.f5526a == null) {
                cVar.f5526a = new HashSet();
            }
            HashSet hashSet = this.f5531f.f5526a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            this.g = i2;
            this.f5532h = i3;
            return true;
        }
    }

    public final void c(int i2, ArrayList arrayList, n nVar) {
        HashSet hashSet = this.f5526a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C0452h.b(((C0417c) it.next()).f5529d, i2, arrayList, nVar);
            }
        }
    }

    public final int d() {
        if (!this.f5528c) {
            return 0;
        }
        return this.f5527b;
    }

    public final int e() {
        C0417c cVar;
        if (this.f5529d.f5570g0 == 8) {
            return 0;
        }
        int i2 = this.f5532h;
        if (i2 == Integer.MIN_VALUE || (cVar = this.f5531f) == null || cVar.f5529d.f5570g0 != 8) {
            return this.g;
        }
        return i2;
    }

    public final C0417c f() {
        int i2 = this.f5530e;
        int d2 = f.d(i2);
        d dVar = this.f5529d;
        switch (d2) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return dVar.f5543K;
            case 2:
                return dVar.f5544L;
            case 3:
                return dVar.f5541I;
            case 4:
                return dVar.f5542J;
            default:
                throw new AssertionError(a.q(i2));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f5526a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C0417c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        if (this.f5531f != null) {
            return true;
        }
        return false;
    }

    public final boolean i(C0417c cVar) {
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (cVar == null) {
            return false;
        }
        int i2 = this.f5530e;
        d dVar = cVar.f5529d;
        int i3 = cVar.f5530e;
        if (i3 != i2) {
            switch (f.d(i2)) {
                case 0:
                case 7:
                case 8:
                    return false;
                case 1:
                case 3:
                    if (i3 == 2 || i3 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!(dVar instanceof h)) {
                        return z2;
                    }
                    if (z2 || i3 == 8) {
                        z4 = true;
                    }
                    return z4;
                case 2:
                case 4:
                    if (i3 == 3 || i3 == 5) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!(dVar instanceof h)) {
                        return z3;
                    }
                    if (z3 || i3 == 9) {
                        z4 = true;
                    }
                    return z4;
                case 5:
                    if (i3 == 2 || i3 == 4) {
                        return false;
                    }
                    return true;
                case 6:
                    if (i3 == 6 || i3 == 8 || i3 == 9) {
                        return false;
                    }
                    return true;
                default:
                    throw new AssertionError(a.q(i2));
            }
        } else if (i2 != 6 || (dVar.f5538E && this.f5529d.f5538E)) {
            return true;
        } else {
            return false;
        }
    }

    public final void j() {
        HashSet hashSet;
        C0417c cVar = this.f5531f;
        if (!(cVar == null || (hashSet = cVar.f5526a) == null)) {
            hashSet.remove(this);
            if (this.f5531f.f5526a.size() == 0) {
                this.f5531f.f5526a = null;
            }
        }
        this.f5526a = null;
        this.f5531f = null;
        this.g = 0;
        this.f5532h = Integer.MIN_VALUE;
        this.f5528c = false;
        this.f5527b = 0;
    }

    public final void k() {
        g gVar = this.f5533i;
        if (gVar == null) {
            this.f5533i = new g(1);
        } else {
            gVar.c();
        }
    }

    public final void l(int i2) {
        this.f5527b = i2;
        this.f5528c = true;
    }

    public final String toString() {
        return this.f5529d.f5572h0 + ":" + a.q(this.f5530e);
    }
}
