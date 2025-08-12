package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: androidx.fragment.app.h  reason: case insensitive filesystem */
public final class C0189h implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t0 f3293a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3294b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3295c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0191j f3296d;

    public C0189h(View view, ViewGroup viewGroup, C0191j jVar, t0 t0Var) {
        this.f3293a = t0Var;
        this.f3294b = viewGroup;
        this.f3295c = view;
        this.f3296d = jVar;
    }

    public final void onAnimationEnd(Animation animation) {
        this.f3294b.post(new C0188g(this, 0));
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f3293a + " has ended.");
        }
    }

    public final void onAnimationRepeat(Animation animation) {
    }

    public final void onAnimationStart(Animation animation) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f3293a + " has reached onAnimationStart.");
        }
    }
}
