package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import java.util.WeakHashMap;

/* renamed from: androidx.appcompat.widget.t  reason: case insensitive filesystem */
public final class C0127t {

    /* renamed from: a  reason: collision with root package name */
    public final View f2506a;

    /* renamed from: b  reason: collision with root package name */
    public final C0139z f2507b;

    /* renamed from: c  reason: collision with root package name */
    public int f2508c = -1;

    /* renamed from: d  reason: collision with root package name */
    public k1 f2509d;

    /* renamed from: e  reason: collision with root package name */
    public k1 f2510e;

    /* renamed from: f  reason: collision with root package name */
    public k1 f2511f;

    public C0127t(View view) {
        this.f2506a = view;
        this.f2507b = C0139z.a();
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public final void a() {
        View view = this.f2506a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f2509d != null) {
                if (this.f2511f == null) {
                    this.f2511f = new Object();
                }
                k1 k1Var = this.f2511f;
                k1Var.f2443a = null;
                k1Var.f2446d = false;
                k1Var.f2444b = null;
                k1Var.f2445c = false;
                WeakHashMap weakHashMap = C0144b0.f2916a;
                ColorStateList g = O.g(view);
                if (g != null) {
                    k1Var.f2446d = true;
                    k1Var.f2443a = g;
                }
                PorterDuff.Mode h2 = O.h(view);
                if (h2 != null) {
                    k1Var.f2445c = true;
                    k1Var.f2444b = h2;
                }
                if (k1Var.f2446d || k1Var.f2445c) {
                    C0139z.e(background, k1Var, view.getDrawableState());
                    return;
                }
            }
            k1 k1Var2 = this.f2510e;
            if (k1Var2 != null) {
                C0139z.e(background, k1Var2, view.getDrawableState());
                return;
            }
            k1 k1Var3 = this.f2509d;
            if (k1Var3 != null) {
                C0139z.e(background, k1Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        k1 k1Var = this.f2510e;
        if (k1Var != null) {
            return k1Var.f2443a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        k1 k1Var = this.f2510e;
        if (k1Var != null) {
            return k1Var.f2444b;
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003f, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0069, code lost:
        r1.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x006c, code lost:
        throw r11;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.view.View r0 = r10.f2506a
            android.content.Context r1 = r0.getContext()
            int[] r4 = e.C0310a.f4605A
            r8 = 0
            androidx.appcompat.widget.m1 r1 = androidx.appcompat.widget.m1.f(r1, r11, r4, r12, r8)
            android.content.res.TypedArray r9 = r1.f2451b
            android.view.View r2 = r10.f2506a
            android.content.Context r3 = r2.getContext()
            android.content.res.TypedArray r6 = r1.f2451b
            r5 = r11
            r7 = r12
            androidx.core.view.C0144b0.n(r2, r3, r4, r5, r6, r7)
            boolean r11 = r9.hasValue(r8)     // Catch:{ all -> 0x003f }
            r12 = -1
            if (r11 == 0) goto L_0x0044
            int r11 = r9.getResourceId(r8, r12)     // Catch:{ all -> 0x003f }
            r10.f2508c = r11     // Catch:{ all -> 0x003f }
            androidx.appcompat.widget.z r11 = r10.f2507b     // Catch:{ all -> 0x003f }
            android.content.Context r2 = r0.getContext()     // Catch:{ all -> 0x003f }
            int r3 = r10.f2508c     // Catch:{ all -> 0x003f }
            monitor-enter(r11)     // Catch:{ all -> 0x003f }
            androidx.appcompat.widget.a1 r4 = r11.f2561a     // Catch:{ all -> 0x0041 }
            android.content.res.ColorStateList r2 = r4.i(r2, r3)     // Catch:{ all -> 0x0041 }
            monitor-exit(r11)     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x0044
            r10.g(r2)     // Catch:{ all -> 0x003f }
            goto L_0x0044
        L_0x003f:
            r11 = move-exception
            goto L_0x0069
        L_0x0041:
            r12 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x003f }
            throw r12     // Catch:{ all -> 0x003f }
        L_0x0044:
            r11 = 1
            boolean r2 = r9.hasValue(r11)     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x0052
            android.content.res.ColorStateList r11 = r1.a(r11)     // Catch:{ all -> 0x003f }
            androidx.core.view.O.q(r0, r11)     // Catch:{ all -> 0x003f }
        L_0x0052:
            r11 = 2
            boolean r2 = r9.hasValue(r11)     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x0065
            int r11 = r9.getInt(r11, r12)     // Catch:{ all -> 0x003f }
            r12 = 0
            android.graphics.PorterDuff$Mode r11 = androidx.appcompat.widget.C0138y0.c(r11, r12)     // Catch:{ all -> 0x003f }
            androidx.core.view.O.r(r0, r11)     // Catch:{ all -> 0x003f }
        L_0x0065:
            r1.g()
            return
        L_0x0069:
            r1.g()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0127t.d(android.util.AttributeSet, int):void");
    }

    public final void e() {
        this.f2508c = -1;
        g((ColorStateList) null);
        a();
    }

    public final void f(int i2) {
        ColorStateList colorStateList;
        this.f2508c = i2;
        C0139z zVar = this.f2507b;
        if (zVar != null) {
            Context context = this.f2506a.getContext();
            synchronized (zVar) {
                colorStateList = zVar.f2561a.i(context, i2);
            }
        } else {
            colorStateList = null;
        }
        g(colorStateList);
        a();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f2509d == null) {
                this.f2509d = new Object();
            }
            k1 k1Var = this.f2509d;
            k1Var.f2443a = colorStateList;
            k1Var.f2446d = true;
        } else {
            this.f2509d = null;
        }
        a();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public final void h(ColorStateList colorStateList) {
        if (this.f2510e == null) {
            this.f2510e = new Object();
        }
        k1 k1Var = this.f2510e;
        k1Var.f2443a = colorStateList;
        k1Var.f2446d = true;
        a();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public final void i(PorterDuff.Mode mode) {
        if (this.f2510e == null) {
            this.f2510e = new Object();
        }
        k1 k1Var = this.f2510e;
        k1Var.f2444b = mode;
        k1Var.f2445c = true;
        a();
    }
}
