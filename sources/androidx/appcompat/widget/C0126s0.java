package androidx.appcompat.widget;

import P.t;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* renamed from: androidx.appcompat.widget.s0  reason: case insensitive filesystem */
public final class C0126s0 extends ToggleButton implements t {

    /* renamed from: c  reason: collision with root package name */
    public final C0127t f2503c;

    /* renamed from: d  reason: collision with root package name */
    public final C0107i0 f2504d;

    /* renamed from: f  reason: collision with root package name */
    public D f2505f;

    public C0126s0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 16842827);
        i1.a(this, getContext());
        C0127t tVar = new C0127t(this);
        this.f2503c = tVar;
        tVar.d(attributeSet, 16842827);
        C0107i0 i0Var = new C0107i0(this);
        this.f2504d = i0Var;
        i0Var.f(attributeSet, 16842827);
        getEmojiTextViewHelper().c(attributeSet, 16842827);
    }

    private D getEmojiTextViewHelper() {
        if (this.f2505f == null) {
            this.f2505f = new D(this);
        }
        return this.f2505f;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0127t tVar = this.f2503c;
        if (tVar != null) {
            tVar.a();
        }
        C0107i0 i0Var = this.f2504d;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0127t tVar = this.f2503c;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0127t tVar = this.f2503c;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2504d.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2504d.e();
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().d(z2);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0127t tVar = this.f2503c;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0127t tVar = this.f2503c;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.f2504d;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.f2504d;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().e(z2);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0127t tVar = this.f2503c;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0127t tVar = this.f2503c;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0107i0 i0Var = this.f2504d;
        i0Var.l(colorStateList);
        i0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0107i0 i0Var = this.f2504d;
        i0Var.m(mode);
        i0Var.b();
    }
}
