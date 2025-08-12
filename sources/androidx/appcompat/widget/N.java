package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.guruvashishta.brahmaved.R;

public final class N extends SeekBar {

    /* renamed from: c  reason: collision with root package name */
    public final O f2308c;

    public N(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        i1.a(this, getContext());
        O o2 = new O(this);
        this.f2308c = o2;
        o2.a(attributeSet, R.attr.seekBarStyle);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        O o2 = this.f2308c;
        Drawable drawable = o2.f2310e;
        if (drawable != null && drawable.isStateful()) {
            SeekBar seekBar = o2.f2309d;
            if (drawable.setState(seekBar.getDrawableState())) {
                seekBar.invalidateDrawable(drawable);
            }
        }
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2308c.f2310e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f2308c.d(canvas);
    }
}
