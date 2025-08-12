package androidx.lifecycle;

import A.a;
import H0.C0016f0;
import android.os.Looper;
import b0.C0292d;
import java.util.Map;
import l.C0368a;
import m.c;
import m.d;
import m.f;
import t0.C0397B;
import t0.C0398C;

public abstract class A {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f3392k = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f3393a;

    /* renamed from: b  reason: collision with root package name */
    public final f f3394b;

    /* renamed from: c  reason: collision with root package name */
    public int f3395c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3396d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f3397e;

    /* renamed from: f  reason: collision with root package name */
    public volatile Object f3398f;
    public int g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3399h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3400i;

    /* renamed from: j  reason: collision with root package name */
    public final C0016f0 f3401j;

    public A() {
        this.f3393a = new Object();
        this.f3394b = new f();
        this.f3395c = 0;
        Object obj = f3392k;
        this.f3398f = obj;
        this.f3401j = new C0016f0(this, 4);
        this.f3397e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        C0368a.E().f5192a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(a.s("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(C0231z zVar) {
        if (zVar.f3484d) {
            if (!zVar.e()) {
                zVar.b(false);
                return;
            }
            int i2 = zVar.f3485f;
            int i3 = this.g;
            if (i2 < i3) {
                zVar.f3485f = i3;
                zVar.f3483c.b(this.f3397e);
            }
        }
    }

    public final void c(C0231z zVar) {
        if (this.f3399h) {
            this.f3400i = true;
            return;
        }
        this.f3399h = true;
        do {
            this.f3400i = false;
            if (zVar == null) {
                f fVar = this.f3394b;
                fVar.getClass();
                d dVar = new d(fVar);
                fVar.f5248f.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((C0231z) ((Map.Entry) dVar.next()).getValue());
                    if (this.f3400i) {
                        break;
                    }
                }
            } else {
                b(zVar);
                zVar = null;
            }
        } while (this.f3400i);
        this.f3399h = false;
    }

    public final void d(C0225t tVar, C0292d dVar) {
        Object obj;
        a("observe");
        if (((C0227v) tVar.getLifecycle()).f3475c != C0220n.f3465c) {
            LiveData$LifecycleBoundObserver liveData$LifecycleBoundObserver = new LiveData$LifecycleBoundObserver(this, tVar, dVar);
            f fVar = this.f3394b;
            c a3 = fVar.a(dVar);
            if (a3 != null) {
                obj = a3.f5241d;
            } else {
                c cVar = new c(dVar, liveData$LifecycleBoundObserver);
                fVar.g++;
                c cVar2 = fVar.f5247d;
                if (cVar2 == null) {
                    fVar.f5246c = cVar;
                } else {
                    cVar2.f5242f = cVar;
                    cVar.g = cVar2;
                }
                fVar.f5247d = cVar;
                obj = null;
            }
            C0231z zVar = (C0231z) obj;
            if (zVar != null && !zVar.d(tVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (zVar == null) {
                tVar.getLifecycle().a(liveData$LifecycleBoundObserver);
            }
        }
    }

    public final void e(C c3) {
        Object obj;
        a("observeForever");
        C0231z zVar = new C0231z(this, c3);
        f fVar = this.f3394b;
        c a3 = fVar.a(c3);
        if (a3 != null) {
            obj = a3.f5241d;
        } else {
            c cVar = new c(c3, zVar);
            fVar.g++;
            c cVar2 = fVar.f5247d;
            if (cVar2 == null) {
                fVar.f5246c = cVar;
            } else {
                cVar2.f5242f = cVar;
                cVar.g = cVar2;
            }
            fVar.f5247d = cVar;
            obj = null;
        }
        C0231z zVar2 = (C0231z) obj;
        if (zVar2 instanceof LiveData$LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (zVar2 == null) {
            zVar.b(true);
        }
    }

    public void f() {
    }

    public void g() {
    }

    public void h(C c3) {
        a("removeObserver");
        C0231z zVar = (C0231z) this.f3394b.b(c3);
        if (zVar != null) {
            zVar.c();
            zVar.b(false);
        }
    }

    public abstract void i(Object obj);

    public A(int i2) {
        C0397B b3 = C0398C.f5424c;
        this.f3393a = new Object();
        this.f3394b = new f();
        this.f3395c = 0;
        this.f3398f = f3392k;
        this.f3401j = new C0016f0(this, 4);
        this.f3397e = b3;
        this.g = 0;
    }
}
