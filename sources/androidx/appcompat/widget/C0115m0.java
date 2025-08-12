package androidx.appcompat.widget;

import C.k;
import I.g;
import I.h;
import P.m;
import P.p;
import P.t;
import a.C0073a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.b;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import com.google.common.math.a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import t0.C0402G;

/* renamed from: androidx.appcompat.widget.m0  reason: case insensitive filesystem */
public class C0115m0 extends TextView implements t {
    private final C0127t mBackgroundTintHelper;
    private D mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<h> mPrecomputedTextFuture;
    private C0109j0 mSuperCaller;
    private final C0092c0 mTextClassifierHelper;
    private final C0107i0 mTextHelper;

    public C0115m0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    private D getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new D(this);
        }
        return this.mEmojiTextViewHelper;
    }

    public final void c() {
        Future<h> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                a.n(future.get());
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                C0073a.o(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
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

    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public C0109j0 getSuperCaller() {
        C0109j0 qVar;
        if (this.mSuperCaller == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                qVar = new C0113l0(this);
            } else if (i2 >= 28) {
                qVar = new C0111k0(this);
            } else if (i2 >= 26) {
                qVar = new C0122q(this);
            }
            this.mSuperCaller = qVar;
        }
        return this.mSuperCaller;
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

    public CharSequence getText() {
        c();
        return super.getText();
    }

    public TextClassifier getTextClassifier() {
        C0092c0 c0Var;
        if (Build.VERSION.SDK_INT >= 28 || (c0Var = this.mTextClassifierHelper) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = c0Var.f2402b;
        if (textClassifier == null) {
            return C0089b0.a(c0Var.f2401a);
        }
        return textClassifier;
    }

    public g getTextMetricsParamsCompat() {
        return C0073a.o(this);
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        C0107i0.h(this, onCreateInputConnection, editorInfo);
        C0073a.s(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30 && i2 < 33 && onCheckIsTextEditor()) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null && !E1.f2275c) {
            i0Var.f2427i.a();
        }
    }

    public void onMeasure(int i2, int i3) {
        c();
        super.onMeasure(i2, i3);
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

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable o2 = i2 != 0 ? C0402G.o(context, i2) : null;
        Drawable o3 = i3 != 0 ? C0402G.o(context, i3) : null;
        Drawable o4 = i4 != 0 ? C0402G.o(context, i4) : null;
        if (i5 != 0) {
            drawable = C0402G.o(context, i5);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(o2, o3, o4, drawable);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable o2 = i2 != 0 ? C0402G.o(context, i2) : null;
        Drawable o3 = i3 != 0 ? C0402G.o(context, i3) : null;
        Drawable o4 = i4 != 0 ? C0402G.o(context, i4) : null;
        if (i5 != 0) {
            drawable = C0402G.o(context, i5);
        }
        setCompoundDrawablesWithIntrinsicBounds(o2, o3, o4, drawable);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.b();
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

    public void setFirstBaselineToTopHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i2);
        } else {
            C0073a.z(this, i2);
        }
    }

    public void setLastBaselineToBottomHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().a(i2);
        } else {
            C0073a.A(this, i2);
        }
    }

    public void setLineHeight(int i2) {
        C0073a.B(this, i2);
    }

    public void setPrecomputedText(h hVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        C0073a.o(this);
        throw null;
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

    public void setTextClassifier(TextClassifier textClassifier) {
        C0092c0 c0Var;
        if (Build.VERSION.SDK_INT >= 28 || (c0Var = this.mTextClassifierHelper) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0Var.f2402b = textClassifier;
        }
    }

    public void setTextFuture(Future<h> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(g gVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = gVar.f1239b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i2 = 1;
        if (!(textDirectionHeuristic2 == textDirectionHeuristic3 || textDirectionHeuristic2 == (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR))) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i2 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i2 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i2 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i2 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i2 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i2 = 7;
            }
        }
        setTextDirection(i2);
        getPaint().set(gVar.f1238a);
        m.e(this, gVar.f1240c);
        m.h(this, gVar.f1241d);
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

    public void setTypeface(Typeface typeface, int i2) {
        Typeface typeface2;
        if (!this.mIsSetTypefaceProcessing) {
            if (typeface == null || i2 <= 0) {
                typeface2 = null;
            } else {
                Context context = getContext();
                b bVar = k.f102a;
                if (context != null) {
                    typeface2 = Typeface.create(typeface, i2);
                } else {
                    throw new IllegalArgumentException("Context cannot be null");
                }
            }
            this.mIsSetTypefaceProcessing = true;
            if (typeface2 != null) {
                typeface = typeface2;
            }
            try {
                super.setTypeface(typeface, i2);
            } finally {
                this.mIsSetTypefaceProcessing = false;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [androidx.appcompat.widget.c0, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0115m0(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        j1.a(context);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        i1.a(this, getContext());
        C0127t tVar = new C0127t(this);
        this.mBackgroundTintHelper = tVar;
        tVar.d(attributeSet, i2);
        C0107i0 i0Var = new C0107i0(this);
        this.mTextHelper = i0Var;
        i0Var.f(attributeSet, i2);
        i0Var.b();
        ? obj = new Object();
        obj.f2401a = this;
        this.mTextClassifierHelper = obj;
        getEmojiTextViewHelper().c(attributeSet, i2);
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.mTextHelper;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public void setLineHeight(int i2, float f2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            getSuperCaller().d(i2, f2);
        } else if (i3 >= 34) {
            p.a(this, i2, f2);
        } else {
            C0073a.B(this, Math.round(TypedValue.applyDimension(i2, f2, getResources().getDisplayMetrics())));
        }
    }
}
