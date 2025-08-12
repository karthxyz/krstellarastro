package com.google.android.material.carousel;

import android.view.View;
import androidx.recyclerview.widget.W;

public class FullScreenCarouselStrategy extends CarouselStrategy {
    public KeylineState onFirstChildMeasuredWithMargins(Carousel carousel, View view) {
        float containerHeight;
        int i2;
        int i3;
        W w2 = (W) view.getLayoutParams();
        if (carousel.isHorizontal()) {
            containerHeight = (float) carousel.getContainerWidth();
            i2 = w2.leftMargin;
            i3 = w2.rightMargin;
        } else {
            containerHeight = (float) carousel.getContainerHeight();
            i2 = w2.topMargin;
            i3 = w2.bottomMargin;
        }
        float f2 = (float) (i2 + i3);
        return CarouselStrategyHelper.createLeftAlignedKeylineState(view.getContext(), f2, containerHeight, new Arrangement(0, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, Math.min(containerHeight + f2, containerHeight), 1, containerHeight));
    }
}
