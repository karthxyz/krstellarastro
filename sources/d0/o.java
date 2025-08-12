package D0;

import A0.g;
import B0.b;
import f.r;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public final class o implements Executor {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f210c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f211d;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayDeque f212f;
    public final Executor g;

    /* renamed from: i  reason: collision with root package name */
    public Runnable f213i;

    public o(r rVar) {
        this.f210c = 1;
        this.f211d = new Object();
        this.f212f = new ArrayDeque();
        this.g = rVar;
    }

    private final void a(Runnable runnable) {
        synchronized (this.f211d) {
            try {
                this.f212f.add(new b(this, 1, runnable, false));
                if (this.f213i == null) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b(Runnable runnable) {
        synchronized (this.f211d) {
            try {
                this.f212f.add(new g(3, this, runnable));
                if (this.f213i == null) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void e() {
        synchronized (this.f211d) {
            try {
                Runnable runnable = (Runnable) this.f212f.poll();
                this.f213i = runnable;
                if (runnable != null) {
                    this.g.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c() {
        boolean z2;
        synchronized (this.f211d) {
            z2 = !this.f212f.isEmpty();
        }
        return z2;
    }

    public final void d() {
        switch (this.f210c) {
            case 0:
                Runnable runnable = (Runnable) this.f212f.poll();
                this.f213i = runnable;
                if (runnable != null) {
                    this.g.execute(runnable);
                    return;
                }
                return;
            case 1:
                e();
                return;
            default:
                synchronized (this.f211d) {
                    Object poll = this.f212f.poll();
                    Runnable runnable2 = (Runnable) poll;
                    this.f213i = runnable2;
                    if (poll != null) {
                        this.g.execute(runnable2);
                    }
                }
                return;
        }
    }

    public final void execute(Runnable runnable) {
        switch (this.f210c) {
            case 0:
                a(runnable);
                return;
            case 1:
                b(runnable);
                return;
            default:
                f1.g.e(runnable, "command");
                synchronized (this.f211d) {
                    this.f212f.offer(new g(4, runnable, this));
                    if (this.f213i == null) {
                        d();
                    }
                }
                return;
        }
    }

    public o(Executor executor, int i2) {
        this.f210c = i2;
        switch (i2) {
            case 2:
                f1.g.e(executor, "executor");
                this.g = executor;
                this.f212f = new ArrayDeque();
                this.f211d = new Object();
                return;
            default:
                this.g = executor;
                this.f212f = new ArrayDeque();
                this.f211d = new Object();
                return;
        }
    }
}
