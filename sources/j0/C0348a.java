package j0;

import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.r;
import f1.g;

/* renamed from: j0.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0348a implements r {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0351d f5108c;

    public /* synthetic */ C0348a(C0351d dVar) {
        this.f5108c = dVar;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        boolean z2;
        C0351d dVar = this.f5108c;
        g.e(dVar, "this$0");
        if (mVar == C0219m.ON_START) {
            z2 = true;
        } else if (mVar == C0219m.ON_STOP) {
            z2 = false;
        } else {
            return;
        }
        dVar.f5114f = z2;
    }
}
