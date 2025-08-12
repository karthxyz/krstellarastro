package com.google.android.material.transition.platform;

import A.a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0144b0;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.WeakHashMap;

public final class SlideDistanceProvider implements VisibilityAnimatorProvider {
    private static final int DEFAULT_DISTANCE = -1;
    private int slideDistance = -1;
    private int slideEdge;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
    }

    public SlideDistanceProvider(int i2) {
        this.slideEdge = i2;
    }

    private static Animator createTranslationAppearAnimator(View view, View view2, int i2, int i3) {
        float f2;
        float f3;
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i2 == 3) {
            return createTranslationXAnimator(view2, ((float) i3) + translationX, translationX, translationX);
        }
        if (i2 == 5) {
            return createTranslationXAnimator(view2, translationX - ((float) i3), translationX, translationX);
        }
        if (i2 == 48) {
            return createTranslationYAnimator(view2, translationY - ((float) i3), translationY, translationY);
        }
        if (i2 == 80) {
            return createTranslationYAnimator(view2, ((float) i3) + translationY, translationY, translationY);
        }
        if (i2 == 8388611) {
            if (isRtl(view)) {
                f2 = ((float) i3) + translationX;
            } else {
                f2 = translationX - ((float) i3);
            }
            return createTranslationXAnimator(view2, f2, translationX, translationX);
        } else if (i2 == 8388613) {
            if (isRtl(view)) {
                f3 = translationX - ((float) i3);
            } else {
                f3 = ((float) i3) + translationX;
            }
            return createTranslationXAnimator(view2, f3, translationX, translationX);
        } else {
            throw new IllegalArgumentException(a.n(i2, "Invalid slide direction: "));
        }
    }

    private static Animator createTranslationDisappearAnimator(View view, View view2, int i2, int i3) {
        float f2;
        float f3;
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i2 == 3) {
            return createTranslationXAnimator(view2, translationX, translationX - ((float) i3), translationX);
        }
        if (i2 == 5) {
            return createTranslationXAnimator(view2, translationX, ((float) i3) + translationX, translationX);
        }
        if (i2 == 48) {
            return createTranslationYAnimator(view2, translationY, ((float) i3) + translationY, translationY);
        }
        if (i2 == 80) {
            return createTranslationYAnimator(view2, translationY, translationY - ((float) i3), translationY);
        }
        if (i2 == 8388611) {
            if (isRtl(view)) {
                f2 = translationX - ((float) i3);
            } else {
                f2 = ((float) i3) + translationX;
            }
            return createTranslationXAnimator(view2, translationX, f2, translationX);
        } else if (i2 == 8388613) {
            if (isRtl(view)) {
                f3 = ((float) i3) + translationX;
            } else {
                f3 = translationX - ((float) i3);
            }
            return createTranslationXAnimator(view2, translationX, f3, translationX);
        } else {
            throw new IllegalArgumentException(a.n(i2, "Invalid slide direction: "));
        }
    }

    private static Animator createTranslationXAnimator(final View view, float f2, float f3, final float f4) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{f2, f3})});
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setTranslationX(f4);
            }
        });
        return ofPropertyValuesHolder;
    }

    private static Animator createTranslationYAnimator(final View view, float f2, float f3, final float f4) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{f2, f3})});
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setTranslationY(f4);
            }
        });
        return ofPropertyValuesHolder;
    }

    private int getSlideDistanceOrDefault(Context context) {
        int i2 = this.slideDistance;
        return i2 != -1 ? i2 : context.getResources().getDimensionPixelSize(R.dimen.mtrl_transition_shared_axis_slide_distance);
    }

    private static boolean isRtl(View view) {
        WeakHashMap weakHashMap = C0144b0.f2916a;
        if (view.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public Animator createAppear(ViewGroup viewGroup, View view) {
        return createTranslationAppearAnimator(viewGroup, view, this.slideEdge, getSlideDistanceOrDefault(view.getContext()));
    }

    public Animator createDisappear(ViewGroup viewGroup, View view) {
        return createTranslationDisappearAnimator(viewGroup, view, this.slideEdge, getSlideDistanceOrDefault(view.getContext()));
    }

    public int getSlideDistance() {
        return this.slideDistance;
    }

    public int getSlideEdge() {
        return this.slideEdge;
    }

    public void setSlideDistance(int i2) {
        if (i2 >= 0) {
            this.slideDistance = i2;
            return;
        }
        throw new IllegalArgumentException("Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead.");
    }

    public void setSlideEdge(int i2) {
        this.slideEdge = i2;
    }
}
