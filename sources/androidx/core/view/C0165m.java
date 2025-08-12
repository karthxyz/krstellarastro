package androidx.core.view;

import androidx.lifecycle.C0217k;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.r;
import f1.g;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.core.view.m  reason: case insensitive filesystem */
public final /* synthetic */ class C0165m implements r {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0171p f2948c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0220n f2949d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r f2950f;

    public /* synthetic */ C0165m(C0171p pVar, C0220n nVar, r rVar) {
        this.f2948c = pVar;
        this.f2949d = nVar;
        this.f2950f = rVar;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        C0219m mVar2;
        C0171p pVar = this.f2948c;
        pVar.getClass();
        C0219m.Companion.getClass();
        C0220n nVar = this.f2949d;
        g.e(nVar, "state");
        int ordinal = nVar.ordinal();
        if (ordinal == 2) {
            mVar2 = C0219m.ON_CREATE;
        } else if (ordinal == 3) {
            mVar2 = C0219m.ON_START;
        } else if (ordinal != 4) {
            mVar2 = null;
        } else {
            mVar2 = C0219m.ON_RESUME;
        }
        Runnable runnable = pVar.f2957a;
        CopyOnWriteArrayList copyOnWriteArrayList = pVar.f2958b;
        r rVar = this.f2950f;
        if (mVar == mVar2) {
            copyOnWriteArrayList.add(rVar);
            runnable.run();
        } else if (mVar == C0219m.ON_DESTROY) {
            pVar.d(rVar);
        } else if (mVar == C0217k.a(nVar)) {
            copyOnWriteArrayList.remove(rVar);
            runnable.run();
        }
    }
}
