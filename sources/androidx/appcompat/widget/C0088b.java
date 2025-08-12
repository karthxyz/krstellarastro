package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.appcompat.widget.b  reason: case insensitive filesystem */
public final class C0088b extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final ActionBarContainer f2398a;

    public C0088b(ActionBarContainer actionBarContainer) {
        this.f2398a = actionBarContainer;
    }

    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f2398a;
        if (actionBarContainer.f2191o) {
            Drawable drawable = actionBarContainer.f2190j;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.g;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f2189i;
        if (drawable3 != null && actionBarContainer.f2192p) {
            drawable3.draw(canvas);
        }
    }

    public final int getOpacity() {
        return 0;
    }

    public final void getOutline(Outline outline) {
        Drawable drawable;
        ActionBarContainer actionBarContainer = this.f2398a;
        if (!actionBarContainer.f2191o) {
            drawable = actionBarContainer.g;
            if (drawable == null) {
                return;
            }
        } else if (actionBarContainer.f2190j != null) {
            drawable = actionBarContainer.g;
        } else {
            return;
        }
        drawable.getOutline(outline);
    }

    public final void setAlpha(int i2) {
    }

    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
