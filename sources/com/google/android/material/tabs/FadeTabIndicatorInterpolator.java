package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.animation.AnimationUtils;

class FadeTabIndicatorInterpolator extends TabIndicatorInterpolator {
    private static final float FADE_THRESHOLD = 0.5f;

    public void updateIndicatorForOffset(TabLayout tabLayout, View view, View view2, float f2, Drawable drawable) {
        int i2 = (f2 > FADE_THRESHOLD ? 1 : (f2 == FADE_THRESHOLD ? 0 : -1));
        if (i2 >= 0) {
            view = view2;
        }
        RectF calculateIndicatorWidthForTab = TabIndicatorInterpolator.calculateIndicatorWidthForTab(tabLayout, view);
        float lerp = i2 < 0 ? AnimationUtils.lerp(1.0f, 0.0f, 0.0f, FADE_THRESHOLD, f2) : AnimationUtils.lerp(0.0f, 1.0f, FADE_THRESHOLD, 1.0f, f2);
        drawable.setBounds((int) calculateIndicatorWidthForTab.left, drawable.getBounds().top, (int) calculateIndicatorWidthForTab.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (lerp * 255.0f));
    }
}
