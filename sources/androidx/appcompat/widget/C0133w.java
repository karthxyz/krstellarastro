package androidx.appcompat.widget;

import P.t;
import a.C0073a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import t0.C0402G;

/* renamed from: androidx.appcompat.widget.w  reason: case insensitive filesystem */
public final class C0133w extends CheckedTextView implements t {

    /* renamed from: c  reason: collision with root package name */
    public final C0135x f2520c = new C0135x(this);

    /* renamed from: d  reason: collision with root package name */
    public final C0127t f2521d;

    /* renamed from: f  reason: collision with root package name */
    public final C0107i0 f2522f;
    public D g;

    /* JADX INFO: finally extract failed */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Can't wrap try/catch for region: R(12:1|2|(2:6|7)|9|10|(1:14)|15|(1:17)|18|(1:20)|21|22) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0062 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0133w(android.content.Context r10, android.util.AttributeSet r11) {
        /*
            r9 = this;
            androidx.appcompat.widget.j1.a(r10)
            r6 = 2130968766(0x7f0400be, float:1.7546195E38)
            r9.<init>(r10, r11, r6)
            android.content.Context r10 = r9.getContext()
            androidx.appcompat.widget.i1.a(r9, r10)
            androidx.appcompat.widget.i0 r10 = new androidx.appcompat.widget.i0
            r10.<init>(r9)
            r9.f2522f = r10
            r10.f(r11, r6)
            r10.b()
            androidx.appcompat.widget.t r10 = new androidx.appcompat.widget.t
            r10.<init>(r9)
            r9.f2521d = r10
            r10.d(r11, r6)
            androidx.appcompat.widget.x r10 = new androidx.appcompat.widget.x
            r10.<init>(r9)
            r9.f2520c = r10
            android.content.Context r10 = r9.getContext()
            int[] r2 = e.C0310a.f4617l
            r7 = 0
            androidx.appcompat.widget.m1 r10 = androidx.appcompat.widget.m1.f(r10, r11, r2, r6, r7)
            android.content.res.TypedArray r8 = r10.f2451b
            android.content.Context r1 = r9.getContext()
            android.content.res.TypedArray r4 = r10.f2451b
            r0 = r9
            r3 = r11
            r5 = r6
            androidx.core.view.C0144b0.n(r0, r1, r2, r3, r4, r5)
            r0 = 1
            boolean r1 = r8.hasValue(r0)     // Catch:{ all -> 0x0060 }
            if (r1 == 0) goto L_0x0062
            int r0 = r8.getResourceId(r0, r7)     // Catch:{ all -> 0x0060 }
            if (r0 == 0) goto L_0x0062
            android.content.Context r1 = r9.getContext()     // Catch:{ NotFoundException -> 0x0062 }
            android.graphics.drawable.Drawable r0 = t0.C0402G.o(r1, r0)     // Catch:{ NotFoundException -> 0x0062 }
            r9.setCheckMarkDrawable((android.graphics.drawable.Drawable) r0)     // Catch:{ NotFoundException -> 0x0062 }
            goto L_0x0079
        L_0x0060:
            r11 = move-exception
            goto L_0x00a6
        L_0x0062:
            boolean r0 = r8.hasValue(r7)     // Catch:{ all -> 0x0060 }
            if (r0 == 0) goto L_0x0079
            int r0 = r8.getResourceId(r7, r7)     // Catch:{ all -> 0x0060 }
            if (r0 == 0) goto L_0x0079
            android.content.Context r1 = r9.getContext()     // Catch:{ all -> 0x0060 }
            android.graphics.drawable.Drawable r0 = t0.C0402G.o(r1, r0)     // Catch:{ all -> 0x0060 }
            r9.setCheckMarkDrawable((android.graphics.drawable.Drawable) r0)     // Catch:{ all -> 0x0060 }
        L_0x0079:
            r0 = 2
            boolean r1 = r8.hasValue(r0)     // Catch:{ all -> 0x0060 }
            if (r1 == 0) goto L_0x0087
            android.content.res.ColorStateList r0 = r10.a(r0)     // Catch:{ all -> 0x0060 }
            r9.setCheckMarkTintList(r0)     // Catch:{ all -> 0x0060 }
        L_0x0087:
            r0 = 3
            boolean r1 = r8.hasValue(r0)     // Catch:{ all -> 0x0060 }
            if (r1 == 0) goto L_0x009b
            r1 = -1
            int r0 = r8.getInt(r0, r1)     // Catch:{ all -> 0x0060 }
            r1 = 0
            android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C0138y0.c(r0, r1)     // Catch:{ all -> 0x0060 }
            r9.setCheckMarkTintMode(r0)     // Catch:{ all -> 0x0060 }
        L_0x009b:
            r10.g()
            androidx.appcompat.widget.D r10 = r9.getEmojiTextViewHelper()
            r10.c(r11, r6)
            return
        L_0x00a6:
            r10.g()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0133w.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private D getEmojiTextViewHelper() {
        if (this.g == null) {
            this.g = new D(this);
        }
        return this.g;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0107i0 i0Var = this.f2522f;
        if (i0Var != null) {
            i0Var.b();
        }
        C0127t tVar = this.f2521d;
        if (tVar != null) {
            tVar.a();
        }
        C0135x xVar = this.f2520c;
        if (xVar != null) {
            xVar.a();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0073a.C(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0127t tVar = this.f2521d;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0127t tVar = this.f2521d;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C0135x xVar = this.f2520c;
        if (xVar != null) {
            return xVar.f2543b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0135x xVar = this.f2520c;
        if (xVar != null) {
            return xVar.f2544c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2522f.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2522f.e();
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C0073a.s(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().d(z2);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0127t tVar = this.f2521d;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0127t tVar = this.f2521d;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setCheckMarkDrawable(int i2) {
        setCheckMarkDrawable(C0402G.o(getContext(), i2));
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.f2522f;
        if (i0Var != null) {
            i0Var.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0107i0 i0Var = this.f2522f;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0127t tVar = this.f2521d;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0127t tVar = this.f2521d;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0135x xVar = this.f2520c;
        if (xVar != null) {
            xVar.f2543b = colorStateList;
            xVar.f2545d = true;
            xVar.a();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0135x xVar = this.f2520c;
        if (xVar != null) {
            xVar.f2544c = mode;
            xVar.f2546e = true;
            xVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0107i0 i0Var = this.f2522f;
        i0Var.l(colorStateList);
        i0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0107i0 i0Var = this.f2522f;
        i0Var.m(mode);
        i0Var.b();
    }

    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0107i0 i0Var = this.f2522f;
        if (i0Var != null) {
            i0Var.g(context, i2);
        }
    }

    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0135x xVar = this.f2520c;
        if (xVar == null) {
            return;
        }
        if (xVar.f2547f) {
            xVar.f2547f = false;
            return;
        }
        xVar.f2547f = true;
        xVar.a();
    }
}
