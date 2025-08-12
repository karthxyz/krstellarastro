package com.google.android.material.resources;

import android.graphics.Typeface;

public abstract class TextAppearanceFontCallback {
    public abstract void onFontRetrievalFailed(int i2);

    public abstract void onFontRetrieved(Typeface typeface, boolean z2);
}
