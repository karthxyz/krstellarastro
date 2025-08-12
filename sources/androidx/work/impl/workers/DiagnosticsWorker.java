package androidx.work.impl.workers;

import C0.i;
import C0.l;
import C0.o;
import C0.q;
import C0.s;
import D0.k;
import F0.n;
import K1.C0512d;
import a.C0073a;
import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import f1.g;
import g0.r;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import t0.C0408d;
import t0.C0413i;
import t0.u;
import t0.x;

public final class DiagnosticsWorker extends Worker {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        g.e(context, "context");
        g.e(workerParameters, "parameters");
    }

    public final u c() {
        r rVar;
        i iVar;
        s sVar;
        l lVar;
        boolean z2;
        int i2;
        String string;
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        int i6;
        u0.u G2 = u0.u.G(this.f5499a);
        WorkDatabase workDatabase = G2.f5766r;
        g.d(workDatabase, "workManager.workDatabase");
        q t2 = workDatabase.t();
        l r2 = workDatabase.r();
        s u2 = workDatabase.u();
        i p2 = workDatabase.p();
        G2.f5765q.f5449d.getClass();
        t2.getClass();
        r b3 = r.b(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        b3.i(1, System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1));
        WorkDatabase workDatabase2 = t2.f175a;
        workDatabase2.b();
        Cursor v2 = C0073a.v(workDatabase2, b3);
        try {
            int m2 = C0512d.m(v2, "id");
            int m3 = C0512d.m(v2, "state");
            int m4 = C0512d.m(v2, "worker_class_name");
            int m5 = C0512d.m(v2, "input_merger_class_name");
            int m6 = C0512d.m(v2, "input");
            int m7 = C0512d.m(v2, "output");
            int m8 = C0512d.m(v2, "initial_delay");
            int m9 = C0512d.m(v2, "interval_duration");
            int m10 = C0512d.m(v2, "flex_duration");
            int m11 = C0512d.m(v2, "run_attempt_count");
            i iVar2 = p2;
            int m12 = C0512d.m(v2, "backoff_policy");
            l lVar2 = r2;
            int m13 = C0512d.m(v2, "backoff_delay_duration");
            s sVar2 = u2;
            int m14 = C0512d.m(v2, "last_enqueue_time");
            q qVar = t2;
            int m15 = C0512d.m(v2, "minimum_retention_duration");
            rVar = b3;
            try {
                int m16 = C0512d.m(v2, "schedule_requested_at");
                int m17 = C0512d.m(v2, "run_in_foreground");
                int m18 = C0512d.m(v2, "out_of_quota_policy");
                int m19 = C0512d.m(v2, "period_count");
                int m20 = C0512d.m(v2, "generation");
                int m21 = C0512d.m(v2, "next_schedule_time_override");
                int m22 = C0512d.m(v2, "next_schedule_time_override_generation");
                int m23 = C0512d.m(v2, "stop_reason");
                int m24 = C0512d.m(v2, "trace_tag");
                int m25 = C0512d.m(v2, "required_network_type");
                int m26 = C0512d.m(v2, "required_network_request");
                int m27 = C0512d.m(v2, "requires_charging");
                int m28 = C0512d.m(v2, "requires_device_idle");
                int m29 = C0512d.m(v2, "requires_battery_not_low");
                int m30 = C0512d.m(v2, "requires_storage_not_low");
                int m31 = C0512d.m(v2, "trigger_content_update_delay");
                int m32 = C0512d.m(v2, "trigger_max_content_delay");
                int m33 = C0512d.m(v2, "content_uri_triggers");
                int i7 = m15;
                ArrayList arrayList = new ArrayList(v2.getCount());
                while (v2.moveToNext()) {
                    String string2 = v2.getString(m2);
                    int x2 = C0512d.x(v2.getInt(m3));
                    String string3 = v2.getString(m4);
                    String string4 = v2.getString(m5);
                    C0413i a3 = C0413i.a(v2.getBlob(m6));
                    C0413i a4 = C0413i.a(v2.getBlob(m7));
                    long j2 = v2.getLong(m8);
                    long j3 = v2.getLong(m9);
                    long j4 = v2.getLong(m10);
                    int i8 = v2.getInt(m11);
                    int u3 = C0512d.u(v2.getInt(m12));
                    long j5 = v2.getLong(m13);
                    long j6 = v2.getLong(m14);
                    int i9 = i7;
                    long j7 = v2.getLong(i9);
                    int i10 = m2;
                    int i11 = m16;
                    long j8 = v2.getLong(i11);
                    m16 = i11;
                    int i12 = m17;
                    if (v2.getInt(i12) != 0) {
                        m17 = i12;
                        i2 = m18;
                        z2 = true;
                    } else {
                        m17 = i12;
                        i2 = m18;
                        z2 = false;
                    }
                    int w2 = C0512d.w(v2.getInt(i2));
                    m18 = i2;
                    int i13 = m19;
                    int i14 = v2.getInt(i13);
                    m19 = i13;
                    int i15 = m20;
                    int i16 = v2.getInt(i15);
                    m20 = i15;
                    int i17 = m21;
                    long j9 = v2.getLong(i17);
                    m21 = i17;
                    int i18 = m22;
                    int i19 = v2.getInt(i18);
                    m22 = i18;
                    int i20 = m23;
                    int i21 = v2.getInt(i20);
                    m23 = i20;
                    int i22 = m24;
                    if (v2.isNull(i22)) {
                        string = null;
                    } else {
                        string = v2.getString(i22);
                    }
                    String str = string;
                    m24 = i22;
                    int i23 = m25;
                    int v3 = C0512d.v(v2.getInt(i23));
                    m25 = i23;
                    int i24 = m26;
                    k J2 = C0512d.J(v2.getBlob(i24));
                    m26 = i24;
                    int i25 = m27;
                    if (v2.getInt(i25) != 0) {
                        m27 = i25;
                        i3 = m28;
                        z3 = true;
                    } else {
                        m27 = i25;
                        i3 = m28;
                        z3 = false;
                    }
                    if (v2.getInt(i3) != 0) {
                        m28 = i3;
                        i4 = m29;
                        z4 = true;
                    } else {
                        m28 = i3;
                        i4 = m29;
                        z4 = false;
                    }
                    if (v2.getInt(i4) != 0) {
                        m29 = i4;
                        i5 = m30;
                        z5 = true;
                    } else {
                        m29 = i4;
                        i5 = m30;
                        z5 = false;
                    }
                    if (v2.getInt(i5) != 0) {
                        m30 = i5;
                        i6 = m31;
                        z6 = true;
                    } else {
                        m30 = i5;
                        i6 = m31;
                        z6 = false;
                    }
                    long j10 = v2.getLong(i6);
                    m31 = i6;
                    int i26 = m32;
                    long j11 = v2.getLong(i26);
                    m32 = i26;
                    int i27 = m33;
                    m33 = i27;
                    arrayList.add(new o(string2, x2, string3, string4, a3, a4, j2, j3, j4, new C0408d(J2, v3, z3, z4, z5, z6, j10, j11, C0512d.c(v2.getBlob(i27))), i8, u3, j5, j6, j7, j8, z2, w2, i14, i16, j9, i19, i21, str));
                    m2 = i10;
                    i7 = i9;
                }
                v2.close();
                rVar.release();
                ArrayList e2 = qVar.e();
                ArrayList b4 = qVar.b();
                if (!arrayList.isEmpty()) {
                    x e3 = x.e();
                    String str2 = n.f276a;
                    e3.f(str2, "Recently completed work:\n\n");
                    iVar = iVar2;
                    lVar = lVar2;
                    sVar = sVar2;
                    x.e().f(str2, n.a(lVar, sVar, iVar, arrayList));
                } else {
                    iVar = iVar2;
                    lVar = lVar2;
                    sVar = sVar2;
                }
                if (!e2.isEmpty()) {
                    x e4 = x.e();
                    String str3 = n.f276a;
                    e4.f(str3, "Running work:\n\n");
                    x.e().f(str3, n.a(lVar, sVar, iVar, e2));
                }
                if (!b4.isEmpty()) {
                    x e5 = x.e();
                    String str4 = n.f276a;
                    e5.f(str4, "Enqueued work:\n\n");
                    x.e().f(str4, n.a(lVar, sVar, iVar, b4));
                }
                return new u();
            } catch (Throwable th) {
                th = th;
                v2.close();
                rVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = b3;
            v2.close();
            rVar.release();
            throw th;
        }
    }
}
