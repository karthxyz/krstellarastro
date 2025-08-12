package androidx.lifecycle;

import A.a;
import android.os.Looper;
import f1.g;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import l.C0368a;
import m.C0369a;
import m.b;
import m.c;
import m.d;

/* renamed from: androidx.lifecycle.v  reason: case insensitive filesystem */
public final class C0227v extends C0221o {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3473a = true;

    /* renamed from: b  reason: collision with root package name */
    public C0369a f3474b = new C0369a();

    /* renamed from: c  reason: collision with root package name */
    public C0220n f3475c = C0220n.f3466d;

    /* renamed from: d  reason: collision with root package name */
    public final WeakReference f3476d;

    /* renamed from: e  reason: collision with root package name */
    public int f3477e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3478f;
    public boolean g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f3479h = new ArrayList();

    public C0227v(C0225t tVar) {
        g.e(tVar, "provider");
        new AtomicReference();
        this.f3476d = new WeakReference(tVar);
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [androidx.lifecycle.u, java.lang.Object] */
    public final void a(C0224s sVar) {
        r rVar;
        C0225t tVar;
        ArrayList arrayList = this.f3479h;
        g.e(sVar, "observer");
        d("addObserver");
        C0220n nVar = this.f3475c;
        C0220n nVar2 = C0220n.f3465c;
        if (nVar != nVar2) {
            nVar2 = C0220n.f3466d;
        }
        ? obj = new Object();
        HashMap hashMap = C0229x.f3481a;
        boolean z2 = sVar instanceof r;
        boolean z3 = sVar instanceof C0211e;
        boolean z4 = false;
        if (z2 && z3) {
            rVar = new DefaultLifecycleObserverAdapter((C0211e) sVar, (r) sVar);
        } else if (z3) {
            rVar = new DefaultLifecycleObserverAdapter((C0211e) sVar, (r) null);
        } else if (z2) {
            rVar = (r) sVar;
        } else {
            Class<?> cls = sVar.getClass();
            if (C0229x.c(cls) == 2) {
                Object obj2 = C0229x.f3482b.get(cls);
                g.b(obj2);
                List list = (List) obj2;
                if (list.size() != 1) {
                    int size = list.size();
                    C0214h[] hVarArr = new C0214h[size];
                    if (size <= 0) {
                        rVar = new CompositeGeneratedAdaptersObserver(hVarArr);
                    } else {
                        C0229x.a((Constructor) list.get(0), sVar);
                        throw null;
                    }
                } else {
                    C0229x.a((Constructor) list.get(0), sVar);
                    throw null;
                }
            } else {
                rVar = new ReflectiveGenericLifecycleObserver(sVar);
            }
        }
        obj.f3472b = rVar;
        obj.f3471a = nVar2;
        if (((C0226u) this.f3474b.c(sVar, obj)) == null && (tVar = (C0225t) this.f3476d.get()) != null) {
            if (this.f3477e != 0 || this.f3478f) {
                z4 = true;
            }
            C0220n c3 = c(sVar);
            this.f3477e++;
            while (obj.f3471a.compareTo(c3) < 0 && this.f3474b.f5236i.containsKey(sVar)) {
                arrayList.add(obj.f3471a);
                C0217k kVar = C0219m.Companion;
                C0220n nVar3 = obj.f3471a;
                kVar.getClass();
                C0219m b3 = C0217k.b(nVar3);
                if (b3 != null) {
                    obj.a(tVar, b3);
                    arrayList.remove(arrayList.size() - 1);
                    c3 = c(sVar);
                } else {
                    throw new IllegalStateException("no event up from " + obj.f3471a);
                }
            }
            if (!z4) {
                h();
            }
            this.f3477e--;
        }
    }

    public final void b(C0224s sVar) {
        g.e(sVar, "observer");
        d("removeObserver");
        this.f3474b.b(sVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: androidx.lifecycle.n} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.lifecycle.C0220n c(androidx.lifecycle.C0224s r4) {
        /*
            r3 = this;
            m.a r0 = r3.f3474b
            java.util.HashMap r0 = r0.f5236i
            boolean r1 = r0.containsKey(r4)
            r2 = 0
            if (r1 == 0) goto L_0x0014
            java.lang.Object r4 = r0.get(r4)
            m.c r4 = (m.c) r4
            m.c r4 = r4.g
            goto L_0x0015
        L_0x0014:
            r4 = r2
        L_0x0015:
            if (r4 == 0) goto L_0x0020
            java.lang.Object r4 = r4.f5241d
            androidx.lifecycle.u r4 = (androidx.lifecycle.C0226u) r4
            if (r4 == 0) goto L_0x0020
            androidx.lifecycle.n r4 = r4.f3471a
            goto L_0x0021
        L_0x0020:
            r4 = r2
        L_0x0021:
            java.util.ArrayList r0 = r3.f3479h
            boolean r1 = r0.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L_0x0038
            int r1 = r0.size()
            int r1 = r1 + -1
            java.lang.Object r0 = r0.get(r1)
            r2 = r0
            androidx.lifecycle.n r2 = (androidx.lifecycle.C0220n) r2
        L_0x0038:
            androidx.lifecycle.n r0 = r3.f3475c
            java.lang.String r1 = "state1"
            f1.g.e(r0, r1)
            if (r4 == 0) goto L_0x0048
            int r1 = r4.compareTo(r0)
            if (r1 >= 0) goto L_0x0048
            goto L_0x0049
        L_0x0048:
            r4 = r0
        L_0x0049:
            if (r2 == 0) goto L_0x0052
            int r0 = r2.compareTo(r4)
            if (r0 >= 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r2 = r4
        L_0x0053:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0227v.c(androidx.lifecycle.s):androidx.lifecycle.n");
    }

    public final void d(String str) {
        if (this.f3473a) {
            C0368a.E().f5192a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(a.s("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(C0219m mVar) {
        g.e(mVar, "event");
        d("handleLifecycleEvent");
        f(mVar.a());
    }

    public final void f(C0220n nVar) {
        C0220n nVar2 = this.f3475c;
        if (nVar2 != nVar) {
            C0220n nVar3 = C0220n.f3466d;
            C0220n nVar4 = C0220n.f3465c;
            if (nVar2 == nVar3 && nVar == nVar4) {
                throw new IllegalStateException(("no event down from " + this.f3475c + " in component " + this.f3476d.get()).toString());
            }
            this.f3475c = nVar;
            if (this.f3478f || this.f3477e != 0) {
                this.g = true;
                return;
            }
            this.f3478f = true;
            h();
            this.f3478f = false;
            if (this.f3475c == nVar4) {
                this.f3474b = new C0369a();
            }
        }
    }

    public final void g() {
        C0220n nVar = C0220n.f3467f;
        d("setCurrentState");
        f(nVar);
    }

    public final void h() {
        C0225t tVar = (C0225t) this.f3476d.get();
        if (tVar != null) {
            while (true) {
                C0369a aVar = this.f3474b;
                if (aVar.g != 0) {
                    c cVar = aVar.f5246c;
                    g.b(cVar);
                    C0220n nVar = ((C0226u) cVar.f5241d).f3471a;
                    c cVar2 = this.f3474b.f5247d;
                    g.b(cVar2);
                    C0220n nVar2 = ((C0226u) cVar2.f5241d).f3471a;
                    if (nVar == nVar2 && this.f3475c == nVar2) {
                        break;
                    }
                    this.g = false;
                    C0220n nVar3 = this.f3475c;
                    c cVar3 = this.f3474b.f5246c;
                    g.b(cVar3);
                    if (nVar3.compareTo(((C0226u) cVar3.f5241d).f3471a) < 0) {
                        C0369a aVar2 = this.f3474b;
                        b bVar = new b(aVar2.f5247d, aVar2.f5246c, 1);
                        aVar2.f5248f.put(bVar, Boolean.FALSE);
                        while (bVar.hasNext() && !this.g) {
                            Map.Entry entry = (Map.Entry) bVar.next();
                            g.d(entry, "next()");
                            C0224s sVar = (C0224s) entry.getKey();
                            C0226u uVar = (C0226u) entry.getValue();
                            while (uVar.f3471a.compareTo(this.f3475c) > 0 && !this.g && this.f3474b.f5236i.containsKey(sVar)) {
                                C0217k kVar = C0219m.Companion;
                                C0220n nVar4 = uVar.f3471a;
                                kVar.getClass();
                                C0219m a3 = C0217k.a(nVar4);
                                if (a3 != null) {
                                    this.f3479h.add(a3.a());
                                    uVar.a(tVar, a3);
                                    ArrayList arrayList = this.f3479h;
                                    arrayList.remove(arrayList.size() - 1);
                                } else {
                                    throw new IllegalStateException("no event down from " + uVar.f3471a);
                                }
                            }
                        }
                    }
                    c cVar4 = this.f3474b.f5247d;
                    if (!this.g && cVar4 != null && this.f3475c.compareTo(((C0226u) cVar4.f5241d).f3471a) > 0) {
                        C0369a aVar3 = this.f3474b;
                        aVar3.getClass();
                        d dVar = new d(aVar3);
                        aVar3.f5248f.put(dVar, Boolean.FALSE);
                        while (dVar.hasNext() && !this.g) {
                            Map.Entry entry2 = (Map.Entry) dVar.next();
                            C0224s sVar2 = (C0224s) entry2.getKey();
                            C0226u uVar2 = (C0226u) entry2.getValue();
                            while (uVar2.f3471a.compareTo(this.f3475c) < 0 && !this.g && this.f3474b.f5236i.containsKey(sVar2)) {
                                this.f3479h.add(uVar2.f3471a);
                                C0217k kVar2 = C0219m.Companion;
                                C0220n nVar5 = uVar2.f3471a;
                                kVar2.getClass();
                                C0219m b3 = C0217k.b(nVar5);
                                if (b3 != null) {
                                    uVar2.a(tVar, b3);
                                    ArrayList arrayList2 = this.f3479h;
                                    arrayList2.remove(arrayList2.size() - 1);
                                } else {
                                    throw new IllegalStateException("no event up from " + uVar2.f3471a);
                                }
                            }
                        }
                    }
                } else {
                    break;
                }
            }
            this.g = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }
}
