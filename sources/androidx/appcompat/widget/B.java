package androidx.appcompat.widget;

import C.j;
import C0.s;
import P.r;
import P.t;
import V.i;
import a.C0073a;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.view.C0144b0;
import androidx.core.view.C0147d;
import androidx.core.view.C0151f;
import androidx.core.view.C0181z;

public class B extends EditText implements C0181z, t {
    private final C mAppCompatEmojiEditTextHelper;
    private final C0127t mBackgroundTintHelper;
    private final r mDefaultOnReceiveContentListener = new Object();
    private A mSuperCaller;
    private final C0092c0 mTextClassifierHelper;
    private final C0107i0 mTextHelper;

    /* JADX WARNING: type inference failed for: r1v4, types: [androidx.appcompat.widget.c0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v5, types: [P.r, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B(Context context, AttributeSet attributeSet, int i2) {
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
        ? obj = new Object();
        obj.f2401a = this;
        this.mTextClassifierHelper = obj;
        C c3 = new C(this);
        this.mAppCompatEmojiEditTextHelper = c3;
        c3.b(attributeSet, i2);
        initEmojiKeyListener(c3);
    }

    private A getSuperCaller() {
        if (this.mSuperCaller == null) {
            this.mSuperCaller = new A(this);
        }
        return this.mSuperCaller;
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

    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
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

    public void initEmojiKeyListener(C c3) {
        KeyListener keyListener = getKeyListener();
        c3.getClass();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener a3 = c3.a(keyListener);
            if (a3 != keyListener) {
                super.setKeyListener(a3);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
                super.setClickable(isClickable);
                super.setLongClickable(isLongClickable);
            }
        }
    }

    public boolean isEmojiCompatEnabled() {
        return ((i) ((s) this.mAppCompatEmojiEditTextHelper.f2259b.f101d).f190b).g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0055, code lost:
        if (r1 != null) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006a, code lost:
        if (r1 != null) goto L_0x0057;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0071  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r8) {
        /*
            r7 = this;
            android.view.inputmethod.InputConnection r0 = super.onCreateInputConnection(r8)
            androidx.appcompat.widget.i0 r1 = r7.mTextHelper
            r1.getClass()
            androidx.appcompat.widget.C0107i0.h(r7, r0, r8)
            a.C0073a.s(r0, r8, r7)
            if (r0 == 0) goto L_0x0077
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 > r2) goto L_0x0077
            java.lang.String[] r2 = androidx.core.view.C0144b0.g(r7)
            if (r2 == 0) goto L_0x0077
            java.lang.String r3 = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"
            java.lang.String r4 = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"
            r5 = 25
            if (r1 < r5) goto L_0x0029
            r8.contentMimeTypes = r2
            goto L_0x003e
        L_0x0029:
            android.os.Bundle r6 = r8.extras
            if (r6 != 0) goto L_0x0034
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            r8.extras = r6
        L_0x0034:
            android.os.Bundle r6 = r8.extras
            r6.putStringArray(r4, r2)
            android.os.Bundle r6 = r8.extras
            r6.putStringArray(r3, r2)
        L_0x003e:
            O.d r2 = new O.d
            r6 = 0
            r2.<init>(r7, r6)
            if (r1 < r5) goto L_0x004d
            O.e r1 = new O.e
            r1.<init>(r0, r2)
        L_0x004b:
            r0 = r1
            goto L_0x0077
        L_0x004d:
            java.lang.String[] r6 = O.c.f1728a
            if (r1 < r5) goto L_0x0059
            java.lang.String[] r1 = r8.contentMimeTypes
            if (r1 == 0) goto L_0x006d
        L_0x0057:
            r6 = r1
            goto L_0x006d
        L_0x0059:
            android.os.Bundle r1 = r8.extras
            if (r1 != 0) goto L_0x005e
            goto L_0x006d
        L_0x005e:
            java.lang.String[] r1 = r1.getStringArray(r4)
            if (r1 != 0) goto L_0x006a
            android.os.Bundle r1 = r8.extras
            java.lang.String[] r1 = r1.getStringArray(r3)
        L_0x006a:
            if (r1 == 0) goto L_0x006d
            goto L_0x0057
        L_0x006d:
            int r1 = r6.length
            if (r1 != 0) goto L_0x0071
            goto L_0x0077
        L_0x0071:
            O.f r1 = new O.f
            r1.<init>(r0, r2)
            goto L_0x004b
        L_0x0077:
            androidx.appcompat.widget.C r1 = r7.mAppCompatEmojiEditTextHelper
            V.b r8 = r1.c(r0, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.B.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30 && i2 < 33) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    public boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 31 && i2 >= 24 && dragEvent.getLocalState() == null && C0144b0.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3 && M.a(dragEvent, this, activity)) {
                return true;
            }
        }
        return super.onDragEvent(dragEvent);
    }

    public C0151f onReceiveContent(C0151f fVar) {
        return this.mDefaultOnReceiveContentListener.a(this, fVar);
    }

    public boolean onTextContextMenuItem(int i2) {
        ClipData clipData;
        j jVar;
        int i3;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31 || C0144b0.g(this) == null || (i2 != 16908322 && i2 != 16908337)) {
            return super.onTextContextMenuItem(i2);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (clipboardManager == null) {
            clipData = null;
        } else {
            clipData = clipboardManager.getPrimaryClip();
        }
        if (clipData != null && clipData.getItemCount() > 0) {
            if (i4 >= 31) {
                jVar = new j(clipData, 1);
            } else {
                C0147d dVar = new C0147d();
                dVar.f2923d = clipData;
                dVar.f2924f = 1;
                jVar = dVar;
            }
            if (i2 == 16908322) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            jVar.q(i3);
            C0144b0.k(this, jVar.build());
        }
        return true;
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

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0073a.D(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.mAppCompatEmojiEditTextHelper.d(z2);
    }

    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.mAppCompatEmojiEditTextHelper.a(keyListener));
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
}
