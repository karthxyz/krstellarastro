package c0;

import B0.b;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: c0.a  reason: case insensitive filesystem */
public final class C0297a implements Runnable {

    /* renamed from: o  reason: collision with root package name */
    public static Handler f4104o;

    /* renamed from: c  reason: collision with root package name */
    public final C0303g f4105c = new C0303g(this, new C0302f(this));

    /* renamed from: d  reason: collision with root package name */
    public volatile int f4106d = 1;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f4107f = new AtomicBoolean();
    public final AtomicBoolean g = new AtomicBoolean();

    /* renamed from: i  reason: collision with root package name */
    public boolean f4108i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ C0298b f4109j;

    public C0297a(C0298b bVar) {
        this.f4109j = bVar;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (C0297a.class) {
            try {
                if (f4104o == null) {
                    f4104o = new Handler(Looper.getMainLooper());
                }
                handler = f4104o;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        handler.post(new b(5, this, obj));
    }

    public final void run() {
        this.f4108i = false;
        this.f4109j.executePendingTask();
    }
}
