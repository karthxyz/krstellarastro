package androidx.appcompat.widget;

import C.d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import e.C0310a;

public abstract class i1 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f2432a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f2433b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f2434c = {16842908};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f2435d = {16842919};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f2436e = {16842912};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f2437f = new int[0];
    public static final int[] g = new int[1];

    public static void a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0310a.f4615j);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i2) {
        ColorStateList d2 = d(context, i2);
        if (d2 != null && d2.isStateful()) {
            return d2.getColorForState(f2433b, d2.getDefaultColor());
        }
        ThreadLocal threadLocal = f2432a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        float f2 = typedValue.getFloat();
        int c3 = c(context, i2);
        return d.e(c3, Math.round(((float) Color.alpha(c3)) * f2));
    }

    public static int c(Context context, int i2) {
        int[] iArr = g;
        iArr[0] = i2;
        m1 e2 = m1.e(context, (AttributeSet) null, iArr);
        try {
            return e2.f2451b.getColor(0, 0);
        } finally {
            e2.g();
        }
    }

    public static ColorStateList d(Context context, int i2) {
        int[] iArr = g;
        iArr[0] = i2;
        m1 e2 = m1.e(context, (AttributeSet) null, iArr);
        try {
            return e2.a(0);
        } finally {
            e2.g();
        }
    }
}
