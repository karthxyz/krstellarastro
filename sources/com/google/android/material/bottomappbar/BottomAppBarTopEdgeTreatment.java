package com.google.android.material.bottomappbar;

import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;
import com.google.common.math.a;

public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private static final int ANGLE_LEFT = 180;
    private static final int ANGLE_UP = 270;
    private static final int ARC_HALF = 180;
    private static final int ARC_QUARTER = 90;
    private static final float ROUNDED_CORNER_FAB_OFFSET = 1.75f;
    private float cradleVerticalOffset;
    private float fabCornerSize = -1.0f;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float f2, float f3, float f4) {
        this.fabMargin = f2;
        this.roundedCornerRadius = f3;
        setCradleVerticalOffset(f4);
        this.horizontalOffset = 0.0f;
    }

    public float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    public void getEdgePath(float f2, float f3, float f4, ShapePath shapePath) {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13 = f2;
        float f14 = f4;
        ShapePath shapePath2 = shapePath;
        float f15 = this.fabDiameter;
        if (f15 == 0.0f) {
            shapePath2.lineTo(f13, 0.0f);
            return;
        }
        float f16 = ((this.fabMargin * 2.0f) + f15) / 2.0f;
        float f17 = f14 * this.roundedCornerRadius;
        float f18 = f3 + this.horizontalOffset;
        float e2 = a.e(1.0f, f14, f16, this.cradleVerticalOffset * f14);
        if (e2 / f16 >= 1.0f) {
            shapePath2.lineTo(f13, 0.0f);
            return;
        }
        float f19 = this.fabCornerSize;
        float f20 = f19 * f14;
        boolean z2 = f19 == -1.0f || Math.abs((f19 * 2.0f) - f15) < 0.1f;
        if (!z2) {
            f6 = ROUNDED_CORNER_FAB_OFFSET;
            f5 = 0.0f;
        } else {
            f5 = e2;
            f6 = 0.0f;
        }
        float f21 = f16 + f17;
        float f22 = f5 + f17;
        float sqrt = (float) Math.sqrt((double) ((f21 * f21) - (f22 * f22)));
        float f23 = f18 - sqrt;
        float f24 = f18 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan((double) (sqrt / f22)));
        float f25 = (90.0f - degrees) + f6;
        shapePath2.lineTo(f23, 0.0f);
        float f26 = f17 * 2.0f;
        float f27 = degrees;
        shapePath.addArc(f23 - f17, 0.0f, f23 + f17, f26, 270.0f, degrees);
        if (z2) {
            f8 = f18 - f16;
            f9 = (-f16) - f5;
            f7 = f18 + f16;
            f10 = f16 - f5;
            f12 = 180.0f - f25;
            f11 = (f25 * 2.0f) - 180.0f;
        } else {
            float f28 = this.fabMargin;
            float f29 = f20 * 2.0f;
            float f30 = f18 - f16;
            shapePath.addArc(f30, -(f20 + f28), f30 + f28 + f29, f28 + f20, 180.0f - f25, ((f25 * 2.0f) - 180.0f) / 2.0f);
            f7 = f18 + f16;
            float f31 = this.fabMargin;
            shapePath2.lineTo(f7 - ((f31 / 2.0f) + f20), f31 + f20);
            float f32 = this.fabMargin;
            f8 = f7 - (f29 + f32);
            f9 = -(f20 + f32);
            f10 = f32 + f20;
            f11 = f25 - 0.049804688f;
            f12 = 90.0f;
        }
        shapePath.addArc(f8, f9, f7, f10, f12, f11);
        shapePath.addArc(f24 - f17, 0.0f, f24 + f17, f26, 270.0f - f27, f27);
        shapePath2.lineTo(f13, 0.0f);
    }

    public float getFabCornerRadius() {
        return this.fabCornerSize;
    }

    public float getFabCradleMargin() {
        return this.fabMargin;
    }

    public float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    public float getFabDiameter() {
        return this.fabDiameter;
    }

    public float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    public void setCradleVerticalOffset(float f2) {
        if (f2 >= 0.0f) {
            this.cradleVerticalOffset = f2;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    public void setFabCornerSize(float f2) {
        this.fabCornerSize = f2;
    }

    public void setFabCradleMargin(float f2) {
        this.fabMargin = f2;
    }

    public void setFabCradleRoundedCornerRadius(float f2) {
        this.roundedCornerRadius = f2;
    }

    public void setFabDiameter(float f2) {
        this.fabDiameter = f2;
    }

    public void setHorizontalOffset(float f2) {
        this.horizontalOffset = f2;
    }
}
