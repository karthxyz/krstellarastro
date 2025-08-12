package com.google.android.material.internal;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

public class RectEvaluator implements TypeEvaluator<Rect> {
    private final Rect rect;

    public RectEvaluator(Rect rect2) {
        this.rect = rect2;
    }

    public Rect evaluate(float f2, Rect rect2, Rect rect3) {
        int i2 = rect2.left;
        int i3 = i2 + ((int) (((float) (rect3.left - i2)) * f2));
        int i4 = rect2.top;
        int i5 = i4 + ((int) (((float) (rect3.top - i4)) * f2));
        int i6 = rect2.right;
        int i7 = rect2.bottom;
        int i8 = i7 + ((int) (((float) (rect3.bottom - i7)) * f2));
        this.rect.set(i3, i5, i6 + ((int) (((float) (rect3.right - i6)) * f2)), i8);
        return this.rect;
    }
}
