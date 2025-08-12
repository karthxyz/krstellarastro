package androidx.fragment.app;

import A.a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.fragment.app.e  reason: case insensitive filesystem */
public final class C0186e extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3268a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f3269b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f3270c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t0 f3271d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0191j f3272e;

    public C0186e(ViewGroup viewGroup, View view, boolean z2, t0 t0Var, C0191j jVar) {
        this.f3268a = viewGroup;
        this.f3269b = view;
        this.f3270c = z2;
        this.f3271d = t0Var;
        this.f3272e = jVar;
    }

    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f3268a;
        View view = this.f3269b;
        viewGroup.endViewTransition(view);
        boolean z2 = this.f3270c;
        t0 t0Var = this.f3271d;
        if (z2) {
            a.a(t0Var.f3359a, view);
        }
        this.f3272e.a();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animator from operation " + t0Var + " has ended.");
        }
    }
}
