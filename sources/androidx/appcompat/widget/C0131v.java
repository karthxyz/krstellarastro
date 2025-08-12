package androidx.appcompat.widget;

import P.s;
import P.t;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import t0.C0402G;

/* renamed from: androidx.appcompat.widget.v  reason: case insensitive filesystem */
public class C0131v extends CheckBox implements s, t {
    private D mAppCompatEmojiTextHelper;
    private final C0127t mBackgroundTintHelper;
    private final C0137y mCompoundButtonHelper;
    private final C0107i0 mTextHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0131v(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        j1.a(context);
        i1.a(this, getContext());
        C0137y yVar = new C0137y(this);
        this.mCompoundButtonHelper = yVar;
        yVar.b(attributeSet, i2);
        C0127t tVar = new C0127t(this);
        this.mBackgroundTintHelper = tVar;
        tVar.d(attributeSet, i2);
        C0107i0 i0Var = new C0107i0(this);
        this.mTextHelper = i0Var;
        i0Var.f(attributeSet, i2);
        getEmojiTextViewHelper().c(attributeSet, i2);
    }

    private D getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new D(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.a();
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C0137y yVar = this.mCompoundButtonHelper;
        if (yVar != null) {
            return yVar.f2549b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0137y yVar = this.mCompoundButtonHelper;
        if (yVar != null) {
            return yVar.f2550c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().d(z2);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setButtonDrawable(int i2) {
        setButtonDrawable(C0402G.o(getContext(), i2));
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.mTextHelper;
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
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0127t tVar = this.mBackgroundTintHelper;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0137y yVar = this.mCompoundButtonHelper;
        if (yVar != null) {
            yVar.f2549b = colorStateList;
            yVar.f2551d = true;
            yVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0137y yVar = this.mCompoundButtonHelper;
        if (yVar != null) {
            yVar.f2550c = mode;
            yVar.f2552e = true;
            yVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.l(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m(mode);
        this.mTextHelper.b();
    }

    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0137y yVar = this.mCompoundButtonHelper;
        if (yVar == null) {
            return;
        }
        if (yVar.f2553f) {
            yVar.f2553f = false;
            return;
        }
        yVar.f2553f = true;
        yVar.a();
    }
}
