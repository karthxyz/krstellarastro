package androidx.core.view;

import C.j;
import android.view.WindowInsetsController;
import t0.C0402G;

public final class P0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0402G f2909a;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: androidx.core.view.O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: androidx.core.view.M0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public P0(android.view.Window r3, android.view.View r4) {
        /*
            r2 = this;
            r2.<init>()
            C.j r0 = new C.j
            r0.<init>((android.view.View) r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r4 < r1) goto L_0x001c
            androidx.core.view.O0 r4 = new androidx.core.view.O0
            android.view.WindowInsetsController r1 = r3.getInsetsController()
            r4.<init>(r1, r0)
            r4.f2908r = r3
        L_0x0019:
            r2.f2909a = r4
            goto L_0x002c
        L_0x001c:
            r1 = 26
            if (r4 < r1) goto L_0x0026
            androidx.core.view.N0 r4 = new androidx.core.view.N0
            r4.<init>(r3, r0)
            goto L_0x0019
        L_0x0026:
            androidx.core.view.M0 r4 = new androidx.core.view.M0
            r4.<init>(r3, r0)
            goto L_0x0019
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.P0.<init>(android.view.Window, android.view.View):void");
    }

    public final void a(boolean z2) {
        this.f2909a.A(z2);
    }

    public final void b(int i2) {
        this.f2909a.D(i2);
    }

    public P0(WindowInsetsController windowInsetsController) {
        this.f2909a = new O0(windowInsetsController, new j(windowInsetsController));
    }
}
