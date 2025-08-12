package androidx.appcompat.widget;

import D.a;
import D.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.C0144b0;
import com.guruvashishta.brahmaved.R;
import e.C0310a;

public final class O extends J {

    /* renamed from: d  reason: collision with root package name */
    public final SeekBar f2309d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f2310e;

    /* renamed from: f  reason: collision with root package name */
    public ColorStateList f2311f = null;
    public PorterDuff.Mode g = null;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2312h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2313i = false;

    public O(SeekBar seekBar) {
        super(seekBar);
        this.f2309d = seekBar;
    }

    public final void a(AttributeSet attributeSet, int i2) {
        super.a(attributeSet, R.attr.seekBarStyle);
        SeekBar seekBar = this.f2309d;
        Context context = seekBar.getContext();
        int[] iArr = C0310a.g;
        m1 f2 = m1.f(context, attributeSet, iArr, R.attr.seekBarStyle, 0);
        C0144b0.n(seekBar, seekBar.getContext(), iArr, attributeSet, f2.f2451b, R.attr.seekBarStyle);
        Drawable c3 = f2.c(0);
        if (c3 != null) {
            seekBar.setThumb(c3);
        }
        Drawable b3 = f2.b(1);
        Drawable drawable = this.f2310e;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
        this.f2310e = b3;
        if (b3 != null) {
            b3.setCallback(seekBar);
            b.b(b3, seekBar.getLayoutDirection());
            if (b3.isStateful()) {
                b3.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        TypedArray typedArray = f2.f2451b;
        if (typedArray.hasValue(3)) {
            this.g = C0138y0.c(typedArray.getInt(3, -1), this.g);
            this.f2313i = true;
        }
        if (typedArray.hasValue(2)) {
            this.f2311f = f2.a(2);
            this.f2312h = true;
        }
        f2.g();
        c();
    }

    public final void c() {
        Drawable drawable = this.f2310e;
        if (drawable == null) {
            return;
        }
        if (this.f2312h || this.f2313i) {
            Drawable mutate = drawable.mutate();
            this.f2310e = mutate;
            if (this.f2312h) {
                a.h(mutate, this.f2311f);
            }
            if (this.f2313i) {
                a.i(this.f2310e, this.g);
            }
            if (this.f2310e.isStateful()) {
                this.f2310e.setState(this.f2309d.getDrawableState());
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f2310e != null) {
            SeekBar seekBar = this.f2309d;
            int max = seekBar.getMax();
            int i2 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f2310e.getIntrinsicWidth();
                int intrinsicHeight = this.f2310e.getIntrinsicHeight();
                int i3 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i2 = intrinsicHeight / 2;
                }
                this.f2310e.setBounds(-i3, -i2, i3, i2);
                float width = ((float) ((seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight())) / ((float) max);
                int save = canvas.save();
                canvas.translate((float) seekBar.getPaddingLeft(), (float) (seekBar.getHeight() / 2));
                for (int i4 = 0; i4 <= max; i4++) {
                    this.f2310e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
