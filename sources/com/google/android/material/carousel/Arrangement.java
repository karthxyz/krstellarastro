package com.google.android.material.carousel;

import t0.C0402G;

final class Arrangement {
    private static final float MEDIUM_ITEM_FLEX_PERCENTAGE = 0.1f;
    final float cost;
    final int largeCount;
    float largeSize;
    int mediumCount;
    float mediumSize;
    final int priority;
    int smallCount;
    float smallSize;

    public Arrangement(int i2, float f2, float f3, float f4, int i3, float f5, int i4, float f6, int i5, float f7) {
        this.priority = i2;
        this.smallSize = C0402G.e(f2, f3, f4);
        this.smallCount = i3;
        this.mediumSize = f5;
        this.mediumCount = i4;
        this.largeSize = f6;
        this.largeCount = i5;
        fit(f7, f3, f4, f6);
        this.cost = cost(f6);
    }

    private float calculateLargeSize(float f2, int i2, float f3, int i3, int i4) {
        if (i2 <= 0) {
            f3 = 0.0f;
        }
        float f4 = ((float) i3) / 2.0f;
        return (f2 - ((((float) i2) + f4) * f3)) / (((float) i4) + f4);
    }

    private float cost(float f2) {
        if (!isValid()) {
            return Float.MAX_VALUE;
        }
        return Math.abs(f2 - this.largeSize) * ((float) this.priority);
    }

    public static Arrangement findLowestCostArrangement(float f2, float f3, float f4, float f5, int[] iArr, float f6, int[] iArr2, float f7, int[] iArr3) {
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        Arrangement arrangement = null;
        int i2 = 1;
        for (int i3 : iArr3) {
            int length = iArr5.length;
            int i4 = 0;
            while (i4 < length) {
                int i5 = iArr5[i4];
                int length2 = iArr4.length;
                int i6 = 0;
                while (i6 < length2) {
                    Arrangement arrangement2 = r8;
                    int i7 = i6;
                    int i8 = length2;
                    int i9 = i4;
                    int i10 = length;
                    Arrangement arrangement3 = new Arrangement(i2, f3, f4, f5, iArr4[i6], f6, i5, f7, i3, f2);
                    if (arrangement == null || arrangement2.cost < arrangement.cost) {
                        if (arrangement2.cost == 0.0f) {
                            return arrangement2;
                        }
                        arrangement = arrangement2;
                    }
                    i2++;
                    i6 = i7 + 1;
                    length2 = i8;
                    i4 = i9;
                    length = i10;
                }
                int i11 = length;
                i4++;
            }
        }
        return arrangement;
    }

    private void fit(float f2, float f3, float f4, float f5) {
        float space = f2 - getSpace();
        int i2 = this.smallCount;
        if (i2 > 0 && space > 0.0f) {
            float f6 = this.smallSize;
            this.smallSize = Math.min(space / ((float) i2), f4 - f6) + f6;
        } else if (i2 > 0 && space < 0.0f) {
            float f7 = this.smallSize;
            this.smallSize = Math.max(space / ((float) i2), f3 - f7) + f7;
        }
        int i3 = this.smallCount;
        float f8 = i3 > 0 ? this.smallSize : 0.0f;
        this.smallSize = f8;
        float calculateLargeSize = calculateLargeSize(f2, i3, f8, this.mediumCount, this.largeCount);
        this.largeSize = calculateLargeSize;
        float f9 = (this.smallSize + calculateLargeSize) / 2.0f;
        this.mediumSize = f9;
        int i4 = this.mediumCount;
        if (i4 > 0 && calculateLargeSize != f5) {
            float f10 = (f5 - calculateLargeSize) * ((float) this.largeCount);
            float min = Math.min(Math.abs(f10), f9 * MEDIUM_ITEM_FLEX_PERCENTAGE * ((float) i4));
            if (f10 > 0.0f) {
                this.mediumSize -= min / ((float) this.mediumCount);
                this.largeSize = (min / ((float) this.largeCount)) + this.largeSize;
                return;
            }
            this.mediumSize = (min / ((float) this.mediumCount)) + this.mediumSize;
            this.largeSize -= min / ((float) this.largeCount);
        }
    }

    private float getSpace() {
        return (this.smallSize * ((float) this.smallCount)) + (this.mediumSize * ((float) this.mediumCount)) + (this.largeSize * ((float) this.largeCount));
    }

    private boolean isValid() {
        int i2 = this.largeCount;
        if (i2 > 0 && this.smallCount > 0 && this.mediumCount > 0) {
            float f2 = this.largeSize;
            float f3 = this.mediumSize;
            return f2 > f3 && f3 > this.smallSize;
        } else if (i2 <= 0 || this.smallCount <= 0) {
            return true;
        } else {
            return this.largeSize > this.smallSize;
        }
    }

    public int getItemCount() {
        return this.smallCount + this.mediumCount + this.largeCount;
    }

    public String toString() {
        return "Arrangement [priority=" + this.priority + ", smallCount=" + this.smallCount + ", smallSize=" + this.smallSize + ", mediumCount=" + this.mediumCount + ", mediumSize=" + this.mediumSize + ", largeCount=" + this.largeCount + ", largeSize=" + this.largeSize + ", cost=" + this.cost + "]";
    }
}
