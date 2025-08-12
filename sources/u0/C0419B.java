package u0;

import C0.c;
import C0.h;
import C0.m;
import C0.o;
import C0.q;
import a.C0073a;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import com.google.common.math.a;
import f1.g;
import g0.r;
import java.util.Iterator;
import java.util.concurrent.Callable;
import l0.j;
import t0.C0413i;
import t0.s;
import t0.t;
import t0.u;
import t0.v;
import t0.x;

/* renamed from: u0.B  reason: case insensitive filesystem */
public final /* synthetic */ class C0419B implements Callable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0418A f5679c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0425H f5680d;

    public /* synthetic */ C0419B(C0418A a3, C0425H h2) {
        this.f5679c = a3;
        this.f5680d = h2;
    }

    public final Object call() {
        boolean z2;
        C0418A a3 = this.f5679c;
        boolean z3 = a3 instanceof y;
        boolean z4 = true;
        C0425H h2 = this.f5680d;
        boolean z5 = false;
        if (z3) {
            v vVar = ((y) a3).f5778a;
            q qVar = h2.f5702i;
            String str = h2.f5697c;
            int g = qVar.g(str);
            m s2 = h2.f5701h.s();
            WorkDatabase workDatabase = (WorkDatabase) s2.f145b;
            workDatabase.b();
            h hVar = (h) s2.f146c;
            j a4 = hVar.a();
            a4.c(1, str);
            try {
                workDatabase.c();
                a4.b();
                workDatabase.o();
                workDatabase.k();
                hVar.f(a4);
                if (g != 0) {
                    if (g == 2) {
                        boolean z6 = vVar instanceof u;
                        o oVar = h2.f5695a;
                        String str2 = h2.f5705l;
                        if (z6) {
                            String str3 = C0426I.f5707a;
                            x.e().f(str3, "Worker result SUCCESS for " + str2);
                            if (!oVar.f()) {
                                qVar.n(3, str);
                                g.c(vVar, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
                                C0413i iVar = ((u) vVar).f5498a;
                                g.d(iVar, "success.outputData");
                                qVar.m(str, iVar);
                                h2.f5700f.getClass();
                                long currentTimeMillis = System.currentTimeMillis();
                                c cVar = h2.f5703j;
                                Iterator it = cVar.h(str).iterator();
                                while (it.hasNext()) {
                                    String str4 = (String) it.next();
                                    if (qVar.g(str4) == 5) {
                                        r b3 = r.b(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                                        b3.c(1, str4);
                                        WorkDatabase workDatabase2 = (WorkDatabase) cVar.f122c;
                                        workDatabase2.b();
                                        Cursor v2 = C0073a.v(workDatabase2, b3);
                                        try {
                                            if (!v2.moveToFirst() || v2.getInt(0) == 0) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            if (z2) {
                                                x.e().f(C0426I.f5707a, "Setting status to enqueued for ".concat(str4));
                                                qVar.n(1, str4);
                                                qVar.l(str4, currentTimeMillis);
                                            }
                                        } finally {
                                            v2.close();
                                            b3.release();
                                        }
                                    }
                                }
                            }
                        } else if (vVar instanceof t) {
                            String str5 = C0426I.f5707a;
                            x.e().f(str5, "Worker result RETRY for " + str2);
                            h2.b(-256);
                            z5 = z4;
                            return Boolean.valueOf(z5);
                        } else {
                            String str6 = C0426I.f5707a;
                            x.e().f(str6, "Worker result FAILURE for " + str2);
                            if (!oVar.f()) {
                                if (vVar == null) {
                                    vVar = new s();
                                }
                                h2.d(vVar);
                            }
                        }
                        h2.c();
                    } else if (!a.a(g)) {
                        h2.b(-512);
                        z5 = z4;
                        return Boolean.valueOf(z5);
                    }
                }
            } catch (Throwable th) {
                hVar.f(a4);
                throw th;
            }
        } else if (a3 instanceof x) {
            h2.d(((x) a3).f5777a);
            return Boolean.valueOf(z5);
        } else if (a3 instanceof z) {
            int i2 = ((z) a3).f5779a;
            q qVar2 = h2.f5702i;
            String str7 = h2.f5697c;
            int g2 = qVar2.g(str7);
            if (g2 == 0 || a.a(g2)) {
                String str8 = C0426I.f5707a;
                x e2 = x.e();
                StringBuilder t2 = A.a.t("Status for ", str7, " is ");
                t2.append(a.u(g2));
                t2.append(" ; not doing any work");
                e2.a(str8, t2.toString());
            } else {
                String str9 = C0426I.f5707a;
                x e3 = x.e();
                StringBuilder t3 = A.a.t("Status for ", str7, " is ");
                t3.append(a.u(g2));
                t3.append("; not doing any work and rescheduling for later execution");
                e3.a(str9, t3.toString());
                qVar2.n(1, str7);
                qVar2.o(i2, str7);
                qVar2.j(str7, -1);
                z5 = z4;
                return Boolean.valueOf(z5);
            }
        } else {
            throw new RuntimeException();
        }
        z4 = false;
        z5 = z4;
        return Boolean.valueOf(z5);
    }
}
