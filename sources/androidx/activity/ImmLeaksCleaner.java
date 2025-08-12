package androidx.activity;

import android.app.Activity;
import androidx.lifecycle.r;
import java.lang.reflect.Field;

final class ImmLeaksCleaner implements r {

    /* renamed from: d  reason: collision with root package name */
    public static int f1930d;

    /* renamed from: f  reason: collision with root package name */
    public static Field f1931f;
    public static Field g;

    /* renamed from: i  reason: collision with root package name */
    public static Field f1932i;

    /* renamed from: c  reason: collision with root package name */
    public Activity f1933c;

    /* JADX WARNING: Can't wrap try/catch for region: R(3:34|35|36) */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x006c, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:34:0x006b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(androidx.lifecycle.C0225t r3, androidx.lifecycle.C0219m r4) {
        /*
            r2 = this;
            androidx.lifecycle.m r3 = androidx.lifecycle.C0219m.ON_DESTROY
            if (r4 == r3) goto L_0x0005
            return
        L_0x0005:
            int r3 = f1930d
            r4 = 1
            if (r3 != 0) goto L_0x0032
            java.lang.Class<android.view.inputmethod.InputMethodManager> r3 = android.view.inputmethod.InputMethodManager.class
            r0 = 2
            f1930d = r0     // Catch:{ NoSuchFieldException -> 0x0032 }
            java.lang.String r0 = "mServedView"
            java.lang.reflect.Field r0 = r3.getDeclaredField(r0)     // Catch:{ NoSuchFieldException -> 0x0032 }
            g = r0     // Catch:{ NoSuchFieldException -> 0x0032 }
            r0.setAccessible(r4)     // Catch:{ NoSuchFieldException -> 0x0032 }
            java.lang.String r0 = "mNextServedView"
            java.lang.reflect.Field r0 = r3.getDeclaredField(r0)     // Catch:{ NoSuchFieldException -> 0x0032 }
            f1932i = r0     // Catch:{ NoSuchFieldException -> 0x0032 }
            r0.setAccessible(r4)     // Catch:{ NoSuchFieldException -> 0x0032 }
            java.lang.String r0 = "mH"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r0)     // Catch:{ NoSuchFieldException -> 0x0032 }
            f1931f = r3     // Catch:{ NoSuchFieldException -> 0x0032 }
            r3.setAccessible(r4)     // Catch:{ NoSuchFieldException -> 0x0032 }
            f1930d = r4     // Catch:{ NoSuchFieldException -> 0x0032 }
        L_0x0032:
            int r3 = f1930d
            if (r3 != r4) goto L_0x0073
            android.app.Activity r3 = r2.f1933c
            java.lang.String r4 = "input_method"
            java.lang.Object r3 = r3.getSystemService(r4)
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            java.lang.reflect.Field r4 = f1931f     // Catch:{ IllegalAccessException -> 0x0073 }
            java.lang.Object r4 = r4.get(r3)     // Catch:{ IllegalAccessException -> 0x0073 }
            if (r4 != 0) goto L_0x0049
            return
        L_0x0049:
            monitor-enter(r4)
            java.lang.reflect.Field r0 = g     // Catch:{ IllegalAccessException -> 0x006f, ClassCastException -> 0x006d }
            java.lang.Object r0 = r0.get(r3)     // Catch:{ IllegalAccessException -> 0x006f, ClassCastException -> 0x006d }
            android.view.View r0 = (android.view.View) r0     // Catch:{ IllegalAccessException -> 0x006f, ClassCastException -> 0x006d }
            if (r0 != 0) goto L_0x0058
            monitor-exit(r4)     // Catch:{ all -> 0x0056 }
            return
        L_0x0056:
            r3 = move-exception
            goto L_0x0071
        L_0x0058:
            boolean r0 = r0.isAttachedToWindow()     // Catch:{ all -> 0x0056 }
            if (r0 == 0) goto L_0x0060
            monitor-exit(r4)     // Catch:{ all -> 0x0056 }
            return
        L_0x0060:
            java.lang.reflect.Field r0 = f1932i     // Catch:{ IllegalAccessException -> 0x006b }
            r1 = 0
            r0.set(r3, r1)     // Catch:{ IllegalAccessException -> 0x006b }
            monitor-exit(r4)     // Catch:{ all -> 0x0056 }
            r3.isActive()
            goto L_0x0073
        L_0x006b:
            monitor-exit(r4)     // Catch:{ all -> 0x0056 }
            return
        L_0x006d:
            monitor-exit(r4)     // Catch:{ all -> 0x0056 }
            return
        L_0x006f:
            monitor-exit(r4)     // Catch:{ all -> 0x0056 }
            return
        L_0x0071:
            monitor-exit(r4)     // Catch:{ all -> 0x0056 }
            throw r3
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.ImmLeaksCleaner.a(androidx.lifecycle.t, androidx.lifecycle.m):void");
    }
}
