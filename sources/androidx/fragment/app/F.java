package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.core.view.A;

public final class F extends AnimationSet implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final ViewGroup f3149c;

    /* renamed from: d  reason: collision with root package name */
    public final View f3150d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3151f;
    public boolean g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3152i = true;

    public F(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f3149c = viewGroup;
        this.f3150d = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    public final boolean getTransformation(long j2, Transformation transformation) {
        this.f3152i = true;
        if (this.f3151f) {
            return !this.g;
        }
        if (!super.getTransformation(j2, transformation)) {
            this.f3151f = true;
            A.a(this.f3149c, this);
        }
        return true;
    }

    public final void run() {
        boolean z2 = this.f3151f;
        ViewGroup viewGroup = this.f3149c;
        if (z2 || !this.f3152i) {
            viewGroup.endViewTransition(this.f3150d);
            this.g = true;
            return;
        }
        this.f3152i = false;
        viewGroup.post(this);
    }

    public final boolean getTransformation(long j2, Transformation transformation, float f2) {
        this.f3152i = true;
        if (this.f3151f) {
            return !this.g;
        }
        if (!super.getTransformation(j2, transformation, f2)) {
            this.f3151f = true;
            A.a(this.f3149c, this);
        }
        return true;
    }
}
