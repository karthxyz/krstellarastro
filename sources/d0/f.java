package D0;

import C0.l;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.concurrent.TimeUnit;
import t0.C0405a;
import t0.x;
import u0.u;

public final class f implements Runnable {

    /* renamed from: i  reason: collision with root package name */
    public static final String f197i = x.g("ForceStopRunnable");

    /* renamed from: j  reason: collision with root package name */
    public static final long f198j = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: c  reason: collision with root package name */
    public final Context f199c;

    /* renamed from: d  reason: collision with root package name */
    public final u f200d;

    /* renamed from: f  reason: collision with root package name */
    public final l f201f;
    public int g = 0;

    public f(Context context, u uVar) {
        this.f199c = context.getApplicationContext();
        this.f200d = uVar;
        this.f201f = uVar.f5770v;
    }

    public static void c(Context context) {
        int i2;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 31) {
            i2 = 167772160;
        } else {
            i2 = 134217728;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i2);
        long currentTimeMillis = System.currentTimeMillis() + f198j;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x021e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r16 = this;
            r1 = r16
            r0 = 1
            java.lang.String r2 = "last_force_stop_ms"
            C0.l r3 = r1.f201f
            u0.u r4 = r1.f200d
            androidx.work.impl.WorkDatabase r5 = r4.f5766r
            java.lang.String r6 = x0.d.f5905j
            android.content.Context r6 = r1.f199c
            android.app.job.JobScheduler r7 = x0.C0470a.b(r6)
            java.util.ArrayList r8 = x0.d.f(r6, r7)
            C0.i r9 = r5.p()
            r9.getClass()
            java.lang.String r10 = "SELECT DISTINCT work_spec_id FROM SystemIdInfo"
            r11 = 0
            g0.r r10 = g0.r.b(r11, r10)
            java.lang.Object r9 = r9.f137c
            androidx.work.impl.WorkDatabase r9 = (androidx.work.impl.WorkDatabase) r9
            r9.b()
            android.database.Cursor r9 = a.C0073a.v(r9, r10)
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ all -> 0x0047 }
            int r13 = r9.getCount()     // Catch:{ all -> 0x0047 }
            r12.<init>(r13)     // Catch:{ all -> 0x0047 }
        L_0x0039:
            boolean r13 = r9.moveToNext()     // Catch:{ all -> 0x0047 }
            if (r13 == 0) goto L_0x004a
            java.lang.String r13 = r9.getString(r11)     // Catch:{ all -> 0x0047 }
            r12.add(r13)     // Catch:{ all -> 0x0047 }
            goto L_0x0039
        L_0x0047:
            r0 = move-exception
            goto L_0x025e
        L_0x004a:
            r9.close()
            r10.release()
            if (r8 == 0) goto L_0x0057
            int r9 = r8.size()
            goto L_0x0058
        L_0x0057:
            r9 = r11
        L_0x0058:
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>(r9)
            if (r8 == 0) goto L_0x0089
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto L_0x0089
            java.util.Iterator r8 = r8.iterator()
        L_0x0069:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0089
            java.lang.Object r9 = r8.next()
            android.app.job.JobInfo r9 = (android.app.job.JobInfo) r9
            C0.j r13 = x0.d.g(r9)
            if (r13 == 0) goto L_0x0081
            java.lang.String r9 = r13.f140a
            r10.add(r9)
            goto L_0x0069
        L_0x0081:
            int r9 = r9.getId()
            x0.d.c(r7, r9)
            goto L_0x0069
        L_0x0089:
            java.util.Iterator r7 = r12.iterator()
        L_0x008d:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00ac
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r10.contains(r8)
            if (r8 != 0) goto L_0x008d
            t0.x r7 = t0.x.e()
            java.lang.String r8 = x0.d.f5905j
            java.lang.String r9 = "Reconciling jobs"
            r7.a(r8, r9)
            r7 = r0
            goto L_0x00ad
        L_0x00ac:
            r7 = r11
        L_0x00ad:
            r8 = -1
            if (r7 == 0) goto L_0x00d9
            r5.c()
            C0.q r10 = r5.t()     // Catch:{ all -> 0x00cc }
            java.util.Iterator r12 = r12.iterator()     // Catch:{ all -> 0x00cc }
        L_0x00bc:
            boolean r13 = r12.hasNext()     // Catch:{ all -> 0x00cc }
            if (r13 == 0) goto L_0x00ce
            java.lang.Object r13 = r12.next()     // Catch:{ all -> 0x00cc }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x00cc }
            r10.j(r13, r8)     // Catch:{ all -> 0x00cc }
            goto L_0x00bc
        L_0x00cc:
            r0 = move-exception
            goto L_0x00d5
        L_0x00ce:
            r5.o()     // Catch:{ all -> 0x00cc }
            r5.k()
            goto L_0x00d9
        L_0x00d5:
            r5.k()
            throw r0
        L_0x00d9:
            androidx.work.impl.WorkDatabase r5 = r4.f5766r
            C0.q r10 = r5.t()
            C0.m r12 = r5.s()
            r5.c()
            java.util.ArrayList r13 = r10.e()     // Catch:{ all -> 0x0110 }
            boolean r14 = r13.isEmpty()     // Catch:{ all -> 0x0110 }
            r14 = r14 ^ r0
            if (r14 == 0) goto L_0x0113
            java.util.Iterator r13 = r13.iterator()     // Catch:{ all -> 0x0110 }
        L_0x00f5:
            boolean r15 = r13.hasNext()     // Catch:{ all -> 0x0110 }
            if (r15 == 0) goto L_0x0113
            java.lang.Object r15 = r13.next()     // Catch:{ all -> 0x0110 }
            C0.o r15 = (C0.o) r15     // Catch:{ all -> 0x0110 }
            java.lang.String r15 = r15.f151a     // Catch:{ all -> 0x0110 }
            r10.n(r0, r15)     // Catch:{ all -> 0x0110 }
            r11 = -512(0xfffffffffffffe00, float:NaN)
            r10.o(r11, r15)     // Catch:{ all -> 0x0110 }
            r10.j(r15, r8)     // Catch:{ all -> 0x0110 }
            r11 = 0
            goto L_0x00f5
        L_0x0110:
            r0 = move-exception
            goto L_0x025a
        L_0x0113:
            java.lang.Object r8 = r12.f145b     // Catch:{ all -> 0x0110 }
            androidx.work.impl.WorkDatabase r8 = (androidx.work.impl.WorkDatabase) r8     // Catch:{ all -> 0x0110 }
            r8.b()     // Catch:{ all -> 0x0110 }
            java.lang.Object r9 = r12.f147d     // Catch:{ all -> 0x0110 }
            C0.h r9 = (C0.h) r9     // Catch:{ all -> 0x0110 }
            l0.j r10 = r9.a()     // Catch:{ all -> 0x0110 }
            r8.c()     // Catch:{ all -> 0x0255 }
            r10.b()     // Catch:{ all -> 0x0250 }
            r8.o()     // Catch:{ all -> 0x0250 }
            r8.k()     // Catch:{ all -> 0x0255 }
            r9.f(r10)     // Catch:{ all -> 0x0110 }
            r5.o()     // Catch:{ all -> 0x0110 }
            r5.k()
            if (r14 != 0) goto L_0x013e
            if (r7 == 0) goto L_0x013c
            goto L_0x013e
        L_0x013c:
            r5 = 0
            goto L_0x013f
        L_0x013e:
            r5 = r0
        L_0x013f:
            C0.l r7 = r4.f5770v
            androidx.work.impl.WorkDatabase r7 = r7.f142a
            C0.e r7 = r7.l()
            java.lang.String r8 = "reschedule_needed"
            java.lang.Long r7 = r7.g(r8)
            r9 = 0
            java.lang.String r11 = f197i
            if (r7 == 0) goto L_0x0182
            long r12 = r7.longValue()
            r14 = 1
            int r7 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r7 != 0) goto L_0x0182
            t0.x r0 = t0.x.e()
            java.lang.String r2 = "Rescheduling Workers."
            r0.a(r11, r2)
            r4.I()
            C0.l r0 = r4.f5770v
            r0.getClass()
            C0.d r2 = new C0.d
            java.lang.Long r3 = java.lang.Long.valueOf(r9)
            r2.<init>(r8, r3)
            androidx.work.impl.WorkDatabase r0 = r0.f142a
            C0.e r0 = r0.l()
            r0.h(r2)
            goto L_0x024f
        L_0x0182:
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            r8 = 31
            if (r7 < r8) goto L_0x018b
            r8 = 570425344(0x22000000, float:1.7347235E-18)
            goto L_0x018d
        L_0x018b:
            r8 = 536870912(0x20000000, float:1.0842022E-19)
        L_0x018d:
            android.content.Intent r12 = new android.content.Intent     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            r12.<init>()     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            android.content.ComponentName r13 = new android.content.ComponentName     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            java.lang.Class<androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver> r14 = androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver.class
            r13.<init>(r6, r14)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            r12.setComponent(r13)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            java.lang.String r13 = "ACTION_FORCE_STOP_RESCHEDULE"
            r12.setAction(r13)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            r13 = -1
            android.app.PendingIntent r8 = android.app.PendingIntent.getBroadcast(r6, r13, r12, r8)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            r12 = 30
            if (r7 < r12) goto L_0x01fa
            if (r8 == 0) goto L_0x01b4
            r8.cancel()     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            goto L_0x01b4
        L_0x01b0:
            r0 = move-exception
            goto L_0x0215
        L_0x01b2:
            r0 = move-exception
            goto L_0x0215
        L_0x01b4:
            java.lang.String r7 = "activity"
            java.lang.Object r6 = r6.getSystemService(r7)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            android.app.ActivityManager r6 = (android.app.ActivityManager) r6     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            java.util.List r6 = r6.getHistoricalProcessExitReasons((java.lang.String) null, 0, 0)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            if (r6 == 0) goto L_0x0200
            boolean r7 = r6.isEmpty()     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            if (r7 != 0) goto L_0x0200
            androidx.work.impl.WorkDatabase r7 = r3.f142a     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            C0.e r7 = r7.l()     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            java.lang.Long r7 = r7.g(r2)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            if (r7 == 0) goto L_0x01d8
            long r9 = r7.longValue()     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
        L_0x01d8:
            r7 = 0
        L_0x01d9:
            int r8 = r6.size()     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            if (r7 >= r8) goto L_0x0200
            java.lang.Object r8 = r6.get(r7)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            android.app.ApplicationExitInfo r8 = D0.e.g(r8)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            int r12 = r8.getReason()     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            r13 = 10
            if (r12 != r13) goto L_0x01f8
            long r12 = r8.getTimestamp()     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            int r8 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r8 < 0) goto L_0x01f8
            goto L_0x0223
        L_0x01f8:
            int r7 = r7 + r0
            goto L_0x01d9
        L_0x01fa:
            if (r8 != 0) goto L_0x0200
            c(r6)     // Catch:{ SecurityException -> 0x01b2, IllegalArgumentException -> 0x01b0 }
            goto L_0x0223
        L_0x0200:
            if (r5 == 0) goto L_0x024f
            t0.x r0 = t0.x.e()
            java.lang.String r2 = "Found unfinished work, scheduling it."
            r0.a(r11, r2)
            t0.a r0 = r4.f5765q
            androidx.work.impl.WorkDatabase r2 = r4.f5766r
            java.util.List r3 = r4.f5768t
            u0.C0436j.b(r0, r2, r3)
            goto L_0x024f
        L_0x0215:
            t0.x r5 = t0.x.e()
            int r5 = r5.f5505a
            r6 = 5
            if (r5 > r6) goto L_0x0223
            java.lang.String r5 = "Ignoring exception"
            android.util.Log.w(r11, r5, r0)
        L_0x0223:
            t0.x r0 = t0.x.e()
            java.lang.String r5 = "Application was force-stopped, rescheduling."
            r0.a(r11, r5)
            r4.I()
            t0.a r0 = r4.f5765q
            t0.k r0 = r0.f5449d
            r0.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            r3.getClass()
            C0.d r0 = new C0.d
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r0.<init>(r2, r4)
            androidx.work.impl.WorkDatabase r2 = r3.f142a
            C0.e r2 = r2.l()
            r2.h(r0)
        L_0x024f:
            return
        L_0x0250:
            r0 = move-exception
            r8.k()     // Catch:{ all -> 0x0255 }
            throw r0     // Catch:{ all -> 0x0255 }
        L_0x0255:
            r0 = move-exception
            r9.f(r10)     // Catch:{ all -> 0x0110 }
            throw r0     // Catch:{ all -> 0x0110 }
        L_0x025a:
            r5.k()
            throw r0
        L_0x025e:
            r9.close()
            r10.release()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.f.a():void");
    }

    public final boolean b() {
        C0405a aVar = this.f200d.f5765q;
        aVar.getClass();
        boolean isEmpty = TextUtils.isEmpty((CharSequence) null);
        String str = f197i;
        if (isEmpty) {
            x.e().a(str, "The default process name was not specified.");
            return true;
        }
        boolean a3 = n.a(this.f199c, aVar);
        x e2 = x.e();
        e2.a(str, "Is default app process = " + a3);
        return a3;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:6|7|8|9|10|11|40|12|13) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0010 */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x0010 A[LOOP:0: B:6:0x0010->B:39:0x0010, LOOP_START, SYNTHETIC, Splitter:B:6:0x0010] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            android.content.Context r0 = r11.f199c
            java.lang.String r1 = f197i
            u0.u r2 = r11.f200d
            boolean r3 = r11.b()     // Catch:{ all -> 0x0023 }
            if (r3 != 0) goto L_0x0010
            r2.H()
            return
        L_0x0010:
            K1.C0512d.A(r0)     // Catch:{ SQLiteException -> 0x0086 }
            t0.x r3 = t0.x.e()     // Catch:{ all -> 0x0023 }
            java.lang.String r4 = "Performing cleanup operations."
            r3.a(r1, r4)     // Catch:{ all -> 0x0023 }
            r11.a()     // Catch:{ SQLiteAccessPermException -> 0x0034, SQLiteCantOpenDatabaseException -> 0x0032, SQLiteConstraintException -> 0x0030, SQLiteDatabaseCorruptException -> 0x002e, SQLiteDatabaseLockedException -> 0x002c, SQLiteDiskIOException -> 0x002a, SQLiteFullException -> 0x0028, SQLiteTableLockedException -> 0x0026 }
            r2.H()
            return
        L_0x0023:
            r0 = move-exception
            goto L_0x009b
        L_0x0026:
            r3 = move-exception
            goto L_0x0035
        L_0x0028:
            r3 = move-exception
            goto L_0x0035
        L_0x002a:
            r3 = move-exception
            goto L_0x0035
        L_0x002c:
            r3 = move-exception
            goto L_0x0035
        L_0x002e:
            r3 = move-exception
            goto L_0x0035
        L_0x0030:
            r3 = move-exception
            goto L_0x0035
        L_0x0032:
            r3 = move-exception
            goto L_0x0035
        L_0x0034:
            r3 = move-exception
        L_0x0035:
            int r4 = r11.g     // Catch:{ all -> 0x0023 }
            int r4 = r4 + 1
            r11.g = r4     // Catch:{ all -> 0x0023 }
            r5 = 3
            if (r4 < r5) goto L_0x0062
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0023 }
            r5 = 24
            if (r4 < r5) goto L_0x004e
            boolean r0 = G.p.a(r0)     // Catch:{ all -> 0x0023 }
            if (r0 == 0) goto L_0x004b
            goto L_0x004e
        L_0x004b:
            java.lang.String r0 = "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot"
            goto L_0x0050
        L_0x004e:
            java.lang.String r0 = "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store."
        L_0x0050:
            t0.x r4 = t0.x.e()     // Catch:{ all -> 0x0023 }
            r4.d(r1, r0, r3)     // Catch:{ all -> 0x0023 }
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0023 }
            r1.<init>(r0, r3)     // Catch:{ all -> 0x0023 }
            t0.a r0 = r2.f5765q     // Catch:{ all -> 0x0023 }
            r0.getClass()     // Catch:{ all -> 0x0023 }
            throw r1     // Catch:{ all -> 0x0023 }
        L_0x0062:
            long r4 = (long) r4     // Catch:{ all -> 0x0023 }
            r6 = 300(0x12c, double:1.48E-321)
            long r4 = r4 * r6
            t0.x r8 = t0.x.e()     // Catch:{ all -> 0x0023 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0023 }
            r9.<init>()     // Catch:{ all -> 0x0023 }
            java.lang.String r10 = "Retrying after "
            r9.append(r10)     // Catch:{ all -> 0x0023 }
            r9.append(r4)     // Catch:{ all -> 0x0023 }
            java.lang.String r4 = r9.toString()     // Catch:{ all -> 0x0023 }
            r8.b(r1, r4, r3)     // Catch:{ all -> 0x0023 }
            int r3 = r11.g     // Catch:{ all -> 0x0023 }
            long r3 = (long) r3
            long r3 = r3 * r6
            java.lang.Thread.sleep(r3)     // Catch:{ InterruptedException -> 0x0010 }
            goto L_0x0010
        L_0x0086:
            r0 = move-exception
            java.lang.String r3 = "Unexpected SQLite exception during migrations"
            t0.x r4 = t0.x.e()     // Catch:{ all -> 0x0023 }
            r4.c(r1, r3)     // Catch:{ all -> 0x0023 }
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0023 }
            r1.<init>(r3, r0)     // Catch:{ all -> 0x0023 }
            t0.a r0 = r2.f5765q     // Catch:{ all -> 0x0023 }
            r0.getClass()     // Catch:{ all -> 0x0023 }
            throw r1     // Catch:{ all -> 0x0023 }
        L_0x009b:
            r2.H()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.f.run():void");
    }
}
