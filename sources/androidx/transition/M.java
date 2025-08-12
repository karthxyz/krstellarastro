package androidx.transition;

import android.view.View;

public abstract class M {

    /* renamed from: a  reason: collision with root package name */
    public static final T f3802a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0262b f3803b = new C0262b("translationAlpha", 5, Float.class);

    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.transition.T] */
    /* JADX WARNING: type inference failed for: r0v6 */
    /* JADX WARNING: type inference failed for: r0v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    static {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L_0x000e
            androidx.transition.U r0 = new androidx.transition.U
            r0.<init>()
        L_0x000b:
            f3802a = r0
            goto L_0x0014
        L_0x000e:
            androidx.transition.T r0 = new androidx.transition.T
            r0.<init>()
            goto L_0x000b
        L_0x0014:
            androidx.transition.b r0 = new androidx.transition.b
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "translationAlpha"
            r3 = 5
            r0.<init>(r2, r3, r1)
            f3803b = r0
            androidx.transition.b r0 = new androidx.transition.b
            java.lang.Class<android.graphics.Rect> r1 = android.graphics.Rect.class
            java.lang.String r2 = "clipBounds"
            r3 = 6
            r0.<init>(r2, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.M.<clinit>():void");
    }

    public static void a(View view, int i2, int i3, int i4, int i5) {
        f3802a.F(view, i2, i3, i4, i5);
    }

    public static void b(View view, int i2) {
        f3802a.C(view, i2);
    }
}
