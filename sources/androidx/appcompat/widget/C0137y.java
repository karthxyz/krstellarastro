package androidx.appcompat.widget;

import D.a;
import P.c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* renamed from: androidx.appcompat.widget.y  reason: case insensitive filesystem */
public final class C0137y {

    /* renamed from: a  reason: collision with root package name */
    public final CompoundButton f2548a;

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f2549b = null;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuff.Mode f2550c = null;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2551d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2552e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2553f;

    public C0137y(CompoundButton compoundButton) {
        this.f2548a = compoundButton;
    }

    public final void a() {
        CompoundButton compoundButton = this.f2548a;
        Drawable a3 = c.a(compoundButton);
        if (a3 == null) {
            return;
        }
        if (this.f2551d || this.f2552e) {
            Drawable mutate = a3.mutate();
            if (this.f2551d) {
                a.h(mutate, this.f2549b);
            }
            if (this.f2552e) {
                a.i(mutate, this.f2550c);
            }
            if (mutate.isStateful()) {
                mutate.setState(compoundButton.getDrawableState());
            }
            compoundButton.setButtonDrawable(mutate);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:1|2|(2:6|7)|9|10|(1:14)|15|(1:17)|18|(1:20)|21|22) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0036 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.widget.CompoundButton r6 = r10.f2548a
            android.content.Context r0 = r6.getContext()
            int[] r2 = e.C0310a.f4618m
            r7 = 0
            androidx.appcompat.widget.m1 r8 = androidx.appcompat.widget.m1.f(r0, r11, r2, r12, r7)
            android.content.res.TypedArray r9 = r8.f2451b
            android.content.Context r1 = r6.getContext()
            android.content.res.TypedArray r4 = r8.f2451b
            r0 = r6
            r3 = r11
            r5 = r12
            androidx.core.view.C0144b0.n(r0, r1, r2, r3, r4, r5)
            r11 = 1
            boolean r12 = r9.hasValue(r11)     // Catch:{ all -> 0x0034 }
            if (r12 == 0) goto L_0x0036
            int r11 = r9.getResourceId(r11, r7)     // Catch:{ all -> 0x0034 }
            if (r11 == 0) goto L_0x0036
            android.content.Context r12 = r6.getContext()     // Catch:{ NotFoundException -> 0x0036 }
            android.graphics.drawable.Drawable r11 = t0.C0402G.o(r12, r11)     // Catch:{ NotFoundException -> 0x0036 }
            r6.setButtonDrawable(r11)     // Catch:{ NotFoundException -> 0x0036 }
            goto L_0x004d
        L_0x0034:
            r11 = move-exception
            goto L_0x0073
        L_0x0036:
            boolean r11 = r9.hasValue(r7)     // Catch:{ all -> 0x0034 }
            if (r11 == 0) goto L_0x004d
            int r11 = r9.getResourceId(r7, r7)     // Catch:{ all -> 0x0034 }
            if (r11 == 0) goto L_0x004d
            android.content.Context r12 = r6.getContext()     // Catch:{ all -> 0x0034 }
            android.graphics.drawable.Drawable r11 = t0.C0402G.o(r12, r11)     // Catch:{ all -> 0x0034 }
            r6.setButtonDrawable(r11)     // Catch:{ all -> 0x0034 }
        L_0x004d:
            r11 = 2
            boolean r12 = r9.hasValue(r11)     // Catch:{ all -> 0x0034 }
            if (r12 == 0) goto L_0x005b
            android.content.res.ColorStateList r11 = r8.a(r11)     // Catch:{ all -> 0x0034 }
            P.b.c(r6, r11)     // Catch:{ all -> 0x0034 }
        L_0x005b:
            r11 = 3
            boolean r12 = r9.hasValue(r11)     // Catch:{ all -> 0x0034 }
            if (r12 == 0) goto L_0x006f
            r12 = -1
            int r11 = r9.getInt(r11, r12)     // Catch:{ all -> 0x0034 }
            r12 = 0
            android.graphics.PorterDuff$Mode r11 = androidx.appcompat.widget.C0138y0.c(r11, r12)     // Catch:{ all -> 0x0034 }
            P.b.d(r6, r11)     // Catch:{ all -> 0x0034 }
        L_0x006f:
            r8.g()
            return
        L_0x0073:
            r8.g()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0137y.b(android.util.AttributeSet, int):void");
    }
}
