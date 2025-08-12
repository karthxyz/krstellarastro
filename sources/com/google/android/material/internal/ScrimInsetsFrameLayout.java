package com.google.android.material.internal;

import C.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.C0144b0;
import androidx.core.view.C0179x;
import androidx.core.view.I0;
import androidx.core.view.L0;
import androidx.core.view.O;
import com.google.android.material.R;
import java.util.WeakHashMap;

public class ScrimInsetsFrameLayout extends FrameLayout {
    private boolean drawBottomInsetForeground;
    private boolean drawLeftInsetForeground;
    private boolean drawRightInsetForeground;
    private boolean drawTopInsetForeground;
    Drawable insetForeground;
    Rect insets;
    private Rect tempRect;

    public ScrimInsetsFrameLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.insets != null && this.insetForeground != null) {
            int save = canvas.save();
            canvas.translate((float) getScrollX(), (float) getScrollY());
            if (this.drawTopInsetForeground) {
                this.tempRect.set(0, 0, width, this.insets.top);
                this.insetForeground.setBounds(this.tempRect);
                this.insetForeground.draw(canvas);
            }
            if (this.drawBottomInsetForeground) {
                this.tempRect.set(0, height - this.insets.bottom, width, height);
                this.insetForeground.setBounds(this.tempRect);
                this.insetForeground.draw(canvas);
            }
            if (this.drawLeftInsetForeground) {
                Rect rect = this.tempRect;
                Rect rect2 = this.insets;
                rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
                this.insetForeground.setBounds(this.tempRect);
                this.insetForeground.draw(canvas);
            }
            if (this.drawRightInsetForeground) {
                Rect rect3 = this.tempRect;
                Rect rect4 = this.insets;
                rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
                this.insetForeground.setBounds(this.tempRect);
                this.insetForeground.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.insetForeground;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.insetForeground;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }

    public void onInsetsChanged(L0 l02) {
    }

    public void setDrawBottomInsetForeground(boolean z2) {
        this.drawBottomInsetForeground = z2;
    }

    public void setDrawLeftInsetForeground(boolean z2) {
        this.drawLeftInsetForeground = z2;
    }

    public void setDrawRightInsetForeground(boolean z2) {
        this.drawRightInsetForeground = z2;
    }

    public void setDrawTopInsetForeground(boolean z2) {
        this.drawTopInsetForeground = z2;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.insetForeground = drawable;
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.tempRect = new Rect();
        this.drawTopInsetForeground = true;
        this.drawBottomInsetForeground = true;
        this.drawLeftInsetForeground = true;
        this.drawRightInsetForeground = true;
        TypedArray obtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R.styleable.ScrimInsetsFrameLayout, i2, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.insetForeground = obtainStyledAttributes.getDrawable(R.styleable.ScrimInsetsFrameLayout_insetForeground);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        AnonymousClass1 r8 = new C0179x() {
            public L0 onApplyWindowInsets(View view, L0 l02) {
                ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
                if (scrimInsetsFrameLayout.insets == null) {
                    scrimInsetsFrameLayout.insets = new Rect();
                }
                ScrimInsetsFrameLayout.this.insets.set(l02.b(), l02.d(), l02.c(), l02.a());
                ScrimInsetsFrameLayout.this.onInsetsChanged(l02);
                ScrimInsetsFrameLayout scrimInsetsFrameLayout2 = ScrimInsetsFrameLayout.this;
                I0 i02 = l02.f2900a;
                boolean z2 = true;
                if ((!i02.j().equals(f.f92e)) && ScrimInsetsFrameLayout.this.insetForeground != null) {
                    z2 = false;
                }
                scrimInsetsFrameLayout2.setWillNotDraw(z2);
                ScrimInsetsFrameLayout scrimInsetsFrameLayout3 = ScrimInsetsFrameLayout.this;
                WeakHashMap weakHashMap = C0144b0.f2916a;
                scrimInsetsFrameLayout3.postInvalidateOnAnimation();
                return i02.c();
            }
        };
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u(this, r8);
    }
}
