package androidx.fragment.app;

import A.a;
import android.util.Log;
import java.util.ArrayList;

public final class s0 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3355c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t0 f3356d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3357f;

    public /* synthetic */ s0(Object obj, t0 t0Var, int i2) {
        this.f3355c = i2;
        this.f3357f = obj;
        this.f3356d = t0Var;
    }

    public final void run() {
        switch (this.f3355c) {
            case 0:
                ArrayList arrayList = ((C0194m) this.f3357f).f3334b;
                t0 t0Var = this.f3356d;
                if (arrayList.contains(t0Var)) {
                    a.a(t0Var.f3359a, t0Var.f3361c.mView);
                    return;
                }
                return;
            case 1:
                C0194m mVar = (C0194m) this.f3357f;
                ArrayList arrayList2 = mVar.f3334b;
                t0 t0Var2 = this.f3356d;
                arrayList2.remove(t0Var2);
                mVar.f3335c.remove(t0Var2);
                return;
            default:
                ((C0193l) this.f3357f).a();
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Transition for operation " + this.f3356d + "has completed");
                    return;
                }
                return;
        }
    }
}
