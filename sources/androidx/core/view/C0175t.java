package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* renamed from: androidx.core.view.t  reason: case insensitive filesystem */
public final class C0175t {

    /* renamed from: a  reason: collision with root package name */
    public ViewParent f2969a;

    /* renamed from: b  reason: collision with root package name */
    public ViewParent f2970b;

    /* renamed from: c  reason: collision with root package name */
    public final View f2971c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2972d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f2973e;

    public C0175t(View view) {
        this.f2971c = view;
    }

    public final boolean a(float f2, float f3, boolean z2) {
        ViewParent f4;
        if (!this.f2972d || (f4 = f(0)) == null) {
            return false;
        }
        try {
            return C0160j0.a(f4, this.f2971c, f2, f3, z2);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + f4 + " does not implement interface method onNestedFling", e2);
            return false;
        }
    }

    public final boolean b(float f2, float f3) {
        ViewParent f4;
        if (!this.f2972d || (f4 = f(0)) == null) {
            return false;
        }
        try {
            return C0160j0.b(f4, this.f2971c, f2, f3);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + f4 + " does not implement interface method onNestedPreFling", e2);
            return false;
        }
    }

    public final boolean c(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        ViewParent f2;
        int i5;
        int i6;
        int[] iArr3;
        int i7 = i2;
        int i8 = i3;
        int[] iArr4 = iArr2;
        int i9 = i4;
        if (!this.f2972d || (f2 = f(i9)) == null) {
            return false;
        }
        if (i7 != 0 || i8 != 0) {
            View view = this.f2971c;
            if (iArr4 != null) {
                view.getLocationInWindow(iArr4);
                i6 = iArr4[0];
                i5 = iArr4[1];
            } else {
                i6 = 0;
                i5 = 0;
            }
            if (iArr == null) {
                if (this.f2973e == null) {
                    this.f2973e = new int[2];
                }
                iArr3 = this.f2973e;
            } else {
                iArr3 = iArr;
            }
            iArr3[0] = 0;
            iArr3[1] = 0;
            boolean z2 = f2 instanceof C0176u;
            View view2 = this.f2971c;
            if (z2) {
                ((C0176u) f2).onNestedPreScroll(view2, i2, i3, iArr3, i4);
            } else if (i9 == 0) {
                try {
                    C0160j0.c(f2, view2, i7, i8, iArr3);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + f2 + " does not implement interface method onNestedPreScroll", e2);
                }
            }
            if (iArr4 != null) {
                view.getLocationInWindow(iArr4);
                iArr4[0] = iArr4[0] - i6;
                iArr4[1] = iArr4[1] - i5;
            }
            if (iArr3[0] == 0 && iArr3[1] == 0) {
                return false;
            }
            return true;
        } else if (iArr4 == null) {
            return false;
        } else {
            iArr4[0] = 0;
            iArr4[1] = 0;
            return false;
        }
    }

    public final void d(int i2, int i3, int[] iArr, int i4) {
        e(0, i2, 0, i3, (int[]) null, i4, iArr);
    }

    public final boolean e(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        ViewParent f2;
        int i7;
        int i8;
        int[] iArr3;
        int[] iArr4 = iArr;
        int i9 = i6;
        if (!this.f2972d || (f2 = f(i9)) == null) {
            return false;
        }
        if (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            if (iArr4 != null) {
                iArr4[0] = 0;
                iArr4[1] = 0;
            }
            return false;
        }
        View view = this.f2971c;
        if (iArr4 != null) {
            view.getLocationInWindow(iArr4);
            i8 = iArr4[0];
            i7 = iArr4[1];
        } else {
            i8 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            if (this.f2973e == null) {
                this.f2973e = new int[2];
            }
            int[] iArr5 = this.f2973e;
            iArr5[0] = 0;
            iArr5[1] = 0;
            iArr3 = iArr5;
        } else {
            iArr3 = iArr2;
        }
        boolean z2 = f2 instanceof C0177v;
        View view2 = this.f2971c;
        if (z2) {
            ((C0177v) f2).onNestedScroll(view2, i2, i3, i4, i5, i6, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i4;
            iArr3[1] = iArr3[1] + i5;
            if (f2 instanceof C0176u) {
                ((C0176u) f2).onNestedScroll(view2, i2, i3, i4, i5, i6);
            } else if (i9 == 0) {
                try {
                    C0160j0.d(f2, view2, i2, i3, i4, i5);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + f2 + " does not implement interface method onNestedScroll", e2);
                }
            }
        }
        if (iArr4 != null) {
            view.getLocationInWindow(iArr4);
            iArr4[0] = iArr4[0] - i8;
            iArr4[1] = iArr4[1] - i7;
        }
        return true;
    }

    public final ViewParent f(int i2) {
        if (i2 == 0) {
            return this.f2969a;
        }
        if (i2 != 1) {
            return null;
        }
        return this.f2970b;
    }

    public final boolean g(int i2) {
        return f(i2) != null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0077 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(int r9, int r10) {
        /*
            r8 = this;
            boolean r0 = r8.g(r10)
            r1 = 1
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            boolean r0 = r8.f2972d
            if (r0 == 0) goto L_0x007c
            android.view.View r0 = r8.f2971c
            android.view.ViewParent r2 = r0.getParent()
            r3 = r0
        L_0x0013:
            if (r2 == 0) goto L_0x007c
            boolean r4 = r2 instanceof androidx.core.view.C0176u
            java.lang.String r5 = "ViewParentCompat"
            java.lang.String r6 = "ViewParent "
            if (r4 == 0) goto L_0x0025
            r7 = r2
            androidx.core.view.u r7 = (androidx.core.view.C0176u) r7
            boolean r7 = r7.onStartNestedScroll(r3, r0, r9, r10)
            goto L_0x002b
        L_0x0025:
            if (r10 != 0) goto L_0x0070
            boolean r7 = androidx.core.view.C0160j0.f(r2, r3, r0, r9)     // Catch:{ AbstractMethodError -> 0x005b }
        L_0x002b:
            if (r7 == 0) goto L_0x0070
            if (r10 == 0) goto L_0x0035
            if (r10 == r1) goto L_0x0032
            goto L_0x0037
        L_0x0032:
            r8.f2970b = r2
            goto L_0x0037
        L_0x0035:
            r8.f2969a = r2
        L_0x0037:
            if (r4 == 0) goto L_0x003f
            androidx.core.view.u r2 = (androidx.core.view.C0176u) r2
            r2.onNestedScrollAccepted(r3, r0, r9, r10)
            goto L_0x005a
        L_0x003f:
            if (r10 != 0) goto L_0x005a
            androidx.core.view.C0160j0.e(r2, r3, r0, r9)     // Catch:{ AbstractMethodError -> 0x0045 }
            goto L_0x005a
        L_0x0045:
            r9 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r6)
            r10.append(r2)
            java.lang.String r0 = " does not implement interface method onNestedScrollAccepted"
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            android.util.Log.e(r5, r10, r9)
        L_0x005a:
            return r1
        L_0x005b:
            r4 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r6)
            r7.append(r2)
            java.lang.String r6 = " does not implement interface method onStartNestedScroll"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            android.util.Log.e(r5, r6, r4)
        L_0x0070:
            boolean r4 = r2 instanceof android.view.View
            if (r4 == 0) goto L_0x0077
            r3 = r2
            android.view.View r3 = (android.view.View) r3
        L_0x0077:
            android.view.ViewParent r2 = r2.getParent()
            goto L_0x0013
        L_0x007c:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.C0175t.h(int, int):boolean");
    }

    public final void i(int i2) {
        ViewParent f2 = f(i2);
        if (f2 != null) {
            boolean z2 = f2 instanceof C0176u;
            View view = this.f2971c;
            if (z2) {
                ((C0176u) f2).onStopNestedScroll(view, i2);
            } else if (i2 == 0) {
                try {
                    C0160j0.g(f2, view);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + f2 + " does not implement interface method onStopNestedScroll", e2);
                }
            }
            if (i2 == 0) {
                this.f2969a = null;
            } else if (i2 == 1) {
                this.f2970b = null;
            }
        }
    }
}
