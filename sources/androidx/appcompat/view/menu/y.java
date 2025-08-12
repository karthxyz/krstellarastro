package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.widget.PopupWindow;

public class y {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2164a;

    /* renamed from: b  reason: collision with root package name */
    public final o f2165b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2166c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2167d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2168e;

    /* renamed from: f  reason: collision with root package name */
    public View f2169f;
    public int g = 8388611;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2170h;

    /* renamed from: i  reason: collision with root package name */
    public z f2171i;

    /* renamed from: j  reason: collision with root package name */
    public w f2172j;

    /* renamed from: k  reason: collision with root package name */
    public PopupWindow.OnDismissListener f2173k;

    /* renamed from: l  reason: collision with root package name */
    public final x f2174l = new x(this);

    public y(int i2, int i3, Context context, View view, o oVar, boolean z2) {
        this.f2164a = context;
        this.f2165b = oVar;
        this.f2169f = view;
        this.f2166c = z2;
        this.f2167d = i2;
        this.f2168e = i3;
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [androidx.appcompat.view.menu.w, androidx.appcompat.view.menu.A] */
    /* JADX WARNING: type inference failed for: r8v1, types: [androidx.appcompat.view.menu.F] */
    /* JADX WARNING: type inference failed for: r2v4, types: [androidx.appcompat.view.menu.i] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.appcompat.view.menu.w a() {
        /*
            r15 = this;
            androidx.appcompat.view.menu.w r0 = r15.f2172j
            if (r0 != 0) goto L_0x0072
            java.lang.String r0 = "window"
            android.content.Context r1 = r15.f2164a
            java.lang.Object r0 = r1.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r2 = new android.graphics.Point
            r2.<init>()
            r0.getRealSize(r2)
            int r0 = r2.x
            int r2 = r2.y
            int r0 = java.lang.Math.min(r0, r2)
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165206(0x7f070016, float:1.7944623E38)
            int r1 = r1.getDimensionPixelSize(r2)
            if (r0 < r1) goto L_0x0040
            androidx.appcompat.view.menu.i r0 = new androidx.appcompat.view.menu.i
            android.view.View r4 = r15.f2169f
            int r6 = r15.f2168e
            boolean r7 = r15.f2166c
            android.content.Context r3 = r15.f2164a
            int r5 = r15.f2167d
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            goto L_0x0052
        L_0x0040:
            androidx.appcompat.view.menu.F r0 = new androidx.appcompat.view.menu.F
            android.view.View r12 = r15.f2169f
            int r10 = r15.f2168e
            boolean r14 = r15.f2166c
            android.content.Context r11 = r15.f2164a
            androidx.appcompat.view.menu.o r13 = r15.f2165b
            int r9 = r15.f2167d
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14)
        L_0x0052:
            androidx.appcompat.view.menu.o r1 = r15.f2165b
            r0.b(r1)
            androidx.appcompat.view.menu.x r1 = r15.f2174l
            r0.i(r1)
            android.view.View r1 = r15.f2169f
            r0.d(r1)
            androidx.appcompat.view.menu.z r1 = r15.f2171i
            r0.setCallback(r1)
            boolean r1 = r15.f2170h
            r0.e(r1)
            int r1 = r15.g
            r0.g(r1)
            r15.f2172j = r0
        L_0x0072:
            androidx.appcompat.view.menu.w r0 = r15.f2172j
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.y.a():androidx.appcompat.view.menu.w");
    }

    public final boolean b() {
        w wVar = this.f2172j;
        return wVar != null && wVar.a();
    }

    public void c() {
        this.f2172j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2173k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i2, int i3, boolean z2, boolean z3) {
        w a3 = a();
        a3.j(z3);
        if (z2) {
            if ((Gravity.getAbsoluteGravity(this.g, this.f2169f.getLayoutDirection()) & 7) == 5) {
                i2 -= this.f2169f.getWidth();
            }
            a3.h(i2);
            a3.k(i3);
            int i4 = (int) ((this.f2164a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a3.f2162c = new Rect(i2 - i4, i3 - i4, i2 + i4, i3 + i4);
        }
        a3.show();
    }
}
