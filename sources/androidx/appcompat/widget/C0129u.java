package androidx.appcompat.widget;

import P.t;
import a.C0073a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* renamed from: androidx.appcompat.widget.u  reason: case insensitive filesystem */
public class C0129u extends Button implements t {
    private D mAppCompatEmojiTextHelper;
    private final C0127t mBackgroundTintHelper;
    private final C0107i0 mTextHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0129u(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        j1.a(context);
        i1.a(this, getContext());
        C0127t tVar = new C0127t(this);
        this.mBackgroundTintHelper = tVar;
        tVar.d(attributeSet, i2);
        C0107i0 i0Var = new C0107i0(this);
        this.mTextHelper = i0Var;
        i0Var.f(attributeSet, i2);
        i0Var.b();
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

    public int getAutoSizeMaxTextSize() {
        if (E1.f2275c) {
            return super.getAutoSizeMaxTextSize();
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            return Math.round(i0Var.f2427i.f2495e);
        }
        return -1;
    }

    public int getAutoSizeMinTextSize() {
        if (E1.f2275c) {
            return super.getAutoSizeMinTextSize();
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            return Math.round(i0Var.f2427i.f2494d);
        }
        return -1;
    }

    public int getAutoSizeStepGranularity() {
        if (E1.f2275c) {
            return super.getAutoSizeStepGranularity();
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            return Math.round(i0Var.f2427i.f2493c);
        }
        return -1;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        if (E1.f2275c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            return i0Var.f2427i.f2496f;
        }
        return new int[0];
    }

    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (!E1.f2275c) {
            C0107i0 i0Var = this.mTextHelper;
            if (i0Var != null) {
                return i0Var.f2427i.f2491a;
            }
            return 0;
        } else if (super.getAutoSizeTextType() == 1) {
            return 1;
        } else {
            return 0;
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0073a.C(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null && !E1.f2275c) {
            i0Var.f2427i.a();
        }
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null && !E1.f2275c && i0Var.f2427i.f()) {
            this.mTextHelper.f2427i.a();
        }
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().d(z2);
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(int i2, int i3, int i4, int i5) {
        if (E1.f2275c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
            return;
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.i(i2, i3, i4, i5);
        }
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        if (E1.f2275c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
            return;
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.j(iArr, i2);
        }
    }

    public void setAutoSizeTextTypeWithDefaults(int i2) {
        if (E1.f2275c) {
            super.setAutoSizeTextTypeWithDefaults(i2);
            return;
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.k(i2);
        }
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

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0073a.D(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().e(z2);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z2) {
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.f2420a.setAllCaps(z2);
        }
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.l(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m(mode);
        this.mTextHelper.b();
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.g(context, i2);
        }
    }

    public void setTextSize(int i2, float f2) {
        boolean z2 = E1.f2275c;
        if (z2) {
            super.setTextSize(i2, f2);
            return;
        }
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null && !z2) {
            C0124r0 r0Var = i0Var.f2427i;
            if (!r0Var.f()) {
                r0Var.g(i2, f2);
            }
        }
    }
}
