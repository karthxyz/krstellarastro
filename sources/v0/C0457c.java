package v0;

import A0.o;
import B0.b;
import C0.c;
import C0.e;
import C0.f;
import C0.j;
import D0.n;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import f.O;
import g0.q;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import m1.S;
import m1.r;
import t0.C0405a;
import t0.C0408d;
import t0.k;
import t0.x;
import u0.C0428b;
import u0.C0432f;
import u0.C0434h;
import u0.C0437k;
import u0.C0438l;
import y0.C0474a;
import y0.C0475b;
import y0.C0476c;
import y0.i;

/* renamed from: v0.c  reason: case insensitive filesystem */
public final class C0457c implements C0434h, i, C0428b {

    /* renamed from: w  reason: collision with root package name */
    public static final String f5838w = x.g("GreedyScheduler");

    /* renamed from: c  reason: collision with root package name */
    public final Context f5839c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f5840d = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final C0455a f5841f;
    public boolean g;

    /* renamed from: i  reason: collision with root package name */
    public final Object f5842i = new Object();

    /* renamed from: j  reason: collision with root package name */
    public final c f5843j;

    /* renamed from: o  reason: collision with root package name */
    public final C0432f f5844o;

    /* renamed from: p  reason: collision with root package name */
    public final e f5845p;

    /* renamed from: q  reason: collision with root package name */
    public final C0405a f5846q;

    /* renamed from: r  reason: collision with root package name */
    public final HashMap f5847r;

    /* renamed from: s  reason: collision with root package name */
    public Boolean f5848s;

    /* renamed from: t  reason: collision with root package name */
    public final O f5849t;

    /* renamed from: u  reason: collision with root package name */
    public final C0.i f5850u;

    /* renamed from: v  reason: collision with root package name */
    public final C0458d f5851v;

    public C0457c(Context context, C0405a aVar, o oVar, C0432f fVar, e eVar, C0.i iVar) {
        int i2 = C0438l.f5743a;
        this.f5843j = new c(new q(1));
        this.f5847r = new HashMap();
        this.f5839c = context;
        k kVar = aVar.f5449d;
        O o2 = aVar.g;
        this.f5841f = new C0455a(this, o2, kVar);
        this.f5851v = new C0458d(o2, eVar);
        this.f5850u = iVar;
        this.f5849t = new O(oVar);
        this.f5846q = aVar;
        this.f5844o = fVar;
        this.f5845p = eVar;
    }

    public final void a(String str) {
        Runnable runnable;
        if (this.f5848s == null) {
            this.f5848s = Boolean.valueOf(n.a(this.f5839c, this.f5846q));
        }
        boolean booleanValue = this.f5848s.booleanValue();
        String str2 = f5838w;
        if (!booleanValue) {
            x.e().f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.g) {
            this.f5844o.a(this);
            this.g = true;
        }
        x e2 = x.e();
        e2.a(str2, "Cancelling work ID " + str);
        C0455a aVar = this.f5841f;
        if (!(aVar == null || (runnable = (Runnable) aVar.f5835d.remove(str)) == null)) {
            ((Handler) aVar.f5833b.f4755a).removeCallbacks(runnable);
        }
        for (C0437k kVar : this.f5843j.c(str)) {
            this.f5851v.a(kVar);
            e eVar = this.f5845p;
            eVar.getClass();
            eVar.j(kVar, -512);
        }
    }

    public final void b(C0.o... oVarArr) {
        x e2;
        String str;
        StringBuilder sb;
        String str2;
        if (this.f5848s == null) {
            this.f5848s = Boolean.valueOf(n.a(this.f5839c, this.f5846q));
        }
        if (!this.f5848s.booleanValue()) {
            x.e().f(f5838w, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.g) {
            this.f5844o.a(this);
            this.g = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C0.o oVar : oVarArr) {
            if (!this.f5843j.a(f.p(oVar))) {
                long max = Math.max(oVar.a(), g(oVar));
                this.f5846q.f5449d.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (oVar.f152b == 1) {
                    if (currentTimeMillis < max) {
                        C0455a aVar = this.f5841f;
                        if (aVar != null) {
                            HashMap hashMap = aVar.f5835d;
                            Runnable runnable = (Runnable) hashMap.remove(oVar.f151a);
                            O o2 = aVar.f5833b;
                            if (runnable != null) {
                                ((Handler) o2.f4755a).removeCallbacks(runnable);
                            }
                            b bVar = new b(9, aVar, oVar);
                            hashMap.put(oVar.f151a, bVar);
                            aVar.f5834c.getClass();
                            ((Handler) o2.f4755a).postDelayed(bVar, max - System.currentTimeMillis());
                        }
                    } else if (oVar.e()) {
                        C0408d dVar = oVar.f159j;
                        int i2 = Build.VERSION.SDK_INT;
                        if (dVar.f5466d) {
                            e2 = x.e();
                            str = f5838w;
                            sb = new StringBuilder("Ignoring ");
                            sb.append(oVar);
                            str2 = ". Requires device idle.";
                        } else if (i2 < 24 || !dVar.f()) {
                            hashSet.add(oVar);
                            hashSet2.add(oVar.f151a);
                        } else {
                            e2 = x.e();
                            str = f5838w;
                            sb = new StringBuilder("Ignoring ");
                            sb.append(oVar);
                            str2 = ". Requires ContentUri triggers.";
                        }
                        sb.append(str2);
                        e2.a(str, sb.toString());
                    } else if (!this.f5843j.a(f.p(oVar))) {
                        x.e().a(f5838w, "Starting work for " + oVar.f151a);
                        c cVar = this.f5843j;
                        cVar.getClass();
                        int i3 = C0438l.f5743a;
                        C0437k d2 = cVar.d(f.p(oVar));
                        this.f5851v.b(d2);
                        e eVar = this.f5845p;
                        eVar.getClass();
                        ((C0.i) eVar.f128f).d(new D0.b(eVar, 3, d2, (Object) null));
                    }
                }
            }
        }
        synchronized (this.f5842i) {
            try {
                if (!hashSet.isEmpty()) {
                    String join = TextUtils.join(",", hashSet2);
                    x.e().a(f5838w, "Starting tracking for " + join);
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        C0.o oVar2 = (C0.o) it.next();
                        j p2 = f.p(oVar2);
                        if (!this.f5840d.containsKey(p2)) {
                            this.f5840d.put(p2, y0.n.a(this.f5849t, oVar2, (r) this.f5850u.f138d, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void c(C0.o oVar, C0476c cVar) {
        j p2 = f.p(oVar);
        boolean z2 = cVar instanceof C0474a;
        e eVar = this.f5845p;
        C0458d dVar = this.f5851v;
        String str = f5838w;
        c cVar2 = this.f5843j;
        if (!z2) {
            x e2 = x.e();
            e2.a(str, "Constraints not met: Cancelling work ID " + p2);
            C0437k b3 = cVar2.b(p2);
            if (b3 != null) {
                dVar.a(b3);
                int i2 = ((C0475b) cVar).f5916a;
                eVar.getClass();
                eVar.j(b3, i2);
            }
        } else if (!cVar2.a(p2)) {
            x e3 = x.e();
            e3.a(str, "Constraints met: Scheduling work ID " + p2);
            C0437k d2 = cVar2.d(p2);
            dVar.b(d2);
            eVar.getClass();
            ((C0.i) eVar.f128f).d(new D0.b(eVar, 3, d2, (Object) null));
        }
    }

    public final boolean d() {
        return false;
    }

    public final void e(j jVar, boolean z2) {
        C0437k b3 = this.f5843j.b(jVar);
        if (b3 != null) {
            this.f5851v.a(b3);
        }
        f(jVar);
        if (!z2) {
            synchronized (this.f5842i) {
                this.f5847r.remove(jVar);
            }
        }
    }

    public final void f(j jVar) {
        S s2;
        synchronized (this.f5842i) {
            s2 = (S) this.f5840d.remove(jVar);
        }
        if (s2 != null) {
            x e2 = x.e();
            String str = f5838w;
            e2.a(str, "Stopping tracking for " + jVar);
            s2.a((CancellationException) null);
        }
    }

    public final long g(C0.o oVar) {
        long max;
        synchronized (this.f5842i) {
            try {
                j p2 = f.p(oVar);
                C0456b bVar = (C0456b) this.f5847r.get(p2);
                if (bVar == null) {
                    int i2 = oVar.f160k;
                    this.f5846q.f5449d.getClass();
                    bVar = new C0456b(i2, System.currentTimeMillis());
                    this.f5847r.put(p2, bVar);
                }
                max = (((long) Math.max((oVar.f160k - bVar.f5836a) - 5, 0)) * 30000) + bVar.f5837b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return max;
    }
}
