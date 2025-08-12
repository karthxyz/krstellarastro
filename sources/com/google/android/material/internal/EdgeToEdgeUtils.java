package com.google.android.material.internal;

import C.d;
import a.C0073a;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.core.view.P0;
import com.google.android.material.color.MaterialColors;

public class EdgeToEdgeUtils {
    private static final int EDGE_TO_EDGE_BAR_ALPHA = 128;

    private EdgeToEdgeUtils() {
    }

    public static void applyEdgeToEdge(Window window, boolean z2) {
        applyEdgeToEdge(window, z2, (Integer) null, (Integer) null);
    }

    @TargetApi(21)
    private static int getNavigationBarColor(Context context, boolean z2) {
        if (z2 && Build.VERSION.SDK_INT < 27) {
            return d.e(MaterialColors.getColor(context, 16843858, -16777216), 128);
        }
        if (z2) {
            return 0;
        }
        return MaterialColors.getColor(context, 16843858, -16777216);
    }

    @TargetApi(21)
    private static int getStatusBarColor(Context context, boolean z2) {
        if (z2) {
            return 0;
        }
        return MaterialColors.getColor(context, 16843857, -16777216);
    }

    private static boolean isUsingLightSystemBar(int i2, boolean z2) {
        return MaterialColors.isColorLight(i2) || (i2 == 0 && z2);
    }

    public static void setLightNavigationBar(Window window, boolean z2) {
        new P0(window, window.getDecorView()).f2909a.z(z2);
    }

    public static void setLightStatusBar(Window window, boolean z2) {
        new P0(window, window.getDecorView()).a(z2);
    }

    public static void applyEdgeToEdge(Window window, boolean z2, Integer num, Integer num2) {
        boolean z3 = false;
        boolean z4 = num == null || num.intValue() == 0;
        if (num2 == null || num2.intValue() == 0) {
            z3 = true;
        }
        if (z4 || z3) {
            int color = MaterialColors.getColor(window.getContext(), 16842801, -16777216);
            if (z4) {
                num = Integer.valueOf(color);
            }
            if (z3) {
                num2 = Integer.valueOf(color);
            }
        }
        C0073a.y(window, !z2);
        int statusBarColor = getStatusBarColor(window.getContext(), z2);
        int navigationBarColor = getNavigationBarColor(window.getContext(), z2);
        window.setStatusBarColor(statusBarColor);
        window.setNavigationBarColor(navigationBarColor);
        setLightStatusBar(window, isUsingLightSystemBar(statusBarColor, MaterialColors.isColorLight(num.intValue())));
        setLightNavigationBar(window, isUsingLightSystemBar(navigationBarColor, MaterialColors.isColorLight(num2.intValue())));
    }
}
