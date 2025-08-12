package androidx.work.impl;

import B.d;
import C0.b;
import C0.c;
import C0.e;
import C0.f;
import C0.h;
import C0.i;
import C0.l;
import C0.m;
import C0.q;
import C0.s;
import android.content.Context;
import f.O;
import f1.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k0.C0367a;
import u0.C0429c;
import u0.t;

public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: m  reason: collision with root package name */
    public volatile q f4064m;
    public volatile c n;

    /* renamed from: o  reason: collision with root package name */
    public volatile s f4065o;

    /* renamed from: p  reason: collision with root package name */
    public volatile i f4066p;

    /* renamed from: q  reason: collision with root package name */
    public volatile l f4067q;

    /* renamed from: r  reason: collision with root package name */
    public volatile m f4068r;

    /* renamed from: s  reason: collision with root package name */
    public volatile e f4069s;

    public final g0.m d() {
        return new g0.m(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    public final k0.c e(g0.e eVar) {
        d dVar = new d(eVar, new O((Object) this));
        Context context = eVar.f4936a;
        g.e(context, "context");
        return eVar.f4938c.b(new C0367a(context, eVar.f4937b, dVar, false, false));
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, C0.c] */
    public final c f() {
        c cVar;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    ? obj = new Object();
                    obj.f122c = this;
                    obj.f123d = new b(this, 0);
                    this.n = obj;
                }
                cVar = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public final List g(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0429c(13, 14, 10));
        arrayList.add(new t(0));
        arrayList.add(new C0429c(16, 17, 11));
        arrayList.add(new C0429c(17, 18, 12));
        arrayList.add(new C0429c(18, 19, 13));
        arrayList.add(new t(1));
        arrayList.add(new C0429c(20, 21, 14));
        arrayList.add(new C0429c(22, 23, 15));
        return arrayList;
    }

    public final Set i() {
        return new HashSet();
    }

    public final Map j() {
        HashMap hashMap = new HashMap();
        hashMap.put(q.class, Collections.emptyList());
        hashMap.put(c.class, Collections.emptyList());
        hashMap.put(s.class, Collections.emptyList());
        hashMap.put(i.class, Collections.emptyList());
        hashMap.put(l.class, Collections.emptyList());
        hashMap.put(m.class, Collections.emptyList());
        hashMap.put(e.class, Collections.emptyList());
        hashMap.put(f.class, Collections.emptyList());
        return hashMap;
    }

    public final e l() {
        e eVar;
        if (this.f4069s != null) {
            return this.f4069s;
        }
        synchronized (this) {
            try {
                if (this.f4069s == null) {
                    this.f4069s = new e((WorkDatabase) this);
                }
                eVar = this.f4069s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [C0.i, java.lang.Object] */
    public final i p() {
        i iVar;
        if (this.f4066p != null) {
            return this.f4066p;
        }
        synchronized (this) {
            try {
                if (this.f4066p == null) {
                    ? obj = new Object();
                    obj.f137c = this;
                    obj.f138d = new b(this, 2);
                    obj.f139f = new h(this, 0);
                    obj.g = new h(this, 1);
                    this.f4066p = obj;
                }
                iVar = this.f4066p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public final l r() {
        l lVar;
        if (this.f4067q != null) {
            return this.f4067q;
        }
        synchronized (this) {
            try {
                if (this.f4067q == null) {
                    this.f4067q = new l(this, 0);
                }
                lVar = this.f4067q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    public final m s() {
        m mVar;
        if (this.f4068r != null) {
            return this.f4068r;
        }
        synchronized (this) {
            try {
                if (this.f4068r == null) {
                    this.f4068r = new m((WorkDatabase) this);
                }
                mVar = this.f4068r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    public final q t() {
        q qVar;
        if (this.f4064m != null) {
            return this.f4064m;
        }
        synchronized (this) {
            try {
                if (this.f4064m == null) {
                    this.f4064m = new q(this);
                }
                qVar = this.f4064m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, C0.s] */
    public final s u() {
        s sVar;
        if (this.f4065o != null) {
            return this.f4065o;
        }
        synchronized (this) {
            try {
                if (this.f4065o == null) {
                    ? obj = new Object();
                    obj.f189a = this;
                    obj.f190b = new b(this, 6);
                    new h(this, 20);
                    this.f4065o = obj;
                }
                sVar = this.f4065o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }
}
