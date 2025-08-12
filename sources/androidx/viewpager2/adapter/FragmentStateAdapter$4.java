package androidx.viewpager2.adapter;

import H0.C0016f0;
import android.os.Handler;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.r;

class FragmentStateAdapter$4 implements r {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Handler f4004c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f4005d;

    public FragmentStateAdapter$4(Handler handler, C0016f0 f0Var) {
        this.f4004c = handler;
        this.f4005d = f0Var;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        if (mVar == C0219m.ON_DESTROY) {
            this.f4004c.removeCallbacks(this.f4005d);
            tVar.getLifecycle().b(this);
        }
    }
}
