package com.google.android.material.carousel;

import android.view.View;
import androidx.recyclerview.widget.W;
import t0.C0402G;

public final class MultiBrowseCarouselStrategy extends CarouselStrategy {
    private static final int[] MEDIUM_COUNTS = {1, 0};
    private static final int[] SMALL_COUNTS = {1};
    private int keylineCount = 0;

    public boolean ensureArrangementFitsItemCount(Arrangement arrangement, int i2) {
        int itemCount = arrangement.getItemCount() - i2;
        boolean z2 = itemCount > 0 && (arrangement.smallCount > 0 || arrangement.mediumCount > 1);
        while (itemCount > 0) {
            int i3 = arrangement.smallCount;
            if (i3 > 0) {
                arrangement.smallCount = i3 - 1;
            } else {
                int i4 = arrangement.mediumCount;
                if (i4 > 1) {
                    arrangement.mediumCount = i4 - 1;
                }
            }
            itemCount--;
        }
        return z2;
    }

    public KeylineState onFirstChildMeasuredWithMargins(Carousel carousel, View view) {
        float containerHeight = (float) carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = (float) carousel.getContainerWidth();
        }
        W w2 = (W) view.getLayoutParams();
        float f2 = (float) (w2.topMargin + w2.bottomMargin);
        float measuredHeight = (float) view.getMeasuredHeight();
        if (carousel.isHorizontal()) {
            f2 = (float) (w2.leftMargin + w2.rightMargin);
            measuredHeight = (float) view.getMeasuredWidth();
        }
        float f3 = f2;
        float smallItemSizeMin = getSmallItemSizeMin() + f3;
        float max = Math.max(getSmallItemSizeMax() + f3, smallItemSizeMin);
        float min = Math.min(measuredHeight + f3, containerHeight);
        float e2 = C0402G.e((measuredHeight / 3.0f) + f3, smallItemSizeMin + f3, max + f3);
        float f4 = (min + e2) / 2.0f;
        int[] iArr = SMALL_COUNTS;
        if (containerHeight < 2.0f * smallItemSizeMin) {
            iArr = new int[]{0};
        }
        int[] iArr2 = MEDIUM_COUNTS;
        if (carousel.getCarouselAlignment() == 1) {
            iArr = CarouselStrategy.doubleCounts(iArr);
            iArr2 = CarouselStrategy.doubleCounts(iArr2);
        }
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int ceil = (int) Math.ceil((double) (containerHeight / min));
        int max2 = (ceil - ((int) Math.max(1.0d, Math.floor((double) (((containerHeight - (((float) CarouselStrategyHelper.maxValue(iArr4)) * f4)) - (((float) CarouselStrategyHelper.maxValue(iArr3)) * max)) / min))))) + 1;
        int[] iArr5 = new int[max2];
        for (int i2 = 0; i2 < max2; i2++) {
            iArr5[i2] = ceil - i2;
        }
        Arrangement findLowestCostArrangement = Arrangement.findLowestCostArrangement(containerHeight, e2, smallItemSizeMin, max, iArr3, f4, iArr4, min, iArr5);
        this.keylineCount = findLowestCostArrangement.getItemCount();
        if (ensureArrangementFitsItemCount(findLowestCostArrangement, carousel.getItemCount())) {
            findLowestCostArrangement = Arrangement.findLowestCostArrangement(containerHeight, e2, smallItemSizeMin, max, new int[]{findLowestCostArrangement.smallCount}, f4, new int[]{findLowestCostArrangement.mediumCount}, min, new int[]{findLowestCostArrangement.largeCount});
        }
        return CarouselStrategyHelper.createKeylineState(view.getContext(), f3, containerHeight, findLowestCostArrangement, carousel.getCarouselAlignment());
    }

    public boolean shouldRefreshKeylineState(Carousel carousel, int i2) {
        return (i2 < this.keylineCount && carousel.getItemCount() >= this.keylineCount) || (i2 >= this.keylineCount && carousel.getItemCount() < this.keylineCount);
    }
}
