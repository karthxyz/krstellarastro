package androidx.appcompat.widget;

import P.t;
import a.C0073a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import com.guruvashishta.brahmaved.R;
import t0.C0402G;

public final class H extends MultiAutoCompleteTextView implements t {
    public static final int[] g = {16843126};

    /* renamed from: c  reason: collision with root package name */
    public final C0127t f2290c;

    /* renamed from: d  reason: collision with root package name */
    public final C0107i0 f2291d;

    /* renamed from: f  reason: collision with root package name */
    public final C f2292f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public H(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        j1.a(context);
        i1.a(this, getContext());
        m1 f2 = m1.f(getContext(), attributeSet, g, R.attr.autoCompleteTextViewStyle, 0);
        if (f2.f2451b.hasValue(0)) {
            setDropDownBackgroundDrawable(f2.b(0));
        }
        f2.g();
        C0127t tVar = new C0127t(this);
        this.f2290c = tVar;
        tVar.d(attributeSet, R.attr.autoCompleteTextViewStyle);
        C0107i0 i0Var = new C0107i0(this);
        this.f2291d = i0Var;
        i0Var.f(attributeSet, R.attr.autoCompleteTextViewStyle);
        i0Var.b();
        C c3 = new C(this);
        this.f2292f = c3;
        c3.b(attributeSet, R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            boolean isClickable = isClickable();
            boolean isLongClickable = isLongClickable();
            int inputType = getInputType();
            KeyListener a3 = c3.a(keyListener);
            if (a3 != keyListener) {
                super.setKeyListener(a3);
                setRawInputType(inputType);
                setFocusable(isFocusable);
                setClickable(isClickable);
                setLongClickable(isLongClickable);
            }
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0127t tVar = this.f2290c;
        if (tVar != null) {
            tVar.a();
        }
        C0107i0 i0Var = this.f2291d;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0127t tVar = this.f2290c;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0127t tVar = this.f2290c;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2291d.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2291d.e();
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C0073a.s(onCreateInputConnection, editorInfo, this);
        return this.f2292f.c(onCreateInputConnection, editorInfo);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0127t tVar = this.f2290c;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0127t tVar = this.f2290c;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.f2291d;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.f2291d;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public void setDropDownBackgroundResource(int i2) {
        setDropDownBackgroundDrawable(C0402G.o(getContext(), i2));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f2292f.d(z2);
    }

    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f2292f.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0127t tVar = this.f2290c;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0127t tVar = this.f2290c;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0107i0 i0Var = this.f2291d;
        i0Var.l(colorStateList);
        i0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0107i0 i0Var = this.f2291d;
        i0Var.m(mode);
        i0Var.b();
    }

    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0107i0 i0Var = this.f2291d;
        if (i0Var != null) {
            i0Var.g(context, i2);
        }
    }
}
