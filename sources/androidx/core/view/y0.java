package androidx.core.view;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

public abstract class y0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Field f2988a;

    /* renamed from: b  reason: collision with root package name */
    public static final Field f2989b;

    /* renamed from: c  reason: collision with root package name */
    public static final Field f2990c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f2991d = true;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f2988a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f2989b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f2990c = declaredField3;
            declaredField3.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e2.getMessage(), e2);
        }
    }
}
