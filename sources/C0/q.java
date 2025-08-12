package C0;

import D0.k;
import K1.C0512d;
import a.C0073a;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import com.google.api.client.http.HttpStatusCodes;
import f1.g;
import g0.r;
import java.util.ArrayList;
import l0.j;
import t0.C0408d;
import t0.C0413i;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final WorkDatabase f175a;

    /* renamed from: b  reason: collision with root package name */
    public final b f176b;

    /* renamed from: c  reason: collision with root package name */
    public final h f177c;

    /* renamed from: d  reason: collision with root package name */
    public final h f178d;

    /* renamed from: e  reason: collision with root package name */
    public final h f179e;

    /* renamed from: f  reason: collision with root package name */
    public final h f180f;
    public final h g;

    /* renamed from: h  reason: collision with root package name */
    public final h f181h;

    /* renamed from: i  reason: collision with root package name */
    public final h f182i;

    /* renamed from: j  reason: collision with root package name */
    public final h f183j;

    /* renamed from: k  reason: collision with root package name */
    public final h f184k;

    /* renamed from: l  reason: collision with root package name */
    public final h f185l;

    /* renamed from: m  reason: collision with root package name */
    public final h f186m;
    public final h n;

    public q(WorkDatabase workDatabase) {
        this.f175a = workDatabase;
        this.f176b = new b(workDatabase, 5);
        new h(workDatabase, 12);
        this.f177c = new h(workDatabase, 13);
        this.f178d = new h(workDatabase, 14);
        this.f179e = new h(workDatabase, 15);
        this.f180f = new h(workDatabase, 16);
        this.g = new h(workDatabase, 17);
        this.f181h = new h(workDatabase, 18);
        this.f182i = new h(workDatabase, 19);
        this.f183j = new h(workDatabase, 4);
        new h(workDatabase, 5);
        this.f184k = new h(workDatabase, 6);
        this.f185l = new h(workDatabase, 7);
        this.f186m = new h(workDatabase, 8);
        new h(workDatabase, 9);
        new h(workDatabase, 10);
        this.n = new h(workDatabase, 11);
    }

    public final void a(String str) {
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        h hVar = this.f177c;
        j a3 = hVar.a();
        a3.c(1, str);
        try {
            workDatabase.c();
            a3.b();
            workDatabase.o();
            workDatabase.k();
            hVar.f(a3);
        } catch (Throwable th) {
            hVar.f(a3);
            throw th;
        }
    }

    public final ArrayList b() {
        r rVar;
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
        r b3 = r.b(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        b3.i(1, (long) HttpStatusCodes.STATUS_CODE_OK);
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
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
            int m12 = C0512d.m(v2, "backoff_policy");
            int m13 = C0512d.m(v2, "backoff_delay_duration");
            int m14 = C0512d.m(v2, "last_enqueue_time");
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
                    int u2 = C0512d.u(v2.getInt(m12));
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
                    arrayList.add(new o(string2, x2, string3, string4, a3, a4, j2, j3, j4, new C0408d(J2, v3, z3, z4, z5, z6, j10, j11, C0512d.c(v2.getBlob(i27))), i8, u2, j5, j6, j7, j8, z2, w2, i14, i16, j9, i19, i21, str));
                    m2 = i10;
                    i7 = i9;
                }
                v2.close();
                rVar.release();
                return arrayList;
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

    public final ArrayList c(int i2) {
        r rVar;
        boolean z2;
        int i3;
        String string;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        int i6;
        boolean z6;
        int i7;
        r b3 = r.b(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        b3.i(1, (long) i2);
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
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
            int m12 = C0512d.m(v2, "backoff_policy");
            int m13 = C0512d.m(v2, "backoff_delay_duration");
            int m14 = C0512d.m(v2, "last_enqueue_time");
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
                int i8 = m15;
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
                    int i9 = v2.getInt(m11);
                    int u2 = C0512d.u(v2.getInt(m12));
                    long j5 = v2.getLong(m13);
                    long j6 = v2.getLong(m14);
                    int i10 = i8;
                    long j7 = v2.getLong(i10);
                    int i11 = m2;
                    int i12 = m16;
                    long j8 = v2.getLong(i12);
                    m16 = i12;
                    int i13 = m17;
                    if (v2.getInt(i13) != 0) {
                        m17 = i13;
                        i3 = m18;
                        z2 = true;
                    } else {
                        m17 = i13;
                        i3 = m18;
                        z2 = false;
                    }
                    int w2 = C0512d.w(v2.getInt(i3));
                    m18 = i3;
                    int i14 = m19;
                    int i15 = v2.getInt(i14);
                    m19 = i14;
                    int i16 = m20;
                    int i17 = v2.getInt(i16);
                    m20 = i16;
                    int i18 = m21;
                    long j9 = v2.getLong(i18);
                    m21 = i18;
                    int i19 = m22;
                    int i20 = v2.getInt(i19);
                    m22 = i19;
                    int i21 = m23;
                    int i22 = v2.getInt(i21);
                    m23 = i21;
                    int i23 = m24;
                    if (v2.isNull(i23)) {
                        string = null;
                    } else {
                        string = v2.getString(i23);
                    }
                    String str = string;
                    m24 = i23;
                    int i24 = m25;
                    int v3 = C0512d.v(v2.getInt(i24));
                    m25 = i24;
                    int i25 = m26;
                    k J2 = C0512d.J(v2.getBlob(i25));
                    m26 = i25;
                    int i26 = m27;
                    if (v2.getInt(i26) != 0) {
                        m27 = i26;
                        i4 = m28;
                        z3 = true;
                    } else {
                        m27 = i26;
                        i4 = m28;
                        z3 = false;
                    }
                    if (v2.getInt(i4) != 0) {
                        m28 = i4;
                        i5 = m29;
                        z4 = true;
                    } else {
                        m28 = i4;
                        i5 = m29;
                        z4 = false;
                    }
                    if (v2.getInt(i5) != 0) {
                        m29 = i5;
                        i6 = m30;
                        z5 = true;
                    } else {
                        m29 = i5;
                        i6 = m30;
                        z5 = false;
                    }
                    if (v2.getInt(i6) != 0) {
                        m30 = i6;
                        i7 = m31;
                        z6 = true;
                    } else {
                        m30 = i6;
                        i7 = m31;
                        z6 = false;
                    }
                    long j10 = v2.getLong(i7);
                    m31 = i7;
                    int i27 = m32;
                    long j11 = v2.getLong(i27);
                    m32 = i27;
                    int i28 = m33;
                    m33 = i28;
                    arrayList.add(new o(string2, x2, string3, string4, a3, a4, j2, j3, j4, new C0408d(J2, v3, z3, z4, z5, z6, j10, j11, C0512d.c(v2.getBlob(i28))), i9, u2, j5, j6, j7, j8, z2, w2, i15, i17, j9, i20, i22, str));
                    m2 = i11;
                    i8 = i10;
                }
                v2.close();
                rVar.release();
                return arrayList;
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

    public final ArrayList d() {
        r rVar;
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
        r b3 = r.b(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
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
            int m12 = C0512d.m(v2, "backoff_policy");
            int m13 = C0512d.m(v2, "backoff_delay_duration");
            int m14 = C0512d.m(v2, "last_enqueue_time");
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
                    int u2 = C0512d.u(v2.getInt(m12));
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
                    arrayList.add(new o(string2, x2, string3, string4, a3, a4, j2, j3, j4, new C0408d(J2, v3, z3, z4, z5, z6, j10, j11, C0512d.c(v2.getBlob(i27))), i8, u2, j5, j6, j7, j8, z2, w2, i14, i16, j9, i19, i21, str));
                    m2 = i10;
                    i7 = i9;
                }
                v2.close();
                rVar.release();
                return arrayList;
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

    public final ArrayList e() {
        r rVar;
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
        r b3 = r.b(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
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
            int m12 = C0512d.m(v2, "backoff_policy");
            int m13 = C0512d.m(v2, "backoff_delay_duration");
            int m14 = C0512d.m(v2, "last_enqueue_time");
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
                    int u2 = C0512d.u(v2.getInt(m12));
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
                    arrayList.add(new o(string2, x2, string3, string4, a3, a4, j2, j3, j4, new C0408d(J2, v3, z3, z4, z5, z6, j10, j11, C0512d.c(v2.getBlob(i27))), i8, u2, j5, j6, j7, j8, z2, w2, i14, i16, j9, i19, i21, str));
                    m2 = i10;
                    i7 = i9;
                }
                v2.close();
                rVar.release();
                return arrayList;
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

    public final ArrayList f() {
        r rVar;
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
        r b3 = r.b(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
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
            int m12 = C0512d.m(v2, "backoff_policy");
            int m13 = C0512d.m(v2, "backoff_delay_duration");
            int m14 = C0512d.m(v2, "last_enqueue_time");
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
                    int u2 = C0512d.u(v2.getInt(m12));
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
                    arrayList.add(new o(string2, x2, string3, string4, a3, a4, j2, j3, j4, new C0408d(J2, v3, z3, z4, z5, z6, j10, j11, C0512d.c(v2.getBlob(i27))), i8, u2, j5, j6, j7, j8, z2, w2, i14, i16, j9, i19, i21, str));
                    m2 = i10;
                    i7 = i9;
                }
                v2.close();
                rVar.release();
                return arrayList;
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

    public final int g(String str) {
        Integer num;
        r b3 = r.b(1, "SELECT state FROM workspec WHERE id=?");
        b3.c(1, str);
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
        try {
            int i2 = 0;
            if (v2.moveToFirst()) {
                if (v2.isNull(0)) {
                    num = null;
                } else {
                    num = Integer.valueOf(v2.getInt(0));
                }
                if (num != null) {
                    i2 = C0512d.x(num.intValue());
                }
            }
            return i2;
        } finally {
            v2.close();
            b3.release();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v0, resolved type: C0.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v1, resolved type: C0.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v3, resolved type: C0.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r67v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v4, resolved type: C0.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v1, resolved type: C0.o} */
    /* JADX WARNING: type inference failed for: r34v2, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final C0.o h(java.lang.String r81) {
        /*
            r80 = this;
            java.lang.String r0 = "SELECT * FROM workspec WHERE id=?"
            r1 = 1
            g0.r r2 = g0.r.b(r1, r0)
            r0 = r81
            r2.c(r1, r0)
            r3 = r80
            androidx.work.impl.WorkDatabase r0 = r3.f175a
            r0.b()
            android.database.Cursor r4 = a.C0073a.v(r0, r2)
            java.lang.String r0 = "id"
            int r0 = K1.C0512d.m(r4, r0)     // Catch:{ all -> 0x0215 }
            java.lang.String r5 = "state"
            int r5 = K1.C0512d.m(r4, r5)     // Catch:{ all -> 0x0215 }
            java.lang.String r6 = "worker_class_name"
            int r6 = K1.C0512d.m(r4, r6)     // Catch:{ all -> 0x0215 }
            java.lang.String r7 = "input_merger_class_name"
            int r7 = K1.C0512d.m(r4, r7)     // Catch:{ all -> 0x0215 }
            java.lang.String r8 = "input"
            int r8 = K1.C0512d.m(r4, r8)     // Catch:{ all -> 0x0215 }
            java.lang.String r9 = "output"
            int r9 = K1.C0512d.m(r4, r9)     // Catch:{ all -> 0x0215 }
            java.lang.String r10 = "initial_delay"
            int r10 = K1.C0512d.m(r4, r10)     // Catch:{ all -> 0x0215 }
            java.lang.String r11 = "interval_duration"
            int r11 = K1.C0512d.m(r4, r11)     // Catch:{ all -> 0x0215 }
            java.lang.String r12 = "flex_duration"
            int r12 = K1.C0512d.m(r4, r12)     // Catch:{ all -> 0x0215 }
            java.lang.String r13 = "run_attempt_count"
            int r13 = K1.C0512d.m(r4, r13)     // Catch:{ all -> 0x0215 }
            java.lang.String r14 = "backoff_policy"
            int r14 = K1.C0512d.m(r4, r14)     // Catch:{ all -> 0x0215 }
            java.lang.String r15 = "backoff_delay_duration"
            int r15 = K1.C0512d.m(r4, r15)     // Catch:{ all -> 0x0215 }
            java.lang.String r1 = "last_enqueue_time"
            int r1 = K1.C0512d.m(r4, r1)     // Catch:{ all -> 0x0215 }
            java.lang.String r3 = "minimum_retention_duration"
            int r3 = K1.C0512d.m(r4, r3)     // Catch:{ all -> 0x0215 }
            r16 = r2
            java.lang.String r2 = "schedule_requested_at"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r81 = r2
            java.lang.String r2 = "run_in_foreground"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r17 = r2
            java.lang.String r2 = "out_of_quota_policy"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r18 = r2
            java.lang.String r2 = "period_count"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r19 = r2
            java.lang.String r2 = "generation"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r20 = r2
            java.lang.String r2 = "next_schedule_time_override"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r21 = r2
            java.lang.String r2 = "next_schedule_time_override_generation"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r22 = r2
            java.lang.String r2 = "stop_reason"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r23 = r2
            java.lang.String r2 = "trace_tag"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r24 = r2
            java.lang.String r2 = "required_network_type"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r25 = r2
            java.lang.String r2 = "required_network_request"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r26 = r2
            java.lang.String r2 = "requires_charging"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r27 = r2
            java.lang.String r2 = "requires_device_idle"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r28 = r2
            java.lang.String r2 = "requires_battery_not_low"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r29 = r2
            java.lang.String r2 = "requires_storage_not_low"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r30 = r2
            java.lang.String r2 = "trigger_content_update_delay"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r31 = r2
            java.lang.String r2 = "trigger_max_content_delay"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            r32 = r2
            java.lang.String r2 = "content_uri_triggers"
            int r2 = K1.C0512d.m(r4, r2)     // Catch:{ all -> 0x020c }
            boolean r33 = r4.moveToFirst()     // Catch:{ all -> 0x020c }
            r34 = 0
            if (r33 == 0) goto L_0x020e
            java.lang.String r36 = r4.getString(r0)     // Catch:{ all -> 0x020c }
            int r0 = r4.getInt(r5)     // Catch:{ all -> 0x020c }
            int r37 = K1.C0512d.x(r0)     // Catch:{ all -> 0x020c }
            java.lang.String r38 = r4.getString(r6)     // Catch:{ all -> 0x020c }
            java.lang.String r39 = r4.getString(r7)     // Catch:{ all -> 0x020c }
            byte[] r0 = r4.getBlob(r8)     // Catch:{ all -> 0x020c }
            t0.i r40 = t0.C0413i.a(r0)     // Catch:{ all -> 0x020c }
            byte[] r0 = r4.getBlob(r9)     // Catch:{ all -> 0x020c }
            t0.i r41 = t0.C0413i.a(r0)     // Catch:{ all -> 0x020c }
            long r42 = r4.getLong(r10)     // Catch:{ all -> 0x020c }
            long r44 = r4.getLong(r11)     // Catch:{ all -> 0x020c }
            long r46 = r4.getLong(r12)     // Catch:{ all -> 0x020c }
            int r49 = r4.getInt(r13)     // Catch:{ all -> 0x020c }
            int r0 = r4.getInt(r14)     // Catch:{ all -> 0x020c }
            int r50 = K1.C0512d.u(r0)     // Catch:{ all -> 0x020c }
            long r51 = r4.getLong(r15)     // Catch:{ all -> 0x020c }
            long r53 = r4.getLong(r1)     // Catch:{ all -> 0x020c }
            long r55 = r4.getLong(r3)     // Catch:{ all -> 0x020c }
            r0 = r81
            long r57 = r4.getLong(r0)     // Catch:{ all -> 0x020c }
            r0 = r17
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            r1 = 0
            if (r0 == 0) goto L_0x015f
            r0 = r18
            r59 = 1
            goto L_0x0163
        L_0x015f:
            r59 = r1
            r0 = r18
        L_0x0163:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            int r60 = K1.C0512d.w(r0)     // Catch:{ all -> 0x020c }
            r0 = r19
            int r61 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            r0 = r20
            int r62 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            r0 = r21
            long r63 = r4.getLong(r0)     // Catch:{ all -> 0x020c }
            r0 = r22
            int r65 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            r0 = r23
            int r66 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            r0 = r24
            boolean r3 = r4.isNull(r0)     // Catch:{ all -> 0x020c }
            if (r3 == 0) goto L_0x0196
        L_0x0191:
            r0 = r25
            r67 = r34
            goto L_0x019b
        L_0x0196:
            java.lang.String r34 = r4.getString(r0)     // Catch:{ all -> 0x020c }
            goto L_0x0191
        L_0x019b:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            int r70 = K1.C0512d.v(r0)     // Catch:{ all -> 0x020c }
            r0 = r26
            byte[] r0 = r4.getBlob(r0)     // Catch:{ all -> 0x020c }
            D0.k r69 = K1.C0512d.J(r0)     // Catch:{ all -> 0x020c }
            r0 = r27
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            if (r0 == 0) goto L_0x01ba
            r0 = r28
            r71 = 1
            goto L_0x01be
        L_0x01ba:
            r71 = r1
            r0 = r28
        L_0x01be:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            if (r0 == 0) goto L_0x01c9
            r0 = r29
            r72 = 1
            goto L_0x01cd
        L_0x01c9:
            r72 = r1
            r0 = r29
        L_0x01cd:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            if (r0 == 0) goto L_0x01d8
            r0 = r30
            r73 = 1
            goto L_0x01dc
        L_0x01d8:
            r73 = r1
            r0 = r30
        L_0x01dc:
            int r0 = r4.getInt(r0)     // Catch:{ all -> 0x020c }
            if (r0 == 0) goto L_0x01e7
            r0 = r31
            r74 = 1
            goto L_0x01eb
        L_0x01e7:
            r74 = r1
            r0 = r31
        L_0x01eb:
            long r75 = r4.getLong(r0)     // Catch:{ all -> 0x020c }
            r0 = r32
            long r77 = r4.getLong(r0)     // Catch:{ all -> 0x020c }
            byte[] r0 = r4.getBlob(r2)     // Catch:{ all -> 0x020c }
            java.util.LinkedHashSet r79 = K1.C0512d.c(r0)     // Catch:{ all -> 0x020c }
            t0.d r48 = new t0.d     // Catch:{ all -> 0x020c }
            r68 = r48
            r68.<init>(r69, r70, r71, r72, r73, r74, r75, r77, r79)     // Catch:{ all -> 0x020c }
            C0.o r34 = new C0.o     // Catch:{ all -> 0x020c }
            r35 = r34
            r35.<init>((java.lang.String) r36, (int) r37, (java.lang.String) r38, (java.lang.String) r39, (t0.C0413i) r40, (t0.C0413i) r41, (long) r42, (long) r44, (long) r46, (t0.C0408d) r48, (int) r49, (int) r50, (long) r51, (long) r53, (long) r55, (long) r57, (boolean) r59, (int) r60, (int) r61, (int) r62, (long) r63, (int) r65, (int) r66, (java.lang.String) r67)     // Catch:{ all -> 0x020c }
            goto L_0x020e
        L_0x020c:
            r0 = move-exception
            goto L_0x0218
        L_0x020e:
            r4.close()
            r16.release()
            return r34
        L_0x0215:
            r0 = move-exception
            r16 = r2
        L_0x0218:
            r4.close()
            r16.release()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.q.h(java.lang.String):C0.o");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [C0.n, java.lang.Object] */
    public final ArrayList i(String str) {
        r b3 = r.b(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        b3.c(1, str);
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
        try {
            ArrayList arrayList = new ArrayList(v2.getCount());
            while (v2.moveToNext()) {
                String string = v2.getString(0);
                int x2 = C0512d.x(v2.getInt(1));
                g.e(string, "id");
                ? obj = new Object();
                obj.f148a = string;
                obj.f149b = x2;
                arrayList.add(obj);
            }
            return arrayList;
        } finally {
            v2.close();
            b3.release();
        }
    }

    public final void j(String str, long j2) {
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        h hVar = this.f185l;
        j a3 = hVar.a();
        a3.i(1, j2);
        a3.c(2, str);
        try {
            workDatabase.c();
            a3.b();
            workDatabase.o();
            workDatabase.k();
            hVar.f(a3);
        } catch (Throwable th) {
            hVar.f(a3);
            throw th;
        }
    }

    public final void k(int i2, String str) {
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        h hVar = this.f184k;
        j a3 = hVar.a();
        a3.c(1, str);
        a3.i(2, (long) i2);
        try {
            workDatabase.c();
            a3.b();
            workDatabase.o();
            workDatabase.k();
            hVar.f(a3);
        } catch (Throwable th) {
            hVar.f(a3);
            throw th;
        }
    }

    public final void l(String str, long j2) {
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        h hVar = this.f181h;
        j a3 = hVar.a();
        a3.i(1, j2);
        a3.c(2, str);
        try {
            workDatabase.c();
            a3.b();
            workDatabase.o();
            workDatabase.k();
            hVar.f(a3);
        } catch (Throwable th) {
            hVar.f(a3);
            throw th;
        }
    }

    public final void m(String str, C0413i iVar) {
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        h hVar = this.g;
        j a3 = hVar.a();
        C0413i iVar2 = C0413i.f5477b;
        a3.k(1, C0512d.H(iVar));
        a3.c(2, str);
        try {
            workDatabase.c();
            a3.b();
            workDatabase.o();
            workDatabase.k();
            hVar.f(a3);
        } catch (Throwable th) {
            hVar.f(a3);
            throw th;
        }
    }

    public final void n(int i2, String str) {
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        h hVar = this.f178d;
        j a3 = hVar.a();
        a3.i(1, (long) C0512d.F(i2));
        a3.c(2, str);
        try {
            workDatabase.c();
            a3.b();
            workDatabase.o();
            workDatabase.k();
            hVar.f(a3);
        } catch (Throwable th) {
            hVar.f(a3);
            throw th;
        }
    }

    public final void o(int i2, String str) {
        WorkDatabase workDatabase = this.f175a;
        workDatabase.b();
        h hVar = this.n;
        j a3 = hVar.a();
        a3.i(1, (long) i2);
        a3.c(2, str);
        try {
            workDatabase.c();
            a3.b();
            workDatabase.o();
            workDatabase.k();
            hVar.f(a3);
        } catch (Throwable th) {
            hVar.f(a3);
            throw th;
        }
    }
}
