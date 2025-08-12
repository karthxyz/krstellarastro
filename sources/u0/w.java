package u0;

import C0.d;
import C0.h;
import C0.l;
import C0.o;
import C0.q;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;
import l0.j;
import t0.x;

public final /* synthetic */ class w implements Callable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5775c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f5776d;

    public /* synthetic */ w(Object obj, int i2) {
        this.f5775c = i2;
        this.f5776d = obj;
    }

    public final Object call() {
        int i2;
        switch (this.f5775c) {
            case 0:
                C0425H h2 = (C0425H) this.f5776d;
                o oVar = h2.f5695a;
                int i3 = oVar.f152b;
                String str = oVar.f153c;
                if (i3 != 1) {
                    String str2 = C0426I.f5707a;
                    x.e().a(str2, str + " is not in ENQUEUED state. Nothing more to do");
                } else {
                    if (oVar.f() || (oVar.f152b == 1 && oVar.f160k > 0)) {
                        h2.f5700f.getClass();
                        if (System.currentTimeMillis() < oVar.a()) {
                            x.e().a(C0426I.f5707a, "Delaying execution for " + str + " because it is being executed before schedule.");
                        }
                    }
                    return Boolean.FALSE;
                }
                return Boolean.TRUE;
            case 1:
                C0425H h3 = (C0425H) this.f5776d;
                q qVar = h3.f5702i;
                String str3 = h3.f5697c;
                boolean z2 = true;
                if (qVar.g(str3) == 1) {
                    q qVar2 = h3.f5702i;
                    qVar2.n(2, str3);
                    WorkDatabase workDatabase = qVar2.f175a;
                    workDatabase.b();
                    h hVar = qVar2.f182i;
                    j a3 = hVar.a();
                    a3.c(1, str3);
                    try {
                        workDatabase.c();
                        a3.b();
                        workDatabase.o();
                        workDatabase.k();
                        hVar.f(a3);
                        qVar2.o(-256, str3);
                    } catch (Throwable th) {
                        hVar.f(a3);
                        throw th;
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            default:
                WorkDatabase workDatabase2 = ((l) this.f5776d).f142a;
                Long g = workDatabase2.l().g("next_alarm_manager_id");
                int i4 = 0;
                if (g != null) {
                    i2 = (int) g.longValue();
                } else {
                    i2 = 0;
                }
                if (i2 != Integer.MAX_VALUE) {
                    i4 = i2 + 1;
                }
                workDatabase2.l().h(new d("next_alarm_manager_id", Long.valueOf((long) i4)));
                return Integer.valueOf(i2);
        }
    }
}
