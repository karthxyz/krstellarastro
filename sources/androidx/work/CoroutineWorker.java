package androidx.work;

import W0.d;
import W0.i;
import a.C0073a;
import android.content.Context;
import f1.g;
import m1.C0541v;
import m1.V;
import r.l;
import t0.C0402G;
import t0.C0409e;
import t0.C0410f;
import t0.C0411g;
import t0.w;

public abstract class CoroutineWorker extends w {

    /* renamed from: e  reason: collision with root package name */
    public final WorkerParameters f4044e;

    /* renamed from: f  reason: collision with root package name */
    public final C0409e f4045f = C0409e.f5471f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        g.e(context, "appContext");
        g.e(workerParameters, "params");
        this.f4044e = workerParameters;
    }

    public final l a() {
        V b3 = C0541v.b();
        C0409e eVar = this.f4045f;
        eVar.getClass();
        return C0073a.q(C0402G.w(eVar, b3), new C0410f(this, (d) null));
    }

    public final l b() {
        C0409e eVar = C0409e.f5471f;
        i iVar = this.f4045f;
        if (g.a(iVar, eVar)) {
            iVar = this.f4044e.f4050d;
        }
        g.d(iVar, "if (coroutineContext != …rkerContext\n            }");
        return C0073a.q(iVar.l(C0541v.b()), new C0411g(this, (d) null));
    }

    public abstract Object c(d dVar);
}
