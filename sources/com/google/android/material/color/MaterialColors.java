package com.google.android.material.color;

import A.i;
import C.d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.R;
import com.google.android.material.color.utilities.Blend;
import com.google.android.material.color.utilities.Hct;
import com.google.android.material.resources.MaterialAttributes;

public class MaterialColors {
    public static final float ALPHA_DISABLED = 0.38f;
    public static final float ALPHA_DISABLED_LOW = 0.12f;
    public static final float ALPHA_FULL = 1.0f;
    public static final float ALPHA_LOW = 0.32f;
    public static final float ALPHA_MEDIUM = 0.54f;
    private static final int CHROMA_NEUTRAL = 6;
    private static final int TONE_ACCENT_CONTAINER_DARK = 30;
    private static final int TONE_ACCENT_CONTAINER_LIGHT = 90;
    private static final int TONE_ACCENT_DARK = 80;
    private static final int TONE_ACCENT_LIGHT = 40;
    private static final int TONE_ON_ACCENT_CONTAINER_DARK = 90;
    private static final int TONE_ON_ACCENT_CONTAINER_LIGHT = 10;
    private static final int TONE_ON_ACCENT_DARK = 20;
    private static final int TONE_ON_ACCENT_LIGHT = 100;
    private static final int TONE_SURFACE_CONTAINER_DARK = 12;
    private static final int TONE_SURFACE_CONTAINER_HIGH_DARK = 17;
    private static final int TONE_SURFACE_CONTAINER_HIGH_LIGHT = 92;
    private static final int TONE_SURFACE_CONTAINER_LIGHT = 94;

    private MaterialColors() {
    }

    public static int compositeARGBWithAlpha(int i2, int i3) {
        return d.e(i2, (Color.alpha(i2) * i3) / 255);
    }

    public static int getColor(Context context, int i2, int i3) {
        Integer colorOrNull = getColorOrNull(context, i2);
        return colorOrNull != null ? colorOrNull.intValue() : i3;
    }

    public static Integer getColorOrNull(Context context, int i2) {
        TypedValue resolve = MaterialAttributes.resolve(context, i2);
        if (resolve != null) {
            return Integer.valueOf(resolveColor(context, resolve));
        }
        return null;
    }

    private static int getColorRole(int i2, int i3) {
        Hct fromInt = Hct.fromInt(i2);
        fromInt.setTone((double) i3);
        return fromInt.toInt();
    }

    public static ColorRoles getColorRoles(int i2, boolean z2) {
        return z2 ? new ColorRoles(getColorRole(i2, 40), getColorRole(i2, 100), getColorRole(i2, 90), getColorRole(i2, 10)) : new ColorRoles(getColorRole(i2, 80), getColorRole(i2, 20), getColorRole(i2, 30), getColorRole(i2, 90));
    }

    public static ColorStateList getColorStateList(Context context, int i2, ColorStateList colorStateList) {
        TypedValue resolve = MaterialAttributes.resolve(context, i2);
        ColorStateList resolveColorStateList = resolve != null ? resolveColorStateList(context, resolve) : null;
        return resolveColorStateList == null ? colorStateList : resolveColorStateList;
    }

    public static ColorStateList getColorStateListOrNull(Context context, int i2) {
        TypedValue resolve = MaterialAttributes.resolve(context, i2);
        if (resolve == null) {
            return null;
        }
        int i3 = resolve.resourceId;
        if (i3 != 0) {
            return i.getColorStateList(context, i3);
        }
        int i4 = resolve.data;
        if (i4 != 0) {
            return ColorStateList.valueOf(i4);
        }
        return null;
    }

    public static int getSurfaceContainerFromSeed(Context context, int i2) {
        return getColorRole(i2, isLightTheme(context) ? 94 : 12, 6);
    }

    public static int getSurfaceContainerHighFromSeed(Context context, int i2) {
        return getColorRole(i2, isLightTheme(context) ? 92 : 17, 6);
    }

    public static int harmonize(int i2, int i3) {
        return Blend.harmonize(i2, i3);
    }

    public static int harmonizeWithPrimary(Context context, int i2) {
        return harmonize(i2, getColor(context, R.attr.colorPrimary, MaterialColors.class.getCanonicalName()));
    }

    public static boolean isColorLight(int i2) {
        boolean z2;
        double d2;
        double d3;
        double d4;
        if (i2 != 0) {
            ThreadLocal threadLocal = d.f91a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int red = Color.red(i2);
            int green = Color.green(i2);
            int blue = Color.blue(i2);
            if (dArr.length == 3) {
                double d5 = ((double) red) / 255.0d;
                if (d5 < 0.04045d) {
                    d2 = d5 / 12.92d;
                } else {
                    d2 = Math.pow((d5 + 0.055d) / 1.055d, 2.4d);
                }
                double d6 = ((double) green) / 255.0d;
                if (d6 < 0.04045d) {
                    d3 = d6 / 12.92d;
                } else {
                    d3 = Math.pow((d6 + 0.055d) / 1.055d, 2.4d);
                }
                double d7 = ((double) blue) / 255.0d;
                if (d7 < 0.04045d) {
                    d4 = d7 / 12.92d;
                } else {
                    d4 = Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
                }
                z2 = false;
                dArr[0] = ((0.1805d * d4) + (0.3576d * d3) + (0.4124d * d2)) * 100.0d;
                double d8 = ((0.0722d * d4) + (0.7152d * d3) + (0.2126d * d2)) * 100.0d;
                dArr[1] = d8;
                double d9 = d4 * 0.9505d;
                dArr[2] = (d9 + (d3 * 0.1192d) + (d2 * 0.0193d)) * 100.0d;
                if (d8 / 100.0d > 0.5d) {
                    return true;
                }
            } else {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
        } else {
            z2 = false;
        }
        return z2;
    }

    public static boolean isLightTheme(Context context) {
        return MaterialAttributes.resolveBoolean(context, R.attr.isLightTheme, true);
    }

    public static int layer(int i2, int i3) {
        return d.c(i3, i2);
    }

    private static int resolveColor(Context context, TypedValue typedValue) {
        int i2 = typedValue.resourceId;
        return i2 != 0 ? i.getColor(context, i2) : typedValue.data;
    }

    private static ColorStateList resolveColorStateList(Context context, TypedValue typedValue) {
        int i2 = typedValue.resourceId;
        return i2 != 0 ? i.getColorStateList(context, i2) : ColorStateList.valueOf(typedValue.data);
    }

    public static int getColor(Context context, int i2, String str) {
        return resolveColor(context, MaterialAttributes.resolveTypedValueOrThrow(context, i2, str));
    }

    private static int getColorRole(int i2, int i3, int i4) {
        Hct fromInt = Hct.fromInt(getColorRole(i2, i3));
        fromInt.setChroma((double) i4);
        return fromInt.toInt();
    }

    public static ColorRoles getColorRoles(Context context, int i2) {
        return getColorRoles(i2, isLightTheme(context));
    }

    public static int layer(int i2, int i3, float f2) {
        return layer(i2, d.e(i3, Math.round(((float) Color.alpha(i3)) * f2)));
    }

    public static int getColor(View view, int i2) {
        return resolveColor(view.getContext(), MaterialAttributes.resolveTypedValueOrThrow(view, i2));
    }

    public static int layer(View view, int i2, int i3) {
        return layer(view, i2, i3, 1.0f);
    }

    public static int getColor(View view, int i2, int i3) {
        return getColor(view.getContext(), i2, i3);
    }

    public static int layer(View view, int i2, int i3, float f2) {
        return layer(getColor(view, i2), getColor(view, i3), f2);
    }
}
