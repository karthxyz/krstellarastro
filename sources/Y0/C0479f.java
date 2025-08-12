package y0;

import A0.j;
import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import a.C0073a;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.lifecycle.O;
import e1.p;
import f1.g;
import java.util.LinkedHashMap;
import m1.C0541v;
import m1.r;
import n1.c;
import o1.q;
import t0.C0408d;
import t0.x;

/* renamed from: y0.f  reason: case insensitive filesystem */
public final class C0479f extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5923i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f5924j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ C0408d f5925o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ C0480g f5926p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0479f(C0408d dVar, C0480g gVar, d dVar2) {
        super(2, dVar2);
        this.f5925o = dVar;
        this.f5926p = gVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0479f) k((d) obj2, (q) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        C0479f fVar = new C0479f(this.f5925o, this.f5926p, dVar);
        fVar.f5924j = obj;
        return fVar;
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [f1.j, java.lang.Object, java.io.Serializable] */
    public final Object m(Object obj) {
        C0477d dVar;
        Object obj2 = a.f1858c;
        int i2 = this.f5923i;
        if (i2 == 0) {
            C0512d.G(obj);
            q qVar = (q) this.f5924j;
            NetworkRequest d2 = this.f5925o.d();
            if (d2 == null) {
                o1.p pVar = (o1.p) qVar;
                pVar.getClass();
                pVar.c((Throwable) null);
                return i.f1776a;
            }
            c cVar = new c(2, C0541v.m(qVar, (r) null, 0, new C0478e(this.f5926p, qVar, (d) null), 3), qVar);
            if (Build.VERSION.SDK_INT >= 30) {
                j jVar = j.f5933a;
                ConnectivityManager connectivityManager = this.f5926p.f5927a;
                jVar.getClass();
                g.e(connectivityManager, "connManager");
                synchronized (j.f5934b) {
                    LinkedHashMap linkedHashMap = j.f5935c;
                    boolean isEmpty = linkedHashMap.isEmpty();
                    linkedHashMap.put(cVar, d2);
                    if (isEmpty) {
                        x.e().a(n.f5944a, "NetworkRequestConstraintController register shared callback");
                        connectivityManager.registerDefaultNetworkCallback(jVar);
                    }
                }
                dVar = new C0477d(cVar, connectivityManager, jVar, 1);
            } else {
                int i3 = j.f17c;
                ConnectivityManager connectivityManager2 = this.f5926p.f5927a;
                g.e(connectivityManager2, "connManager");
                j jVar2 = new j(cVar);
                ? obj3 = new Object();
                try {
                    x.e().a(n.f5944a, "NetworkRequestConstraintController register callback");
                    connectivityManager2.registerNetworkCallback(d2, jVar2);
                    obj3.f4913c = true;
                } catch (RuntimeException e2) {
                    if (e2.getClass().getName().endsWith("TooManyRequestsException")) {
                        x.e().b(n.f5944a, "NetworkRequestConstraintController couldn't register callback", e2);
                        cVar.f(new C0475b(7));
                    } else {
                        throw e2;
                    }
                }
                dVar = new C0477d(obj3, connectivityManager2, jVar2, 0);
            }
            O o2 = new O(dVar, 3);
            this.f5923i = 1;
            if (C0073a.c(qVar, o2, this) == obj2) {
                return obj2;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return i.f1776a;
    }
}
