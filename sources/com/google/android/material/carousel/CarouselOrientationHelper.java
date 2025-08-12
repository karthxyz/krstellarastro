package com.google.android.material.carousel;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.W;

abstract class CarouselOrientationHelper {
    final int orientation;

    private CarouselOrientationHelper(int i2) {
        this.orientation = i2;
    }

    private static CarouselOrientationHelper createHorizontalHelper(final CarouselLayoutManager carouselLayoutManager) {
        return new CarouselOrientationHelper(0) {
            public void containMaskWithinBounds(RectF rectF, RectF rectF2, RectF rectF3) {
                float f2 = rectF2.left;
                float f3 = rectF3.left;
                if (f2 < f3 && rectF2.right > f3) {
                    float f4 = f3 - f2;
                    rectF.left += f4;
                    rectF2.left += f4;
                }
                float f5 = rectF2.right;
                float f6 = rectF3.right;
                if (f5 > f6 && rectF2.left < f6) {
                    float f7 = f5 - f6;
                    rectF.right = Math.max(rectF.right - f7, rectF.left);
                    rectF2.right = Math.max(rectF2.right - f7, rectF2.left);
                }
            }

            public int getDecoratedCrossAxisMeasurement(View view) {
                W w2 = (W) view.getLayoutParams();
                return carouselLayoutManager.getDecoratedMeasuredHeight(view) + w2.topMargin + w2.bottomMargin;
            }

            public float getMaskMargins(W w2) {
                return (float) (w2.rightMargin + w2.leftMargin);
            }

            public RectF getMaskRect(float f2, float f3, float f4, float f5) {
                return new RectF(f5, 0.0f, f3 - f5, f2);
            }

            public int getParentBottom() {
                return carouselLayoutManager.getHeight() - carouselLayoutManager.getPaddingBottom();
            }

            public int getParentEnd() {
                return carouselLayoutManager.isLayoutRtl() ? getParentLeft() : getParentRight();
            }

            public int getParentLeft() {
                return 0;
            }

            public int getParentRight() {
                return carouselLayoutManager.getWidth();
            }

            public int getParentStart() {
                return carouselLayoutManager.isLayoutRtl() ? getParentRight() : getParentLeft();
            }

            public int getParentTop() {
                return carouselLayoutManager.getPaddingTop();
            }

            public void layoutDecoratedWithMargins(View view, int i2, int i3) {
                int parentTop = getParentTop();
                carouselLayoutManager.layoutDecoratedWithMargins(view, i2, parentTop, i3, parentTop + getDecoratedCrossAxisMeasurement(view));
            }

            public void moveMaskOnEdgeOutsideBounds(RectF rectF, RectF rectF2, RectF rectF3) {
                if (rectF2.right <= rectF3.left) {
                    float floor = ((float) Math.floor((double) rectF.right)) - 1.0f;
                    rectF.right = floor;
                    rectF.left = Math.min(rectF.left, floor);
                }
                if (rectF2.left >= rectF3.right) {
                    float ceil = ((float) Math.ceil((double) rectF.left)) + 1.0f;
                    rectF.left = ceil;
                    rectF.right = Math.max(ceil, rectF.right);
                }
            }

            public void offsetChild(View view, Rect rect, float f2, float f3) {
                view.offsetLeftAndRight((int) (f3 - (((float) rect.left) + f2)));
            }
        };
    }

    public static CarouselOrientationHelper createOrientationHelper(CarouselLayoutManager carouselLayoutManager, int i2) {
        if (i2 == 0) {
            return createHorizontalHelper(carouselLayoutManager);
        }
        if (i2 == 1) {
            return createVerticalHelper(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    private static CarouselOrientationHelper createVerticalHelper(final CarouselLayoutManager carouselLayoutManager) {
        return new CarouselOrientationHelper(1) {
            public void containMaskWithinBounds(RectF rectF, RectF rectF2, RectF rectF3) {
                float f2 = rectF2.top;
                float f3 = rectF3.top;
                if (f2 < f3 && rectF2.bottom > f3) {
                    float f4 = f3 - f2;
                    rectF.top += f4;
                    rectF3.top += f4;
                }
                float f5 = rectF2.bottom;
                float f6 = rectF3.bottom;
                if (f5 > f6 && rectF2.top < f6) {
                    float f7 = f5 - f6;
                    rectF.bottom = Math.max(rectF.bottom - f7, rectF.top);
                    rectF2.bottom = Math.max(rectF2.bottom - f7, rectF2.top);
                }
            }

            public int getDecoratedCrossAxisMeasurement(View view) {
                W w2 = (W) view.getLayoutParams();
                return carouselLayoutManager.getDecoratedMeasuredWidth(view) + w2.leftMargin + w2.rightMargin;
            }

            public float getMaskMargins(W w2) {
                return (float) (w2.topMargin + w2.bottomMargin);
            }

            public RectF getMaskRect(float f2, float f3, float f4, float f5) {
                return new RectF(0.0f, f4, f3, f2 - f4);
            }

            public int getParentBottom() {
                return carouselLayoutManager.getHeight();
            }

            public int getParentEnd() {
                return getParentBottom();
            }

            public int getParentLeft() {
                return carouselLayoutManager.getPaddingLeft();
            }

            public int getParentRight() {
                return carouselLayoutManager.getWidth() - carouselLayoutManager.getPaddingRight();
            }

            public int getParentStart() {
                return getParentTop();
            }

            public int getParentTop() {
                return 0;
            }

            public void layoutDecoratedWithMargins(View view, int i2, int i3) {
                int parentLeft = getParentLeft();
                carouselLayoutManager.layoutDecoratedWithMargins(view, parentLeft, i2, parentLeft + getDecoratedCrossAxisMeasurement(view), i3);
            }

            public void moveMaskOnEdgeOutsideBounds(RectF rectF, RectF rectF2, RectF rectF3) {
                if (rectF2.bottom <= rectF3.top) {
                    float floor = ((float) Math.floor((double) rectF.bottom)) - 1.0f;
                    rectF.bottom = floor;
                    rectF.top = Math.min(rectF.top, floor);
                }
                if (rectF2.top >= rectF3.bottom) {
                    float ceil = ((float) Math.ceil((double) rectF.top)) + 1.0f;
                    rectF.top = ceil;
                    rectF.bottom = Math.max(ceil, rectF.bottom);
                }
            }

            public void offsetChild(View view, Rect rect, float f2, float f3) {
                view.offsetTopAndBottom((int) (f3 - (((float) rect.top) + f2)));
            }
        };
    }

    public abstract void containMaskWithinBounds(RectF rectF, RectF rectF2, RectF rectF3);

    public abstract int getDecoratedCrossAxisMeasurement(View view);

    public abstract float getMaskMargins(W w2);

    public abstract RectF getMaskRect(float f2, float f3, float f4, float f5);

    public abstract int getParentBottom();

    public abstract int getParentEnd();

    public abstract int getParentLeft();

    public abstract int getParentRight();

    public abstract int getParentStart();

    public abstract int getParentTop();

    public abstract void layoutDecoratedWithMargins(View view, int i2, int i3);

    public abstract void moveMaskOnEdgeOutsideBounds(RectF rectF, RectF rectF2, RectF rectF3);

    public abstract void offsetChild(View view, Rect rect, float f2, float f3);
}
