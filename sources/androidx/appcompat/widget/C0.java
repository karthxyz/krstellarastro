package androidx.appcompat.widget;

import android.graphics.Canvas;
import h.C0337f;

public final class C0 extends C0337f {

    /* renamed from: c  reason: collision with root package name */
    public boolean f2260c;

    public final void draw(Canvas canvas) {
        if (this.f2260c) {
            super.draw(canvas);
        }
    }

    public final void setHotspot(float f2, float f3) {
        if (this.f2260c) {
            super.setHotspot(f2, f3);
        }
    }

    public final void setHotspotBounds(int i2, int i3, int i4, int i5) {
        if (this.f2260c) {
            super.setHotspotBounds(i2, i3, i4, i5);
        }
    }

    public final boolean setState(int[] iArr) {
        if (this.f2260c) {
            return super.setState(iArr);
        }
        return false;
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        if (this.f2260c) {
            return super.setVisible(z2, z3);
        }
        return false;
    }
}
