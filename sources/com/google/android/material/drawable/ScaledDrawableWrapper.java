package com.google.android.material.drawable;

import android.graphics.drawable.Drawable;
import h.C0337f;

public class ScaledDrawableWrapper extends C0337f {
    private final int height;
    private final int width;

    public ScaledDrawableWrapper(Drawable drawable, int i2, int i3) {
        super(drawable);
        this.width = i2;
        this.height = i3;
    }

    public int getIntrinsicHeight() {
        return this.height;
    }

    public int getIntrinsicWidth() {
        return this.width;
    }
}
