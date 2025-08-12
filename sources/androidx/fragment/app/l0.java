package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

public final class l0 implements Transition.TransitionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3327a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3328b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3329c = null;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3330d = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3331e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3332f;
    public final /* synthetic */ n0 g;

    public l0(n0 n0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.g = n0Var;
        this.f3327a = obj;
        this.f3328b = arrayList;
        this.f3331e = obj2;
        this.f3332f = arrayList2;
    }

    public final void onTransitionCancel(Transition transition) {
    }

    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    public final void onTransitionPause(Transition transition) {
    }

    public final void onTransitionResume(Transition transition) {
    }

    public final void onTransitionStart(Transition transition) {
        n0 n0Var = this.g;
        Object obj = this.f3327a;
        if (obj != null) {
            n0Var.t(obj, this.f3328b, (ArrayList) null);
        }
        Object obj2 = this.f3329c;
        if (obj2 != null) {
            n0Var.t(obj2, this.f3330d, (ArrayList) null);
        }
        Object obj3 = this.f3331e;
        if (obj3 != null) {
            n0Var.t(obj3, this.f3332f, (ArrayList) null);
        }
    }
}
