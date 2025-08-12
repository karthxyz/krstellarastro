package androidx.emoji2.text;

import A.a;
import A0.o;
import H.i;
import H.j;
import T1.g;
import a.C0073a;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.activity.d;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class p implements i {

    /* renamed from: c  reason: collision with root package name */
    public final Context f3115c;

    /* renamed from: d  reason: collision with root package name */
    public final o f3116d;

    /* renamed from: f  reason: collision with root package name */
    public final g f3117f;
    public final Object g = new Object();

    /* renamed from: i  reason: collision with root package name */
    public Handler f3118i;

    /* renamed from: j  reason: collision with root package name */
    public Executor f3119j;

    /* renamed from: o  reason: collision with root package name */
    public ThreadPoolExecutor f3120o;

    /* renamed from: p  reason: collision with root package name */
    public C0073a f3121p;

    public p(Context context, o oVar) {
        g gVar = q.f3122d;
        C0073a.g(context, "Context cannot be null");
        this.f3115c = context.getApplicationContext();
        this.f3116d = oVar;
        this.f3117f = gVar;
    }

    public final void a() {
        synchronized (this.g) {
            try {
                this.f3121p = null;
                Handler handler = this.f3118i;
                if (handler != null) {
                    handler.removeCallbacks((Runnable) null);
                }
                this.f3118i = null;
                ThreadPoolExecutor threadPoolExecutor = this.f3120o;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f3119j = null;
                this.f3120o = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.g) {
            try {
                if (this.f3121p != null) {
                    if (this.f3119j == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.f3120o = threadPoolExecutor;
                        this.f3119j = threadPoolExecutor;
                    }
                    this.f3119j.execute(new d(this, 3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final j c() {
        try {
            g gVar = this.f3117f;
            Context context = this.f3115c;
            o oVar = this.f3116d;
            gVar.getClass();
            i a3 = H.d.a(context, oVar);
            int i2 = a3.f317a;
            if (i2 == 0) {
                j[] jVarArr = (j[]) a3.f318b;
                if (jVarArr != null && jVarArr.length != 0) {
                    return jVarArr[0];
                }
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            throw new RuntimeException(a.p("fetchFonts failed (", i2, ")"));
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }

    public final void g(C0073a aVar) {
        synchronized (this.g) {
            this.f3121p = aVar;
        }
        b();
    }
}
