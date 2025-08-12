package l;

import a.C0073a;
import android.os.Looper;
import e0.d;

/* renamed from: l.a  reason: case insensitive filesystem */
public final class C0368a extends C0073a {

    /* renamed from: b  reason: collision with root package name */
    public static volatile C0368a f5190b;

    /* renamed from: c  reason: collision with root package name */
    public static final d f5191c = new d(1);

    /* renamed from: a  reason: collision with root package name */
    public final c f5192a = new c();

    public static C0368a E() {
        if (f5190b != null) {
            return f5190b;
        }
        synchronized (C0368a.class) {
            try {
                if (f5190b == null) {
                    f5190b = new C0368a();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f5190b;
    }

    public final void F(Runnable runnable) {
        c cVar = this.f5192a;
        if (cVar.f5196c == null) {
            synchronized (cVar.f5194a) {
                try {
                    if (cVar.f5196c == null) {
                        cVar.f5196c = c.E(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        cVar.f5196c.post(runnable);
    }
}
