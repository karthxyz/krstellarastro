package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.C0284y;
import androidx.transition.J;
import java.util.HashMap;

public class TextScale extends C0284y {
    private static final String PROPNAME_SCALE = "android:textscale:scale";

    private void captureValues(J j2) {
        View view = j2.f3796b;
        if (view instanceof TextView) {
            j2.f3795a.put(PROPNAME_SCALE, Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    public void captureEndValues(J j2) {
        captureValues(j2);
    }

    public void captureStartValues(J j2) {
        captureValues(j2);
    }

    public Animator createAnimator(ViewGroup viewGroup, J j2, J j3) {
        if (j2 == null || j3 == null || !(j2.f3796b instanceof TextView)) {
            return null;
        }
        View view = j3.f3796b;
        if (!(view instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) view;
        HashMap hashMap = j2.f3795a;
        HashMap hashMap2 = j3.f3795a;
        float f2 = 1.0f;
        float floatValue = hashMap.get(PROPNAME_SCALE) != null ? ((Float) hashMap.get(PROPNAME_SCALE)).floatValue() : 1.0f;
        if (hashMap2.get(PROPNAME_SCALE) != null) {
            f2 = ((Float) hashMap2.get(PROPNAME_SCALE)).floatValue();
        }
        if (floatValue == f2) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{floatValue, f2});
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(floatValue);
                textView.setScaleY(floatValue);
            }
        });
        return ofFloat;
    }
}
