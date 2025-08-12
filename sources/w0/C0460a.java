package w0;

import C0.g;
import C0.i;
import C0.j;
import C0.l;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import t0.x;
import u0.w;

/* renamed from: w0.a  reason: case insensitive filesystem */
public abstract class C0460a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5858a = x.g("Alarms");

    public static void a(Context context, j jVar, int i2) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = C0461b.f5859j;
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C0461b.d(intent, jVar);
        PendingIntent service = PendingIntent.getService(context, i2, intent, 603979776);
        if (service != null && alarmManager != null) {
            x e2 = x.e();
            e2.a(f5858a, "Cancelling existing alarm with (workSpecId, systemId) (" + jVar + ", " + i2 + ")");
            alarmManager.cancel(service);
        }
    }

    public static void b(Context context, WorkDatabase workDatabase, j jVar, long j2) {
        i p2 = workDatabase.p();
        g l2 = p2.l(jVar);
        Class<SystemAlarmService> cls = SystemAlarmService.class;
        if (l2 != null) {
            int i2 = l2.f135c;
            a(context, jVar, i2);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = C0461b.f5859j;
            Intent intent = new Intent(context, cls);
            intent.setAction("ACTION_DELAY_MET");
            C0461b.d(intent, jVar);
            PendingIntent service = PendingIntent.getService(context, i2, intent, 201326592);
            if (alarmManager != null) {
                alarmManager.setExact(0, j2, service);
                return;
            }
            return;
        }
        Object n = workDatabase.n(new w(new l(workDatabase, 1), 2));
        f1.g.d(n, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        int intValue = ((Number) n).intValue();
        p2.m(new g(jVar.f140a, jVar.f141b, intValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = C0461b.f5859j;
        Intent intent2 = new Intent(context, cls);
        intent2.setAction("ACTION_DELAY_MET");
        C0461b.d(intent2, jVar);
        PendingIntent service2 = PendingIntent.getService(context, intValue, intent2, 201326592);
        if (alarmManager2 != null) {
            alarmManager2.setExact(0, j2, service2);
        }
    }
}
