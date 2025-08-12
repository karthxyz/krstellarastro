package D0;

import A.i;
import B0.d;
import C0.f;
import C0.j;
import C0.o;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.foreground.SystemForegroundService;
import e1.a;
import java.util.UUID;
import t0.m;
import t0.x;
import u0.C0425H;
import u0.C0432f;

public final /* synthetic */ class u implements a {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v f226c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ UUID f227d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ m f228f;
    public final /* synthetic */ Context g;

    public /* synthetic */ u(v vVar, UUID uuid, m mVar, Context context) {
        this.f226c = vVar;
        this.f227d = uuid;
        this.f228f = mVar;
        this.g = context;
    }

    public final Object a() {
        v vVar = this.f226c;
        UUID uuid = this.f227d;
        m mVar = this.f228f;
        Context context = this.g;
        vVar.getClass();
        String uuid2 = uuid.toString();
        o h2 = vVar.f231c.h(uuid2);
        if (h2 == null || com.google.common.math.a.a(h2.f152b)) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        C0432f fVar = (C0432f) vVar.f230b;
        synchronized (fVar.f5735k) {
            try {
                x e2 = x.e();
                String str = C0432f.f5725l;
                e2.f(str, "Moving WorkSpec (" + uuid2 + ") to the foreground");
                C0425H h3 = (C0425H) fVar.g.remove(uuid2);
                if (h3 != null) {
                    if (fVar.f5726a == null) {
                        PowerManager.WakeLock a3 = q.a(fVar.f5727b, "ProcessorForegroundLck");
                        fVar.f5726a = a3;
                        a3.acquire();
                    }
                    fVar.f5731f.put(uuid2, h3);
                    i.startForegroundService(fVar.f5727b, d.a(fVar.f5727b, f.p(h3.f5695a), mVar));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        j p2 = f.p(h2);
        String str2 = d.f80r;
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", mVar.f5484a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", mVar.f5485b);
        intent.putExtra("KEY_NOTIFICATION", mVar.f5486c);
        intent.putExtra("KEY_WORKSPEC_ID", p2.f140a);
        intent.putExtra("KEY_GENERATION", p2.f141b);
        context.startService(intent);
        return null;
    }
}
