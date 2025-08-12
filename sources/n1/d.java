package n1;

import B0.b;
import W0.i;
import android.os.Handler;
import android.os.Looper;
import com.google.common.math.a;
import f1.g;
import java.util.concurrent.CancellationException;
import m1.C;
import m1.C0526f;
import m1.C0538s;
import m1.C0544y;
import m1.S;
import m1.r;
import r1.o;
import t1.C0570d;

public final class d extends r implements C0544y {
    private volatile d _immediate;

    /* renamed from: f  reason: collision with root package name */
    public final Handler f6458f;
    public final String g;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f6459i;

    /* renamed from: j  reason: collision with root package name */
    public final d f6460j;

    public d(Handler handler) {
        this(handler, (String) null, false);
    }

    public final void b(long j2, C0526f fVar) {
        b bVar = new b(fVar, 7, this, false);
        if (j2 > 4611686018427387903L) {
            j2 = 4611686018427387903L;
        }
        if (this.f6458f.postDelayed(bVar, j2)) {
            fVar.t(new c(0, this, bVar));
        } else {
            q(fVar.f6416i, bVar);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d) || ((d) obj).f6458f != this.f6458f) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f6458f);
    }

    public final void n(i iVar, Runnable runnable) {
        if (!this.f6458f.post(runnable)) {
            q(iVar, runnable);
        }
    }

    public final boolean p(i iVar) {
        if (!this.f6459i || !g.a(Looper.myLooper(), this.f6458f.getLooper())) {
            return true;
        }
        return false;
    }

    public final void q(i iVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        S s2 = (S) iVar.e(C0538s.f6442d);
        if (s2 != null) {
            s2.a(cancellationException);
        }
        C.f6374b.n(iVar, runnable);
    }

    public final String toString() {
        String str;
        d dVar;
        C0570d dVar2 = C.f6373a;
        d dVar3 = o.f6668a;
        if (this == dVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar3.f6460j;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            if (this == dVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str != null) {
            return str;
        }
        String str2 = this.g;
        if (str2 == null) {
            str2 = this.f6458f.toString();
        }
        if (this.f6459i) {
            return a.g(str2, ".immediate");
        }
        return str2;
    }

    public d(Handler handler, String str, boolean z2) {
        this.f6458f = handler;
        this.g = str;
        this.f6459i = z2;
        this._immediate = z2 ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, str, true);
            this._immediate = dVar;
        }
        this.f6460j = dVar;
    }
}
