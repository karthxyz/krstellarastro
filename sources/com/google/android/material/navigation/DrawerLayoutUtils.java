package com.google.android.material.navigation;

import C.d;
import T.c;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import com.google.android.material.animation.AnimationUtils;

public class DrawerLayoutUtils {
    private static final int DEFAULT_SCRIM_ALPHA = Color.alpha(DEFAULT_SCRIM_COLOR);
    private static final int DEFAULT_SCRIM_COLOR = -1728053248;

    private DrawerLayoutUtils() {
    }

    public static Animator.AnimatorListener getScrimCloseAnimatorListener(c cVar, View view) {
        return new AnimatorListenerAdapter(cVar, view) {
            final /* synthetic */ c val$drawerLayout;
            final /* synthetic */ View val$drawerView;

            {
                this.val$drawerView = r2;
            }

            public void onAnimationEnd(Animator animator) {
                throw null;
            }
        };
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.animation.ValueAnimator$AnimatorUpdateListener, java.lang.Object] */
    public static ValueAnimator.AnimatorUpdateListener getScrimCloseAnimatorUpdateListener(c cVar) {
        return new Object();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$getScrimCloseAnimatorUpdateListener$0(c cVar, ValueAnimator valueAnimator) {
        d.e(DEFAULT_SCRIM_COLOR, AnimationUtils.lerp(DEFAULT_SCRIM_ALPHA, 0, valueAnimator.getAnimatedFraction()));
        throw null;
    }
}
