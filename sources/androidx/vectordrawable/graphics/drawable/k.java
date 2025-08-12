package androidx.vectordrawable.graphics.drawable;

import D.a;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

public abstract class k extends Drawable {

    /* renamed from: c  reason: collision with root package name */
    public Drawable f3894c;

    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            a.a(drawable, theme);
        }
    }

    public final void clearColorFilter() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.clearColorFilter();
        } else {
            super.clearColorFilter();
        }
    }

    public final Drawable getCurrent() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getCurrent() : super.getCurrent();
    }

    public final int getMinimumHeight() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getMinimumHeight() : super.getMinimumHeight();
    }

    public final int getMinimumWidth() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getMinimumWidth() : super.getMinimumWidth();
    }

    public final boolean getPadding(Rect rect) {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
    }

    public final int[] getState() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getState() : super.getState();
    }

    public final Region getTransparentRegion() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getTransparentRegion() : super.getTransparentRegion();
    }

    public final void jumpToCurrentState() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public boolean onLevelChange(int i2) {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.setLevel(i2) : super.onLevelChange(i2);
    }

    public final void setChangingConfigurations(int i2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setChangingConfigurations(i2);
        } else {
            super.setChangingConfigurations(i2);
        }
    }

    public final void setColorFilter(int i2, PorterDuff.Mode mode) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setColorFilter(i2, mode);
        } else {
            super.setColorFilter(i2, mode);
        }
    }

    public final void setFilterBitmap(boolean z2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setFilterBitmap(z2);
        }
    }

    public final void setHotspot(float f2, float f3) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            a.e(drawable, f2, f3);
        }
    }

    public final void setHotspotBounds(int i2, int i3, int i4, int i5) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            a.f(drawable, i2, i3, i4, i5);
        }
    }

    public final boolean setState(int[] iArr) {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.setState(iArr) : super.setState(iArr);
    }
}
