package androidx.work.impl;

import C0.i;
import C0.l;
import C0.q;
import C0.s;
import D0.o;
import U0.n;
import U0.p;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import com.google.android.gms.actions.SearchIntents;
import f1.g;
import g0.e;
import g0.f;
import g0.m;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import l0.c;

public abstract class WorkDatabase {

    /* renamed from: a  reason: collision with root package name */
    public volatile c f4053a;

    /* renamed from: b  reason: collision with root package name */
    public Executor f4054b;

    /* renamed from: c  reason: collision with root package name */
    public o f4055c;

    /* renamed from: d  reason: collision with root package name */
    public k0.c f4056d;

    /* renamed from: e  reason: collision with root package name */
    public final m f4057e = d();

    /* renamed from: f  reason: collision with root package name */
    public boolean f4058f;
    public List g;

    /* renamed from: h  reason: collision with root package name */
    public final LinkedHashMap f4059h = new LinkedHashMap();

    /* renamed from: i  reason: collision with root package name */
    public final ReentrantReadWriteLock f4060i = new ReentrantReadWriteLock();

    /* renamed from: j  reason: collision with root package name */
    public final ThreadLocal f4061j = new ThreadLocal();

    /* renamed from: k  reason: collision with root package name */
    public final Map f4062k;

    /* renamed from: l  reason: collision with root package name */
    public final LinkedHashMap f4063l;

    public WorkDatabase() {
        Map synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        g.d(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f4062k = synchronizedMap;
        this.f4063l = new LinkedHashMap();
    }

    public static Object q(Class cls, k0.c cVar) {
        if (cls.isInstance(cVar)) {
            return cVar;
        }
        if (cVar instanceof f) {
            return q(cls, ((f) cVar).a());
        }
        return null;
    }

    public final void a() {
        boolean z2;
        if (!this.f4058f) {
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!(!z2)) {
                throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
            }
        }
    }

    public final void b() {
        if (!h().m().l() && this.f4061j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public final void c() {
        a();
        a();
        c m2 = h().m();
        this.f4057e.e(m2);
        if (m2.o()) {
            m2.b();
        } else {
            m2.a();
        }
    }

    public abstract m d();

    public abstract k0.c e(e eVar);

    public abstract C0.c f();

    public List g(LinkedHashMap linkedHashMap) {
        g.e(linkedHashMap, "autoMigrationSpecs");
        return n.f1787c;
    }

    public final k0.c h() {
        k0.c cVar = this.f4056d;
        if (cVar != null) {
            return cVar;
        }
        g.h("internalOpenHelper");
        throw null;
    }

    public Set i() {
        return p.f1789c;
    }

    public Map j() {
        return U0.o.f1788c;
    }

    public final void k() {
        h().m().f();
        if (!h().m().l()) {
            m mVar = this.f4057e;
            if (mVar.f4964f.compareAndSet(false, true)) {
                Executor executor = mVar.f4959a.f4054b;
                if (executor != null) {
                    executor.execute(mVar.f4970m);
                } else {
                    g.h("internalQueryExecutor");
                    throw null;
                }
            }
        }
    }

    public abstract C0.e l();

    public final Cursor m(k0.e eVar, CancellationSignal cancellationSignal) {
        g.e(eVar, SearchIntents.EXTRA_QUERY);
        a();
        b();
        if (cancellationSignal != null) {
            return h().m().r(eVar, cancellationSignal);
        }
        return h().m().q(eVar);
    }

    public final Object n(Callable callable) {
        c();
        try {
            Object call = callable.call();
            o();
            return call;
        } finally {
            k();
        }
    }

    public final void o() {
        h().m().s();
    }

    public abstract i p();

    public abstract l r();

    public abstract C0.m s();

    public abstract q t();

    public abstract s u();
}
