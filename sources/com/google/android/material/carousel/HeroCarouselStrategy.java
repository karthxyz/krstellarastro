package com.google.android.material.carousel;

import android.view.View;
import androidx.recyclerview.widget.W;
import t0.C0402G;

public class HeroCarouselStrategy extends CarouselStrategy {
    private static final int[] MEDIUM_COUNTS = {0, 1};
    private static final int[] SMALL_COUNTS = {1};
    private int keylineCount = 0;

    public KeylineState onFirstChildMeasuredWithMargins(Carousel carousel, View view) {
        int i2;
        int containerHeight = carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        }
        W w2 = (W) view.getLayoutParams();
        float f2 = (float) (w2.topMargin + w2.bottomMargin);
        float measuredWidth = (float) (view.getMeasuredWidth() * 2);
        if (carousel.isHorizontal()) {
            f2 = (float) (w2.leftMargin + w2.rightMargin);
            measuredWidth = (float) (view.getMeasuredHeight() * 2);
        }
        float smallItemSizeMin = getSmallItemSizeMin() + f2;
        float max = Math.max(getSmallItemSizeMax() + f2, smallItemSizeMin);
        float f3 = (float) containerHeight;
        float min = Math.min(measuredWidth + f2, f3);
        float e2 = C0402G.e((measuredWidth / 3.0f) + f2, smallItemSizeMin + f2, max + f2);
        float f4 = (min + e2) / 2.0f;
        int[] iArr = SMALL_COUNTS;
        int[] iArr2 = f3 < 2.0f * smallItemSizeMin ? new int[]{0} : iArr;
        int max2 = (int) Math.max(1.0d, Math.floor((double) ((f3 - (((float) CarouselStrategyHelper.maxValue(iArr)) * max)) / min)));
        int ceil = (((int) Math.ceil((double) (f3 / min))) - max2) + 1;
        int[] iArr3 = new int[ceil];
        for (int i3 = 0; i3 < ceil; i3++) {
            iArr3[i3] = max2 + i3;
        }
        int i4 = carousel.getCarouselAlignment() == 1 ? 1 : 0;
        int[] doubleCounts = i4 != 0 ? CarouselStrategy.doubleCounts(iArr2) : iArr2;
        int[] iArr4 = MEDIUM_COUNTS;
        if (i4 != 0) {
            iArr4 = CarouselStrategy.doubleCounts(iArr4);
        }
        int[] iArr5 = iArr3;
        Arrangement findLowestCostArrangement = Arrangement.findLowestCostArrangement(f3, e2, smallItemSizeMin, max, doubleCounts, f4, iArr4, min, iArr3);
        this.keylineCount = findLowestCostArrangement.getItemCount();
        if (findLowestCostArrangement.getItemCount() > carousel.getItemCount()) {
            findLowestCostArrangement = Arrangement.findLowestCostArrangement(f3, e2, smallItemSizeMin, max, iArr2, f4, MEDIUM_COUNTS, min, iArr5);
            i2 = 0;
        } else {
            i2 = i4;
        }
        return CarouselStrategyHelper.createKeylineState(view.getContext(), f2, f3, findLowestCostArrangement, i2);
    }

    public boolean shouldRefreshKeylineState(Carousel carousel, int i2) {
        if (carousel.getCarouselAlignment() == 1) {
            if (i2 >= this.keylineCount || carousel.getItemCount() < this.keylineCount) {
                return i2 >= this.keylineCount && carousel.getItemCount() < this.keylineCount;
            }
            return true;
        }
    }
}
