package u0;

import android.content.Context;
import android.content.SharedPreferences;
import h0.C0339a;
import l0.c;

/* renamed from: u0.g  reason: case insensitive filesystem */
public final class C0433g extends C0339a {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5736c = 1;

    /* renamed from: d  reason: collision with root package name */
    public final Context f5737d;

    public C0433g(Context context) {
        super(9, 10);
        this.f5737d = context;
    }

    public final void a(c cVar) {
        Context context = this.f5737d;
        switch (this.f5736c) {
            case 0:
                if (this.f5075b >= 10) {
                    cVar.j("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
                    return;
                }
                context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                return;
            default:
                cVar.g("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j2 = 0;
                    long j3 = sharedPreferences.getLong("last_cancel_all_time_ms", 0);
                    if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                        j2 = 1;
                    }
                    cVar.a();
                    try {
                        cVar.j("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j3)});
                        cVar.j("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        cVar.s();
                    } finally {
                        cVar.f();
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i2 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i3 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    cVar.a();
                    try {
                        cVar.j("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i2)});
                        cVar.j("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i3)});
                        sharedPreferences2.edit().clear().apply();
                        cVar.s();
                        return;
                    } finally {
                        cVar.f();
                    }
                } else {
                    return;
                }
        }
    }

    public C0433g(Context context, int i2, int i3) {
        super(i2, i3);
        this.f5737d = context;
    }
}
