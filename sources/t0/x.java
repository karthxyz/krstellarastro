package t0;

import android.util.Log;

public final class x {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f5503b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static volatile x f5504c;

    /* renamed from: a  reason: collision with root package name */
    public final int f5505a;

    public x(int i2) {
        this.f5505a = i2;
    }

    public static x e() {
        x xVar;
        synchronized (f5503b) {
            try {
                if (f5504c == null) {
                    f5504c = new x(3);
                }
                xVar = f5504c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVar;
    }

    public static String g(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            str = str.substring(0, 20);
        }
        sb.append(str);
        return sb.toString();
    }

    public final void a(String str, String str2) {
        if (this.f5505a <= 3) {
            Log.d(str, str2);
        }
    }

    public final void b(String str, String str2, Throwable th) {
        if (this.f5505a <= 3) {
            Log.d(str, str2, th);
        }
    }

    public final void c(String str, String str2) {
        if (this.f5505a <= 6) {
            Log.e(str, str2);
        }
    }

    public final void d(String str, String str2, Throwable th) {
        if (this.f5505a <= 6) {
            Log.e(str, str2, th);
        }
    }

    public final void f(String str, String str2) {
        if (this.f5505a <= 4) {
            Log.i(str, str2);
        }
    }

    public final void h(String str, String str2) {
        if (this.f5505a <= 5) {
            Log.w(str, str2);
        }
    }
}
