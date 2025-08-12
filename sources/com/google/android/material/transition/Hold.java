package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.J;
import androidx.transition.Y;

public final class Hold extends Y {
    public Animator onAppear(ViewGroup viewGroup, View view, J j2, J j3) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, J j2, J j3) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }
}
