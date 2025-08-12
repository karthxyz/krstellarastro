package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import t0.C0402G;

/* renamed from: androidx.appcompat.widget.a0  reason: case insensitive filesystem */
public final class C0086a0 extends Spinner {

    /* renamed from: q  reason: collision with root package name */
    public static final int[] f2381q = {16843505};

    /* renamed from: c  reason: collision with root package name */
    public final C0127t f2382c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f2383d;

    /* renamed from: f  reason: collision with root package name */
    public final P f2384f;
    public SpinnerAdapter g;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f2385i;

    /* renamed from: j  reason: collision with root package name */
    public final Z f2386j;

    /* renamed from: o  reason: collision with root package name */
    public int f2387o;

    /* renamed from: p  reason: collision with root package name */
    public final Rect f2388p = new Rect();

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        if (r7 != null) goto L_0x004e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0086a0(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            r12 = this;
            r0 = 2130969578(0x7f0403ea, float:1.7547842E38)
            r12.<init>(r13, r14, r0)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r12.f2388p = r1
            android.content.Context r1 = r12.getContext()
            androidx.appcompat.widget.i1.a(r12, r1)
            int[] r1 = e.C0310a.f4626v
            r2 = 0
            androidx.appcompat.widget.m1 r3 = androidx.appcompat.widget.m1.f(r13, r14, r1, r0, r2)
            androidx.appcompat.widget.t r4 = new androidx.appcompat.widget.t
            r4.<init>(r12)
            r12.f2382c = r4
            android.content.res.TypedArray r4 = r3.f2451b
            r5 = 4
            int r5 = r4.getResourceId(r5, r2)
            if (r5 == 0) goto L_0x0033
            k.d r6 = new k.d
            r6.<init>(r13, r5)
            r12.f2383d = r6
            goto L_0x0035
        L_0x0033:
            r12.f2383d = r13
        L_0x0035:
            r5 = -1
            r6 = 0
            int[] r7 = f2381q     // Catch:{ Exception -> 0x0055, all -> 0x0052 }
            android.content.res.TypedArray r7 = r13.obtainStyledAttributes(r14, r7, r0, r2)     // Catch:{ Exception -> 0x0055, all -> 0x0052 }
            boolean r8 = r7.hasValue(r2)     // Catch:{ Exception -> 0x004c }
            if (r8 == 0) goto L_0x004e
            int r5 = r7.getInt(r2, r2)     // Catch:{ Exception -> 0x004c }
            goto L_0x004e
        L_0x0048:
            r13 = move-exception
            r6 = r7
            goto L_0x00d1
        L_0x004c:
            r8 = move-exception
            goto L_0x0057
        L_0x004e:
            r7.recycle()
            goto L_0x0061
        L_0x0052:
            r13 = move-exception
            goto L_0x00d1
        L_0x0055:
            r8 = move-exception
            r7 = r6
        L_0x0057:
            java.lang.String r9 = "AppCompatSpinner"
            java.lang.String r10 = "Could not read android:spinnerMode"
            android.util.Log.i(r9, r10, r8)     // Catch:{ all -> 0x0048 }
            if (r7 == 0) goto L_0x0061
            goto L_0x004e
        L_0x0061:
            r7 = 2
            r8 = 1
            if (r5 == 0) goto L_0x0099
            if (r5 == r8) goto L_0x0068
            goto L_0x00a6
        L_0x0068:
            androidx.appcompat.widget.X r5 = new androidx.appcompat.widget.X
            android.content.Context r9 = r12.f2383d
            r5.<init>(r12, r9, r14)
            android.content.Context r9 = r12.f2383d
            androidx.appcompat.widget.m1 r1 = androidx.appcompat.widget.m1.f(r9, r14, r1, r0, r2)
            r9 = 3
            r10 = -2
            android.content.res.TypedArray r11 = r1.f2451b
            int r9 = r11.getLayoutDimension(r9, r10)
            r12.f2387o = r9
            android.graphics.drawable.Drawable r9 = r1.b(r8)
            r5.setBackgroundDrawable(r9)
            java.lang.String r7 = r4.getString(r7)
            r5.f2369L = r7
            r1.g()
            r12.f2386j = r5
            androidx.appcompat.widget.P r1 = new androidx.appcompat.widget.P
            r1.<init>(r12, r12, r5)
            r12.f2384f = r1
            goto L_0x00a6
        L_0x0099:
            androidx.appcompat.widget.T r1 = new androidx.appcompat.widget.T
            r1.<init>(r12)
            r12.f2386j = r1
            java.lang.String r5 = r4.getString(r7)
            r1.f2356f = r5
        L_0x00a6:
            java.lang.CharSequence[] r1 = r4.getTextArray(r2)
            if (r1 == 0) goto L_0x00bd
            android.widget.ArrayAdapter r2 = new android.widget.ArrayAdapter
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r2.<init>(r13, r4, r1)
            r13 = 2131493027(0x7f0c00a3, float:1.8609523E38)
            r2.setDropDownViewResource(r13)
            r12.setAdapter((android.widget.SpinnerAdapter) r2)
        L_0x00bd:
            r3.g()
            r12.f2385i = r8
            android.widget.SpinnerAdapter r13 = r12.g
            if (r13 == 0) goto L_0x00cb
            r12.setAdapter((android.widget.SpinnerAdapter) r13)
            r12.g = r6
        L_0x00cb:
            androidx.appcompat.widget.t r13 = r12.f2382c
            r13.d(r14, r0)
            return
        L_0x00d1:
            if (r6 == 0) goto L_0x00d6
            r6.recycle()
        L_0x00d6:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0086a0.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i3 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i3 = Math.max(i3, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i3;
        }
        Rect rect = this.f2388p;
        drawable.getPadding(rect);
        return i3 + rect.left + rect.right;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0127t tVar = this.f2382c;
        if (tVar != null) {
            tVar.a();
        }
    }

    public int getDropDownHorizontalOffset() {
        Z z2 = this.f2386j;
        return z2 != null ? z2.b() : super.getDropDownHorizontalOffset();
    }

    public int getDropDownVerticalOffset() {
        Z z2 = this.f2386j;
        return z2 != null ? z2.l() : super.getDropDownVerticalOffset();
    }

    public int getDropDownWidth() {
        return this.f2386j != null ? this.f2387o : super.getDropDownWidth();
    }

    public final Z getInternalPopup() {
        return this.f2386j;
    }

    public Drawable getPopupBackground() {
        Z z2 = this.f2386j;
        return z2 != null ? z2.e() : super.getPopupBackground();
    }

    public Context getPopupContext() {
        return this.f2383d;
    }

    public CharSequence getPrompt() {
        Z z2 = this.f2386j;
        return z2 != null ? z2.m() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0127t tVar = this.f2382c;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0127t tVar = this.f2382c;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Z z2 = this.f2386j;
        if (z2 != null && z2.a()) {
            z2.dismiss();
        }
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f2386j != null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        Y y2 = (Y) parcelable;
        super.onRestoreInstanceState(y2.getSuperState());
        if (y2.f2376c && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new Q(this, 0));
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, androidx.appcompat.widget.Y] */
    public final Parcelable onSaveInstanceState() {
        boolean z2;
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        Z z3 = this.f2386j;
        if (z3 == null || !z3.a()) {
            z2 = false;
        } else {
            z2 = true;
        }
        baseSavedState.f2376c = z2;
        return baseSavedState;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        P p2 = this.f2384f;
        if (p2 == null || !p2.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final boolean performClick() {
        Z z2 = this.f2386j;
        if (z2 == null) {
            return super.performClick();
        }
        if (z2.a()) {
            return true;
        }
        this.f2386j.k(getTextDirection(), getTextAlignment());
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0127t tVar = this.f2382c;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0127t tVar = this.f2382c;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setDropDownHorizontalOffset(int i2) {
        Z z2 = this.f2386j;
        if (z2 != null) {
            z2.i(i2);
            z2.j(i2);
            return;
        }
        super.setDropDownHorizontalOffset(i2);
    }

    public void setDropDownVerticalOffset(int i2) {
        Z z2 = this.f2386j;
        if (z2 != null) {
            z2.h(i2);
        } else {
            super.setDropDownVerticalOffset(i2);
        }
    }

    public void setDropDownWidth(int i2) {
        if (this.f2386j != null) {
            this.f2387o = i2;
        } else {
            super.setDropDownWidth(i2);
        }
    }

    public void setPopupBackgroundDrawable(Drawable drawable) {
        Z z2 = this.f2386j;
        if (z2 != null) {
            z2.setBackgroundDrawable(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    public void setPopupBackgroundResource(int i2) {
        setPopupBackgroundDrawable(C0402G.o(getPopupContext(), i2));
    }

    public void setPrompt(CharSequence charSequence) {
        Z z2 = this.f2386j;
        if (z2 != null) {
            z2.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0127t tVar = this.f2382c;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0127t tVar = this.f2382c;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [android.widget.ListAdapter, androidx.appcompat.widget.U, java.lang.Object] */
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f2385i) {
            this.g = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        Z z2 = this.f2386j;
        if (z2 != null) {
            Context context = this.f2383d;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            ? obj = new Object();
            obj.f2357a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                obj.f2358b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                S.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            z2.n(obj);
        }
    }
}
