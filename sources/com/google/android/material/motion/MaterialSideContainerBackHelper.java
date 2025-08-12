package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.b;
import androidx.core.view.C0144b0;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import java.util.WeakHashMap;

public class MaterialSideContainerBackHelper extends MaterialBackAnimationHelper<View> {
    private final float maxScaleXDistanceGrow;
    private final float maxScaleXDistanceShrink;
    private final float maxScaleYDistance;

    public MaterialSideContainerBackHelper(View view) {
        super(view);
        Resources resources = view.getResources();
        this.maxScaleXDistanceShrink = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.maxScaleXDistanceGrow = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.maxScaleYDistance = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    private boolean checkAbsoluteGravity(int i2, int i3) {
        V v2 = this.view;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        if ((Gravity.getAbsoluteGravity(i2, v2.getLayoutDirection()) & i3) == i3) {
            return true;
        }
        return false;
    }

    private int getEdgeMargin(boolean z2) {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    public void cancelBackProgress() {
        if (super.onCancelBackProgress() != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(this.view, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(this.view, View.SCALE_Y, new float[]{1.0f})});
            V v2 = this.view;
            if (v2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v2;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(viewGroup.getChildAt(i2), View.SCALE_Y, new float[]{1.0f})});
                }
            }
            animatorSet.setDuration((long) this.cancelDuration);
            animatorSet.start();
        }
    }

    public void finishBackProgress(b bVar, final int i2, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        final boolean z2;
        if (bVar.f1941d == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean checkAbsoluteGravity = checkAbsoluteGravity(i2, 3);
        float scaleX = (this.view.getScaleX() * ((float) this.view.getWidth())) + ((float) getEdgeMargin(checkAbsoluteGravity));
        V v2 = this.view;
        Property property = View.TRANSLATION_X;
        if (checkAbsoluteGravity) {
            scaleX = -scaleX;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v2, property, new float[]{scaleX});
        if (animatorUpdateListener != null) {
            ofFloat.addUpdateListener(animatorUpdateListener);
        }
        ofFloat.setInterpolator(new Y.b());
        ofFloat.setDuration((long) AnimationUtils.lerp(this.hideDurationMax, this.hideDurationMin, bVar.f1940c));
        ofFloat.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                MaterialSideContainerBackHelper.this.view.setTranslationX(0.0f);
                MaterialSideContainerBackHelper.this.updateBackProgress(0.0f, z2, i2);
            }
        });
        if (animatorListener != null) {
            ofFloat.addListener(animatorListener);
        }
        ofFloat.start();
    }

    public void startBackProgress(b bVar) {
        super.onStartBackProgress(bVar);
    }

    public void updateBackProgress(float f2, boolean z2, int i2) {
        float interpolateProgress = interpolateProgress(f2);
        boolean checkAbsoluteGravity = checkAbsoluteGravity(i2, 3);
        boolean z3 = z2 == checkAbsoluteGravity;
        int width = this.view.getWidth();
        int height = this.view.getHeight();
        float f3 = (float) width;
        if (f3 > 0.0f) {
            float f4 = (float) height;
            if (f4 > 0.0f) {
                float f5 = this.maxScaleXDistanceShrink / f3;
                float f6 = this.maxScaleXDistanceGrow / f3;
                float f7 = this.maxScaleYDistance / f4;
                V v2 = this.view;
                if (checkAbsoluteGravity) {
                    f3 = 0.0f;
                }
                v2.setPivotX(f3);
                if (!z3) {
                    f6 = -f5;
                }
                float lerp = AnimationUtils.lerp(0.0f, f6, interpolateProgress);
                float f8 = lerp + 1.0f;
                this.view.setScaleX(f8);
                float lerp2 = 1.0f - AnimationUtils.lerp(0.0f, f7, interpolateProgress);
                this.view.setScaleY(lerp2);
                V v3 = this.view;
                if (v3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) v3;
                    for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                        View childAt = viewGroup.getChildAt(i3);
                        childAt.setPivotX(checkAbsoluteGravity ? (float) (childAt.getWidth() + (width - childAt.getRight())) : (float) (-childAt.getLeft()));
                        childAt.setPivotY((float) (-childAt.getTop()));
                        float f9 = z3 ? 1.0f - lerp : 1.0f;
                        float f10 = lerp2 != 0.0f ? (f8 / lerp2) * f9 : 1.0f;
                        childAt.setScaleX(f9);
                        childAt.setScaleY(f10);
                    }
                }
            }
        }
    }

    public void updateBackProgress(b bVar, int i2) {
        if (super.onUpdateBackProgress(bVar) != null) {
            updateBackProgress(bVar.f1940c, bVar.f1941d == 0, i2);
        }
    }
}
