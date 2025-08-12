package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import t0.C0402G;

public class T extends C0402G {

    /* renamed from: p  reason: collision with root package name */
    public static boolean f3804p = true;

    /* renamed from: q  reason: collision with root package name */
    public static boolean f3805q = true;

    /* renamed from: r  reason: collision with root package name */
    public static boolean f3806r = true;

    /* renamed from: s  reason: collision with root package name */
    public static boolean f3807s = true;

    public void C(View view, int i2) {
        if (Build.VERSION.SDK_INT == 28) {
            super.C(view, i2);
        } else if (f3807s) {
            try {
                S.a(view, i2);
            } catch (NoSuchMethodError unused) {
                f3807s = false;
            }
        }
    }

    public void F(View view, int i2, int i3, int i4, int i5) {
        if (f3806r) {
            try {
                Q.a(view, i2, i3, i4, i5);
            } catch (NoSuchMethodError unused) {
                f3806r = false;
            }
        }
    }

    public void G(View view, Matrix matrix) {
        if (f3804p) {
            try {
                O.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f3804p = false;
            }
        }
    }

    public void H(View view, Matrix matrix) {
        if (f3805q) {
            try {
                O.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f3805q = false;
            }
        }
    }
}
