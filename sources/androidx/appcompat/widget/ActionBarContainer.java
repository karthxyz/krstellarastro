package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.guruvashishta.brahmaved.R;
import e.C0310a;

public class ActionBarContainer extends FrameLayout {

    /* renamed from: c  reason: collision with root package name */
    public boolean f2186c;

    /* renamed from: d  reason: collision with root package name */
    public View f2187d;

    /* renamed from: f  reason: collision with root package name */
    public View f2188f;
    public Drawable g;

    /* renamed from: i  reason: collision with root package name */
    public Drawable f2189i;

    /* renamed from: j  reason: collision with root package name */
    public Drawable f2190j;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f2191o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2192p;

    /* renamed from: q  reason: collision with root package name */
    public final int f2193q;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C0088b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0310a.f4607a);
        boolean z2 = false;
        this.g = obtainStyledAttributes.getDrawable(0);
        this.f2189i = obtainStyledAttributes.getDrawable(2);
        this.f2193q = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f2191o = true;
            this.f2190j = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f2191o ? this.g == null && this.f2189i == null : this.f2190j == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.g;
        if (drawable != null && drawable.isStateful()) {
            this.g.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2189i;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2189i.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2190j;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f2190j.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return null;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.g;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2189i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2190j;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f2187d = findViewById(R.id.action_bar);
        this.f2188f = findViewById(R.id.action_context_bar);
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f2186c || super.onInterceptTouchEvent(motionEvent);
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3;
        Drawable drawable;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z2, i2, i3, i4, i5);
        if (this.f2191o) {
            Drawable drawable2 = this.f2190j;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                return;
            }
        } else {
            if (this.g != null) {
                if (this.f2187d.getVisibility() == 0) {
                    drawable = this.g;
                    left = this.f2187d.getLeft();
                    top = this.f2187d.getTop();
                    right = this.f2187d.getRight();
                    view = this.f2187d;
                } else {
                    View view2 = this.f2188f;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.g.setBounds(0, 0, 0, 0);
                        z3 = true;
                    } else {
                        drawable = this.g;
                        left = this.f2188f.getLeft();
                        top = this.f2188f.getTop();
                        right = this.f2188f.getRight();
                        view = this.f2188f;
                    }
                }
                drawable.setBounds(left, top, right, view.getBottom());
                z3 = true;
            } else {
                z3 = false;
            }
            this.f2192p = false;
            if (!z3) {
                return;
            }
        }
        invalidate();
    }

    public final void onMeasure(int i2, int i3) {
        int i4;
        if (this.f2187d == null && View.MeasureSpec.getMode(i3) == Integer.MIN_VALUE && (i4 = this.f2193q) >= 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i3)), Integer.MIN_VALUE);
        }
        super.onMeasure(i2, i3);
        if (this.f2187d != null) {
            View.MeasureSpec.getMode(i3);
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.g;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.g);
        }
        this.g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2187d;
            if (view != null) {
                this.g.setBounds(view.getLeft(), this.f2187d.getTop(), this.f2187d.getRight(), this.f2187d.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.f2191o ? this.g == null && this.f2189i == null : this.f2190j == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2190j;
        if (drawable3 != null) {
            drawable3.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f2190j);
        }
        this.f2190j = drawable;
        boolean z2 = this.f2191o;
        boolean z3 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z2 && (drawable2 = this.f2190j) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z2 ? this.g == null && this.f2189i == null : this.f2190j == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f2189i;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f2189i);
        }
        this.f2189i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2192p && this.f2189i != null) {
                throw null;
            }
        }
        boolean z2 = false;
        if (!this.f2191o ? this.g == null && this.f2189i == null : this.f2190j == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(C0096d1 d1Var) {
    }

    public void setTransitioning(boolean z2) {
        this.f2186c = z2;
        setDescendantFocusability(z2 ? 393216 : MediaHttpUploader.MINIMUM_CHUNK_SIZE);
    }

    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z2 = i2 == 0;
        Drawable drawable = this.g;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
        Drawable drawable2 = this.f2189i;
        if (drawable2 != null) {
            drawable2.setVisible(z2, false);
        }
        Drawable drawable3 = this.f2190j;
        if (drawable3 != null) {
            drawable3.setVisible(z2, false);
        }
    }

    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.g;
        boolean z2 = this.f2191o;
        return (drawable == drawable2 && !z2) || (drawable == this.f2189i && this.f2192p) || ((drawable == this.f2190j && z2) || super.verifyDrawable(drawable));
    }

    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i2) {
        if (i2 != 0) {
            return super.startActionModeForChild(view, callback, i2);
        }
        return null;
    }
}
