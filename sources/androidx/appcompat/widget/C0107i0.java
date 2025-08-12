package androidx.appcompat.widget;

import A.a;
import A.i;
import O.b;
import O.c;
import P.m;
import P.p;
import P.t;
import a.C0073a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.C0144b0;
import e.C0310a;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: androidx.appcompat.widget.i0  reason: case insensitive filesystem */
public final class C0107i0 {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f2420a;

    /* renamed from: b  reason: collision with root package name */
    public k1 f2421b;

    /* renamed from: c  reason: collision with root package name */
    public k1 f2422c;

    /* renamed from: d  reason: collision with root package name */
    public k1 f2423d;

    /* renamed from: e  reason: collision with root package name */
    public k1 f2424e;

    /* renamed from: f  reason: collision with root package name */
    public k1 f2425f;
    public k1 g;

    /* renamed from: h  reason: collision with root package name */
    public k1 f2426h;

    /* renamed from: i  reason: collision with root package name */
    public final C0124r0 f2427i;

    /* renamed from: j  reason: collision with root package name */
    public int f2428j = 0;

    /* renamed from: k  reason: collision with root package name */
    public int f2429k = -1;

    /* renamed from: l  reason: collision with root package name */
    public Typeface f2430l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2431m;

    public C0107i0(TextView textView) {
        this.f2420a = textView;
        this.f2427i = new C0124r0(textView);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public static k1 c(Context context, C0139z zVar, int i2) {
        ColorStateList i3;
        synchronized (zVar) {
            i3 = zVar.f2561a.i(context, i2);
        }
        if (i3 == null) {
            return null;
        }
        ? obj = new Object();
        obj.f2446d = true;
        obj.f2443a = i3;
        return obj;
    }

    public static void h(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i2;
        int i3;
        int i4;
        CharSequence charSequence;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30 && inputConnection != null) {
            CharSequence text = textView.getText();
            if (i5 >= 30) {
                b.a(editorInfo, text);
                return;
            }
            text.getClass();
            if (i5 >= 30) {
                b.a(editorInfo, text);
                return;
            }
            int i6 = editorInfo.initialSelStart;
            int i7 = editorInfo.initialSelEnd;
            if (i6 > i7) {
                i2 = i7;
            } else {
                i2 = i6;
            }
            if (i6 <= i7) {
                i6 = i7;
            }
            int length = text.length();
            if (i2 < 0 || i6 > length || (i3 = editorInfo.inputType & 4095) == 129 || i3 == 225 || i3 == 18) {
                c.a(editorInfo, (CharSequence) null, 0, 0);
            } else if (length <= 2048) {
                c.a(editorInfo, text, i2, i6);
            } else {
                int i8 = i6 - i2;
                if (i8 > 1024) {
                    i4 = 0;
                } else {
                    i4 = i8;
                }
                int i9 = 2048 - i4;
                int min = Math.min(text.length() - i6, i9 - Math.min(i2, (int) (((double) i9) * 0.8d)));
                int min2 = Math.min(i2, i9 - min);
                int i10 = i2 - min2;
                if (Character.isLowSurrogate(text.charAt(i10))) {
                    i10++;
                    min2--;
                }
                if (Character.isHighSurrogate(text.charAt((i6 + min) - 1))) {
                    min--;
                }
                int i11 = min2 + i4;
                int i12 = i11 + min;
                if (i4 != i8) {
                    charSequence = TextUtils.concat(new CharSequence[]{text.subSequence(i10, i10 + min2), text.subSequence(i6, min + i6)});
                } else {
                    charSequence = text.subSequence(i10, i12 + i10);
                }
                c.a(editorInfo, charSequence, min2, i11);
            }
        }
    }

    public final void a(Drawable drawable, k1 k1Var) {
        if (drawable != null && k1Var != null) {
            C0139z.e(drawable, k1Var, this.f2420a.getDrawableState());
        }
    }

    public final void b() {
        k1 k1Var = this.f2421b;
        TextView textView = this.f2420a;
        if (!(k1Var == null && this.f2422c == null && this.f2423d == null && this.f2424e == null)) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f2421b);
            a(compoundDrawables[1], this.f2422c);
            a(compoundDrawables[2], this.f2423d);
            a(compoundDrawables[3], this.f2424e);
        }
        if (this.f2425f != null || this.g != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f2425f);
            a(compoundDrawablesRelative[2], this.g);
        }
    }

    public final ColorStateList d() {
        k1 k1Var = this.f2426h;
        if (k1Var != null) {
            return k1Var.f2443a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        k1 k1Var = this.f2426h;
        if (k1Var != null) {
            return k1Var.f2444b;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i2) {
        String str;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        float f2;
        float f3;
        float f4;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        int i3;
        int i4;
        float f5;
        ColorStateList colorStateList;
        int resourceId;
        int i5;
        int resourceId2;
        int i6;
        AttributeSet attributeSet2 = attributeSet;
        int i7 = i2;
        TextView textView = this.f2420a;
        Context context = textView.getContext();
        C0139z a3 = C0139z.a();
        int[] iArr = C0310a.f4613h;
        m1 f6 = m1.f(context, attributeSet2, iArr, i7, 0);
        C0144b0.n(textView, textView.getContext(), iArr, attributeSet, f6.f2451b, i2);
        TypedArray typedArray = f6.f2451b;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f2421b = c(context, a3, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f2422c = c(context, a3, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f2423d = c(context, a3, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f2424e = c(context, a3, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f2425f = c(context, a3, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.g = c(context, a3, typedArray.getResourceId(6, 0));
        }
        f6.g();
        boolean z5 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = C0310a.f4628x;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            m1 m1Var = new m1(context, obtainStyledAttributes);
            if (z5 || !obtainStyledAttributes.hasValue(14)) {
                z3 = false;
                z2 = false;
            } else {
                z3 = obtainStyledAttributes.getBoolean(14, false);
                z2 = true;
            }
            n(context, m1Var);
            int i8 = Build.VERSION.SDK_INT;
            if (obtainStyledAttributes.hasValue(15)) {
                str = obtainStyledAttributes.getString(15);
                i6 = 26;
            } else {
                i6 = 26;
                str = null;
            }
            if (i8 < i6 || !obtainStyledAttributes.hasValue(13)) {
                str2 = null;
            } else {
                str2 = obtainStyledAttributes.getString(13);
            }
            m1Var.g();
        } else {
            z3 = false;
            z2 = false;
            str2 = null;
            str = null;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet2, iArr2, i7, 0);
        m1 m1Var2 = new m1(context, obtainStyledAttributes2);
        if (z5 || !obtainStyledAttributes2.hasValue(14)) {
            z4 = z3;
        } else {
            z4 = obtainStyledAttributes2.getBoolean(14, false);
            z2 = true;
        }
        int i9 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes2.hasValue(15)) {
            str = obtainStyledAttributes2.getString(15);
        }
        String str3 = str;
        if (i9 >= 26) {
            if (obtainStyledAttributes2.hasValue(13)) {
                str2 = obtainStyledAttributes2.getString(13);
            }
        }
        if (i9 >= 28 && obtainStyledAttributes2.hasValue(0) && obtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, m1Var2);
        m1Var2.g();
        if (!z5 && z2) {
            textView.setAllCaps(z4);
        }
        Typeface typeface = this.f2430l;
        if (typeface != null) {
            if (this.f2429k == -1) {
                textView.setTypeface(typeface, this.f2428j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str2 != null) {
            C0103g0.d(textView, str2);
        }
        if (str3 != null) {
            if (i9 >= 24) {
                C0101f0.b(textView, C0101f0.a(str3));
            } else {
                textView.setTextLocale(C0098e0.a(str3.split(",")[0]));
            }
        }
        int[] iArr3 = C0310a.f4614i;
        C0124r0 r0Var = this.f2427i;
        Context context2 = r0Var.f2499j;
        TypedArray obtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet2, iArr3, i7, 0);
        TextView textView2 = r0Var.f2498i;
        TypedArray typedArray2 = obtainStyledAttributes3;
        Context context3 = context2;
        C0124r0 r0Var2 = r0Var;
        C0144b0.n(textView2, textView2.getContext(), iArr3, attributeSet, typedArray2, i2);
        TypedArray typedArray3 = typedArray2;
        if (typedArray3.hasValue(5)) {
            r0Var2.f2491a = typedArray3.getInt(5, 0);
        }
        if (typedArray3.hasValue(4)) {
            f2 = typedArray3.getDimension(4, -1.0f);
        } else {
            f2 = -1.0f;
        }
        if (typedArray3.hasValue(2)) {
            f3 = typedArray3.getDimension(2, -1.0f);
        } else {
            f3 = -1.0f;
        }
        if (typedArray3.hasValue(1)) {
            f4 = typedArray3.getDimension(1, -1.0f);
        } else {
            f4 = -1.0f;
        }
        if (typedArray3.hasValue(3) && (resourceId2 = typedArray3.getResourceId(3, 0)) > 0) {
            TypedArray obtainTypedArray = typedArray3.getResources().obtainTypedArray(resourceId2);
            int length = obtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i10 = 0; i10 < length; i10++) {
                    iArr4[i10] = obtainTypedArray.getDimensionPixelSize(i10, -1);
                }
                r0Var2.f2496f = C0124r0.b(iArr4);
                r0Var2.i();
            }
            obtainTypedArray.recycle();
        }
        typedArray3.recycle();
        if (!r0Var2.j()) {
            r0Var2.f2491a = 0;
        } else if (r0Var2.f2491a == 1) {
            if (!r0Var2.g) {
                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                if (f3 == -1.0f) {
                    i5 = 2;
                    f3 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i5 = 2;
                }
                if (f4 == -1.0f) {
                    f4 = TypedValue.applyDimension(i5, 112.0f, displayMetrics);
                }
                if (f2 == -1.0f) {
                    f2 = 1.0f;
                }
                r0Var2.k(f3, f4, f2);
            }
            r0Var2.h();
        }
        if (E1.f2275c && r0Var2.f2491a != 0) {
            int[] iArr5 = r0Var2.f2496f;
            if (iArr5.length > 0) {
                if (((float) C0103g0.a(textView)) != -1.0f) {
                    C0103g0.b(textView, Math.round(r0Var2.f2494d), Math.round(r0Var2.f2495e), Math.round(r0Var2.f2493c), 0);
                } else {
                    C0103g0.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet2, iArr3);
        int resourceId4 = obtainStyledAttributes4.getResourceId(8, -1);
        if (resourceId4 != -1) {
            drawable = a3.b(context, resourceId4);
        } else {
            drawable = null;
        }
        int resourceId5 = obtainStyledAttributes4.getResourceId(13, -1);
        if (resourceId5 != -1) {
            drawable2 = a3.b(context, resourceId5);
        } else {
            drawable2 = null;
        }
        int resourceId6 = obtainStyledAttributes4.getResourceId(9, -1);
        if (resourceId6 != -1) {
            drawable3 = a3.b(context, resourceId6);
        } else {
            drawable3 = null;
        }
        int resourceId7 = obtainStyledAttributes4.getResourceId(6, -1);
        if (resourceId7 != -1) {
            drawable4 = a3.b(context, resourceId7);
        } else {
            drawable4 = null;
        }
        int resourceId8 = obtainStyledAttributes4.getResourceId(10, -1);
        if (resourceId8 != -1) {
            drawable5 = a3.b(context, resourceId8);
        } else {
            drawable5 = null;
        }
        int resourceId9 = obtainStyledAttributes4.getResourceId(7, -1);
        if (resourceId9 != -1) {
            drawable6 = a3.b(context, resourceId9);
        } else {
            drawable6 = null;
        }
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        } else if (!(drawable == null && drawable2 == null && drawable3 == null && drawable4 == null)) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable7 = compoundDrawablesRelative2[0];
            if (drawable7 == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawable == null) {
                    drawable = compoundDrawables[0];
                }
                if (drawable2 == null) {
                    drawable2 = compoundDrawables[1];
                }
                if (drawable3 == null) {
                    drawable3 = compoundDrawables[2];
                }
                if (drawable4 == null) {
                    drawable4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            } else {
                if (drawable2 == null) {
                    drawable2 = compoundDrawablesRelative2[1];
                }
                if (drawable4 == null) {
                    drawable4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            }
        }
        if (obtainStyledAttributes4.hasValue(11)) {
            if (!obtainStyledAttributes4.hasValue(11) || (resourceId = obtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = i.getColorStateList(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes4.getColorStateList(11);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                m.f(textView, colorStateList);
            } else if (textView instanceof t) {
                ((t) textView).setSupportCompoundDrawablesTintList(colorStateList);
            }
        }
        if (obtainStyledAttributes4.hasValue(12)) {
            PorterDuff.Mode c3 = C0138y0.c(obtainStyledAttributes4.getInt(12, -1), (PorterDuff.Mode) null);
            if (Build.VERSION.SDK_INT >= 24) {
                m.g(textView, c3);
            } else if (textView instanceof t) {
                ((t) textView).setSupportCompoundDrawablesTintMode(c3);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = obtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (obtainStyledAttributes4.hasValue(19)) {
            TypedValue peekValue = obtainStyledAttributes4.peekValue(19);
            if (peekValue == null || peekValue.type != 5) {
                i4 = -1;
                f5 = (float) obtainStyledAttributes4.getDimensionPixelSize(19, -1);
                i3 = -1;
            } else {
                int i11 = peekValue.data;
                int i12 = i11 & 15;
                f5 = TypedValue.complexToFloat(i11);
                i3 = i12;
                i4 = -1;
            }
        } else {
            i4 = -1;
            i3 = -1;
            f5 = -1.0f;
        }
        obtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i4) {
            C0073a.z(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i4) {
            C0073a.A(textView, dimensionPixelSize2);
        }
        if (f5 == -1.0f) {
            return;
        }
        if (i3 == i4) {
            C0073a.B(textView, (int) f5);
        } else if (Build.VERSION.SDK_INT >= 34) {
            p.a(textView, i3, f5);
        } else {
            C0073a.B(textView, Math.round(TypedValue.applyDimension(i3, f5, textView.getResources().getDisplayMetrics())));
        }
    }

    public final void g(Context context, int i2) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, C0310a.f4628x);
        m1 m1Var = new m1(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f2420a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, m1Var);
        if (i3 >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            C0103g0.d(textView, string);
        }
        m1Var.g();
        Typeface typeface = this.f2430l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f2428j);
        }
    }

    public final void i(int i2, int i3, int i4, int i5) {
        C0124r0 r0Var = this.f2427i;
        if (r0Var.j()) {
            DisplayMetrics displayMetrics = r0Var.f2499j.getResources().getDisplayMetrics();
            r0Var.k(TypedValue.applyDimension(i5, (float) i2, displayMetrics), TypedValue.applyDimension(i5, (float) i3, displayMetrics), TypedValue.applyDimension(i5, (float) i4, displayMetrics));
            if (r0Var.h()) {
                r0Var.a();
            }
        }
    }

    public final void j(int[] iArr, int i2) {
        C0124r0 r0Var = this.f2427i;
        if (r0Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i2 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = r0Var.f2499j.getResources().getDisplayMetrics();
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr2[i3] = Math.round(TypedValue.applyDimension(i2, (float) iArr[i3], displayMetrics));
                    }
                }
                r0Var.f2496f = C0124r0.b(iArr2);
                if (!r0Var.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                r0Var.g = false;
            }
            if (r0Var.h()) {
                r0Var.a();
            }
        }
    }

    public final void k(int i2) {
        C0124r0 r0Var = this.f2427i;
        if (!r0Var.j()) {
            return;
        }
        if (i2 == 0) {
            r0Var.f2491a = 0;
            r0Var.f2494d = -1.0f;
            r0Var.f2495e = -1.0f;
            r0Var.f2493c = -1.0f;
            r0Var.f2496f = new int[0];
            r0Var.f2492b = false;
        } else if (i2 == 1) {
            DisplayMetrics displayMetrics = r0Var.f2499j.getResources().getDisplayMetrics();
            r0Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (r0Var.h()) {
                r0Var.a();
            }
        } else {
            throw new IllegalArgumentException(a.n(i2, "Unknown auto-size text type: "));
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public final void l(ColorStateList colorStateList) {
        boolean z2;
        if (this.f2426h == null) {
            this.f2426h = new Object();
        }
        k1 k1Var = this.f2426h;
        k1Var.f2443a = colorStateList;
        if (colorStateList != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        k1Var.f2446d = z2;
        this.f2421b = k1Var;
        this.f2422c = k1Var;
        this.f2423d = k1Var;
        this.f2424e = k1Var;
        this.f2425f = k1Var;
        this.g = k1Var;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, androidx.appcompat.widget.k1] */
    public final void m(PorterDuff.Mode mode) {
        boolean z2;
        if (this.f2426h == null) {
            this.f2426h = new Object();
        }
        k1 k1Var = this.f2426h;
        k1Var.f2444b = mode;
        if (mode != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        k1Var.f2445c = z2;
        this.f2421b = k1Var;
        this.f2422c = k1Var;
        this.f2423d = k1Var;
        this.f2424e = k1Var;
        this.f2425f = k1Var;
        this.g = k1Var;
    }

    public final void n(Context context, m1 m1Var) {
        String string;
        Typeface create;
        boolean z2;
        boolean z3;
        Typeface typeface;
        int i2 = this.f2428j;
        TypedArray typedArray = m1Var.f2451b;
        this.f2428j = typedArray.getInt(2, i2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int i4 = typedArray.getInt(11, -1);
            this.f2429k = i4;
            if (i4 != -1) {
                this.f2428j &= 2;
            }
        }
        int i5 = 10;
        boolean z4 = false;
        if (typedArray.hasValue(10) || typedArray.hasValue(12)) {
            this.f2430l = null;
            if (typedArray.hasValue(12)) {
                i5 = 12;
            }
            int i6 = this.f2429k;
            int i7 = this.f2428j;
            if (!context.isRestricted()) {
                try {
                    Typeface d2 = m1Var.d(i5, this.f2428j, new C0095d0(this, i6, i7, new WeakReference(this.f2420a)));
                    if (d2 != null) {
                        if (i3 >= 28 && this.f2429k != -1) {
                            Typeface create2 = Typeface.create(d2, 0);
                            int i8 = this.f2429k;
                            if ((this.f2428j & 2) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            d2 = C0105h0.a(create2, i8, z3);
                        }
                        this.f2430l = d2;
                    }
                    if (this.f2430l == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.f2431m = z2;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f2430l == null && (string = typedArray.getString(i5)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f2429k == -1) {
                    create = Typeface.create(string, this.f2428j);
                } else {
                    Typeface create3 = Typeface.create(string, 0);
                    int i9 = this.f2429k;
                    if ((this.f2428j & 2) != 0) {
                        z4 = true;
                    }
                    create = C0105h0.a(create3, i9, z4);
                }
                this.f2430l = create;
            }
        } else if (typedArray.hasValue(1)) {
            this.f2431m = false;
            int i10 = typedArray.getInt(1, 1);
            if (i10 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                typeface = Typeface.SERIF;
            } else if (i10 == 3) {
                typeface = Typeface.MONOSPACE;
            } else {
                return;
            }
            this.f2430l = typeface;
        }
    }
}
