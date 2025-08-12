package com.google.api.client.extensions.android;

import android.os.Build;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;

@Beta
public class AndroidUtils {
    private AndroidUtils() {
    }

    public static void checkMinimumSdkLevel(int i2) {
        Preconditions.checkArgument(isMinimumSdkLevel(i2), "running on Android SDK level %s but requires minimum %s", Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i2));
    }

    public static boolean isMinimumSdkLevel(int i2) {
        return Build.VERSION.SDK_INT >= i2;
    }
}
