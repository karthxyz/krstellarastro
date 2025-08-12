package f;

import A0.a;
import C0.o;
import G.g;
import I.j;
import U0.f;
import U0.h;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.b;
import android.util.Log;
import i0.C0342a;
import i0.C0343b;
import i0.C0345d;
import i0.C0346e;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import l0.c;
import t0.x;
import y0.C0480g;
import y0.k;
import y0.n;
import z0.d;
import z0.e;

public final class O {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4755a;

    public O() {
        Handler handler;
        Looper mainLooper = Looper.getMainLooper();
        if (Build.VERSION.SDK_INT >= 28) {
            handler = g.a(mainLooper);
        } else {
            Class<Handler> cls = Handler.class;
            try {
                handler = cls.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{mainLooper, null, Boolean.TRUE});
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException e2) {
                Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e2);
                handler = new Handler(mainLooper);
            } catch (InvocationTargetException e3) {
                Throwable cause = e3.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                } else if (cause instanceof Error) {
                    throw ((Error) cause);
                } else {
                    throw new RuntimeException(cause);
                }
            }
        }
        this.f4755a = handler;
    }

    public static void b(c cVar) {
        cVar.g("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.g("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        cVar.g("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        cVar.g("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        cVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        cVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        cVar.g("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.g("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        cVar.g("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.g("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.g("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        cVar.g("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.g("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        cVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cVar.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    public static j c(c cVar) {
        c cVar2 = cVar;
        HashMap hashMap = new HashMap(2);
        hashMap.put("work_spec_id", new C0342a("work_spec_id", 1, "TEXT", (String) null, 1, true));
        hashMap.put("prerequisite_id", new C0342a("prerequisite_id", 2, "TEXT", (String) null, 1, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new C0343b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        hashSet.add(new C0343b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{"id"})));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new C0345d("index_Dependency_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
        hashSet2.add(new C0345d("index_Dependency_prerequisite_id", false, Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{"ASC"})));
        C0346e eVar = new C0346e("Dependency", hashMap, hashSet, hashSet2);
        C0346e a3 = C0346e.a(cVar2, "Dependency");
        if (!eVar.equals(a3)) {
            return new j(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + eVar + "\n Found:\n" + a3);
        }
        HashMap hashMap2 = new HashMap(32);
        hashMap2.put("id", new C0342a("id", 1, "TEXT", (String) null, 1, true));
        hashMap2.put("state", new C0342a("state", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("worker_class_name", new C0342a("worker_class_name", 0, "TEXT", (String) null, 1, true));
        hashMap2.put("input_merger_class_name", new C0342a("input_merger_class_name", 0, "TEXT", (String) null, 1, true));
        hashMap2.put("input", new C0342a("input", 0, "BLOB", (String) null, 1, true));
        hashMap2.put("output", new C0342a("output", 0, "BLOB", (String) null, 1, true));
        hashMap2.put("initial_delay", new C0342a("initial_delay", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("interval_duration", new C0342a("interval_duration", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("flex_duration", new C0342a("flex_duration", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("run_attempt_count", new C0342a("run_attempt_count", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("backoff_policy", new C0342a("backoff_policy", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("backoff_delay_duration", new C0342a("backoff_delay_duration", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("last_enqueue_time", new C0342a("last_enqueue_time", 0, "INTEGER", "-1", 1, true));
        hashMap2.put("minimum_retention_duration", new C0342a("minimum_retention_duration", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("schedule_requested_at", new C0342a("schedule_requested_at", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("run_in_foreground", new C0342a("run_in_foreground", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("out_of_quota_policy", new C0342a("out_of_quota_policy", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("period_count", new C0342a("period_count", 0, "INTEGER", "0", 1, true));
        hashMap2.put("generation", new C0342a("generation", 0, "INTEGER", "0", 1, true));
        hashMap2.put("next_schedule_time_override", new C0342a("next_schedule_time_override", 0, "INTEGER", "9223372036854775807", 1, true));
        hashMap2.put("next_schedule_time_override_generation", new C0342a("next_schedule_time_override_generation", 0, "INTEGER", "0", 1, true));
        hashMap2.put("stop_reason", new C0342a("stop_reason", 0, "INTEGER", "-256", 1, true));
        hashMap2.put("trace_tag", new C0342a("trace_tag", 0, "TEXT", (String) null, 1, false));
        hashMap2.put("required_network_type", new C0342a("required_network_type", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("required_network_request", new C0342a("required_network_request", 0, "BLOB", "x''", 1, true));
        hashMap2.put("requires_charging", new C0342a("requires_charging", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("requires_device_idle", new C0342a("requires_device_idle", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("requires_battery_not_low", new C0342a("requires_battery_not_low", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("requires_storage_not_low", new C0342a("requires_storage_not_low", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("trigger_content_update_delay", new C0342a("trigger_content_update_delay", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("trigger_max_content_delay", new C0342a("trigger_max_content_delay", 0, "INTEGER", (String) null, 1, true));
        hashMap2.put("content_uri_triggers", new C0342a("content_uri_triggers", 0, "BLOB", (String) null, 1, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new C0345d("index_WorkSpec_schedule_requested_at", false, Arrays.asList(new String[]{"schedule_requested_at"}), Arrays.asList(new String[]{"ASC"})));
        hashSet4.add(new C0345d("index_WorkSpec_last_enqueue_time", false, Arrays.asList(new String[]{"last_enqueue_time"}), Arrays.asList(new String[]{"ASC"})));
        C0346e eVar2 = new C0346e("WorkSpec", hashMap2, hashSet3, hashSet4);
        C0346e a4 = C0346e.a(cVar2, "WorkSpec");
        if (!eVar2.equals(a4)) {
            return new j(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + eVar2 + "\n Found:\n" + a4);
        }
        HashMap hashMap3 = new HashMap(2);
        hashMap3.put("tag", new C0342a("tag", 1, "TEXT", (String) null, 1, true));
        hashMap3.put("work_spec_id", new C0342a("work_spec_id", 2, "TEXT", (String) null, 1, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new C0343b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new C0345d("index_WorkTag_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
        C0346e eVar3 = new C0346e("WorkTag", hashMap3, hashSet5, hashSet6);
        C0346e a5 = C0346e.a(cVar2, "WorkTag");
        if (!eVar3.equals(a5)) {
            return new j(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + eVar3 + "\n Found:\n" + a5);
        }
        HashMap hashMap4 = new HashMap(3);
        hashMap4.put("work_spec_id", new C0342a("work_spec_id", 1, "TEXT", (String) null, 1, true));
        hashMap4.put("generation", new C0342a("generation", 2, "INTEGER", "0", 1, true));
        hashMap4.put("system_id", new C0342a("system_id", 0, "INTEGER", (String) null, 1, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new C0343b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        C0346e eVar4 = new C0346e("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
        C0346e a6 = C0346e.a(cVar2, "SystemIdInfo");
        if (!eVar4.equals(a6)) {
            return new j(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + eVar4 + "\n Found:\n" + a6);
        }
        HashMap hashMap5 = new HashMap(2);
        hashMap5.put("name", new C0342a("name", 1, "TEXT", (String) null, 1, true));
        hashMap5.put("work_spec_id", new C0342a("work_spec_id", 2, "TEXT", (String) null, 1, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new C0343b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new C0345d("index_WorkName_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"})));
        C0346e eVar5 = new C0346e("WorkName", hashMap5, hashSet8, hashSet9);
        C0346e a7 = C0346e.a(cVar2, "WorkName");
        if (!eVar5.equals(a7)) {
            return new j(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + eVar5 + "\n Found:\n" + a7);
        }
        HashMap hashMap6 = new HashMap(2);
        hashMap6.put("work_spec_id", new C0342a("work_spec_id", 1, "TEXT", (String) null, 1, true));
        hashMap6.put("progress", new C0342a("progress", 0, "BLOB", (String) null, 1, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new C0343b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
        C0346e eVar6 = new C0346e("WorkProgress", hashMap6, hashSet10, new HashSet(0));
        C0346e a8 = C0346e.a(cVar2, "WorkProgress");
        if (!eVar6.equals(a8)) {
            return new j(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + eVar6 + "\n Found:\n" + a8);
        }
        HashMap hashMap7 = new HashMap(2);
        hashMap7.put("key", new C0342a("key", 1, "TEXT", (String) null, 1, true));
        hashMap7.put("long_value", new C0342a("long_value", 0, "INTEGER", (String) null, 1, false));
        C0346e eVar7 = new C0346e("Preference", hashMap7, new HashSet(0), new HashSet(0));
        C0346e a9 = C0346e.a(cVar2, "Preference");
        if (eVar7.equals(a9)) {
            return new j(true, (String) null);
        }
        return new j(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + eVar7 + "\n Found:\n" + a9);
    }

    public boolean a(o oVar) {
        ArrayList arrayList = new ArrayList();
        for (Object next : (List) this.f4755a) {
            if (((e) next).b(oVar)) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            x e2 = x.e();
            String str = n.f5944a;
            e2.a(str, "Work " + oVar.f151a + " constrained by " + f.O(arrayList, (String) null, k.f5936d, 31));
        }
        return arrayList.isEmpty();
    }

    public p1.f d(o oVar) {
        f1.g.e(oVar, "spec");
        ArrayList arrayList = new ArrayList();
        for (Object next : (List) this.f4755a) {
            if (((e) next).c(oVar)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(h.K(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((e) it.next()).a(oVar.f159j));
        }
        return b.k(new F0.j((p1.g[]) f.Q(arrayList2).toArray(new p1.g[0]), 2));
    }

    public O(A0.o oVar) {
        C0480g gVar;
        f1.g.e(oVar, "trackers");
        d dVar = new d((A0.h) oVar.f25c, 0);
        d dVar2 = new d((a) oVar.f28f);
        d dVar3 = new d((A0.h) oVar.f27e, 4);
        A0.h hVar = (A0.h) oVar.f26d;
        d dVar4 = new d(hVar, 2);
        d dVar5 = new d(hVar, 3);
        z0.g gVar2 = new z0.g(hVar);
        z0.f fVar = new z0.f(hVar);
        if (Build.VERSION.SDK_INT >= 28) {
            String str = n.f5944a;
            Context context = (Context) oVar.f24b;
            f1.g.e(context, "context");
            Object systemService = context.getSystemService("connectivity");
            f1.g.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            gVar = new C0480g((ConnectivityManager) systemService);
        } else {
            gVar = null;
        }
        this.f4755a = U0.e.L(new e[]{dVar, dVar2, dVar3, dVar4, dVar5, gVar2, fVar, gVar});
    }

    public /* synthetic */ O(Object obj) {
        this.f4755a = obj;
    }
}
