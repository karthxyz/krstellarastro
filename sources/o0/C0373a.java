package o0;

import android.os.Trace;

/* renamed from: o0.a  reason: case insensitive filesystem */
public abstract class C0373a {
    public static void a(String str, int i2) {
        Trace.beginAsyncSection(str, i2);
    }

    public static void b(String str, int i2) {
        Trace.endAsyncSection(str, i2);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }
}
