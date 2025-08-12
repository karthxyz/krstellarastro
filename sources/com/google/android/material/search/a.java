package com.google.android.material.search;

import K.b;
import android.animation.Animator;
import com.google.android.material.animation.AnimatableView;

public final /* synthetic */ class a implements b, AnimatableView.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f4233a;

    public /* synthetic */ a(Object obj) {
        this.f4233a = obj;
    }

    public void onAnimationEnd() {
        ((Animator) this.f4233a).start();
    }

    public void onTouchExplorationStateChanged(boolean z2) {
        ((SearchBar) this.f4233a).lambda$new$0(z2);
    }
}
