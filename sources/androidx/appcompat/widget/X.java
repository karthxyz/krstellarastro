package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.guruvashishta.brahmaved.R;

public final class X extends S0 implements Z {

    /* renamed from: L  reason: collision with root package name */
    public CharSequence f2369L;

    /* renamed from: M  reason: collision with root package name */
    public ListAdapter f2370M;

    /* renamed from: N  reason: collision with root package name */
    public final Rect f2371N = new Rect();

    /* renamed from: O  reason: collision with root package name */
    public int f2372O;

    /* renamed from: P  reason: collision with root package name */
    public final /* synthetic */ C0086a0 f2373P;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public X(C0086a0 a0Var, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.f2373P = a0Var;
        this.f2347w = a0Var;
        this.f2332G = true;
        this.f2333H.setFocusable(true);
        this.f2348x = new V(this);
    }

    public final void g(CharSequence charSequence) {
        this.f2369L = charSequence;
    }

    public final void i(int i2) {
        this.f2372O = i2;
    }

    public final void k(int i2, int i3) {
        ViewTreeObserver viewTreeObserver;
        I i4 = this.f2333H;
        boolean isShowing = i4.isShowing();
        q();
        this.f2333H.setInputMethodMode(2);
        show();
        F0 f02 = this.f2336f;
        f02.setChoiceMode(1);
        f02.setTextDirection(i2);
        f02.setTextAlignment(i3);
        C0086a0 a0Var = this.f2373P;
        int selectedItemPosition = a0Var.getSelectedItemPosition();
        F0 f03 = this.f2336f;
        if (i4.isShowing() && f03 != null) {
            f03.setListSelectionHidden(false);
            f03.setSelection(selectedItemPosition);
            if (f03.getChoiceMode() != 0) {
                f03.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = a0Var.getViewTreeObserver()) != null) {
            Q q2 = new Q(this, 1);
            viewTreeObserver.addOnGlobalLayoutListener(q2);
            this.f2333H.setOnDismissListener(new W(this, q2));
        }
    }

    public final CharSequence m() {
        return this.f2369L;
    }

    public final void n(ListAdapter listAdapter) {
        super.n(listAdapter);
        this.f2370M = listAdapter;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q() {
        /*
            r10 = this;
            androidx.appcompat.widget.I r0 = r10.f2333H
            android.graphics.drawable.Drawable r1 = r0.getBackground()
            r2 = 1
            androidx.appcompat.widget.a0 r3 = r10.f2373P
            if (r1 == 0) goto L_0x0021
            android.graphics.Rect r4 = r3.f2388p
            r1.getPadding(r4)
            boolean r1 = androidx.appcompat.widget.E1.f2273a
            int r1 = r3.getLayoutDirection()
            android.graphics.Rect r4 = r3.f2388p
            if (r1 != r2) goto L_0x001d
            int r1 = r4.right
            goto L_0x0029
        L_0x001d:
            int r1 = r4.left
            int r1 = -r1
            goto L_0x0029
        L_0x0021:
            android.graphics.Rect r1 = r3.f2388p
            r4 = 0
            r1.right = r4
            r1.left = r4
            r1 = r4
        L_0x0029:
            int r4 = r3.getPaddingLeft()
            int r5 = r3.getPaddingRight()
            int r6 = r3.getWidth()
            int r7 = r3.f2387o
            r8 = -2
            if (r7 != r8) goto L_0x006a
            android.widget.ListAdapter r7 = r10.f2370M
            android.widget.SpinnerAdapter r7 = (android.widget.SpinnerAdapter) r7
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            int r0 = r3.a(r7, r0)
            android.content.Context r7 = r3.getContext()
            android.content.res.Resources r7 = r7.getResources()
            android.util.DisplayMetrics r7 = r7.getDisplayMetrics()
            int r7 = r7.widthPixels
            android.graphics.Rect r8 = r3.f2388p
            int r9 = r8.left
            int r7 = r7 - r9
            int r8 = r8.right
            int r7 = r7 - r8
            if (r0 <= r7) goto L_0x005f
            r0 = r7
        L_0x005f:
            int r7 = r6 - r4
            int r7 = r7 - r5
            int r0 = java.lang.Math.max(r0, r7)
        L_0x0066:
            r10.p(r0)
            goto L_0x0074
        L_0x006a:
            r0 = -1
            if (r7 != r0) goto L_0x0071
            int r0 = r6 - r4
            int r0 = r0 - r5
            goto L_0x0066
        L_0x0071:
            r10.p(r7)
        L_0x0074:
            boolean r0 = androidx.appcompat.widget.E1.f2273a
            int r0 = r3.getLayoutDirection()
            if (r0 != r2) goto L_0x0085
            int r6 = r6 - r5
            int r0 = r10.f2337i
            int r6 = r6 - r0
            int r0 = r10.f2372O
            int r6 = r6 - r0
            int r6 = r6 + r1
            goto L_0x008a
        L_0x0085:
            int r0 = r10.f2372O
            int r4 = r4 + r0
            int r6 = r4 + r1
        L_0x008a:
            r10.f2338j = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.X.q():void");
    }
}
