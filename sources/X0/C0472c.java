package x0;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import t0.k;
import t0.x;

/* renamed from: x0.c  reason: case insensitive filesystem */
public final class C0472c {

    /* renamed from: d  reason: collision with root package name */
    public static final String f5901d = x.g("SystemJobInfoConverter");

    /* renamed from: a  reason: collision with root package name */
    public final ComponentName f5902a;

    /* renamed from: b  reason: collision with root package name */
    public final k f5903b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5904c;

    public C0472c(Context context, k kVar, boolean z2) {
        this.f5903b = kVar;
        this.f5902a = new ComponentName(context.getApplicationContext(), SystemJobService.class);
        this.f5904c = z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0081, code lost:
        if (r2 < 26) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0084, code lost:
        if (r2 >= 24) goto L_0x009f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.app.job.JobInfo a(C0.o r14, int r15) {
        /*
            r13 = this;
            t0.d r0 = r14.f159j
            android.os.PersistableBundle r1 = new android.os.PersistableBundle
            r1.<init>()
            java.lang.String r2 = "EXTRA_WORK_SPEC_ID"
            java.lang.String r3 = r14.f151a
            r1.putString(r2, r3)
            java.lang.String r2 = "EXTRA_WORK_SPEC_GENERATION"
            int r3 = r14.c()
            r1.putInt(r2, r3)
            java.lang.String r2 = "EXTRA_IS_PERIODIC"
            boolean r3 = r14.f()
            r1.putBoolean(r2, r3)
            android.app.job.JobInfo$Builder r2 = new android.app.job.JobInfo$Builder
            android.content.ComponentName r3 = r13.f5902a
            r2.<init>(r15, r3)
            boolean r15 = r0.h()
            android.app.job.JobInfo$Builder r15 = r2.setRequiresCharging(r15)
            boolean r2 = r0.i()
            android.app.job.JobInfo$Builder r15 = r15.setRequiresDeviceIdle(r2)
            android.app.job.JobInfo$Builder r15 = r15.setExtras(r1)
            android.net.NetworkRequest r1 = r0.d()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 2
            r4 = 24
            r5 = 26
            r6 = 0
            r7 = 1
            r8 = 28
            if (r2 < r8) goto L_0x0052
            if (r1 == 0) goto L_0x0052
            android.support.v4.media.session.b.y(r15, r1)
            goto L_0x00a2
        L_0x0052:
            int r1 = r0.e()
            r9 = 30
            if (r2 < r9) goto L_0x0070
            r9 = 6
            if (r1 != r9) goto L_0x0070
            android.net.NetworkRequest$Builder r1 = new android.net.NetworkRequest$Builder
            r1.<init>()
            r9 = 25
            android.net.NetworkRequest$Builder r1 = r1.addCapability(r9)
            android.net.NetworkRequest r1 = r1.build()
            r15.setRequiredNetwork(r1)
            goto L_0x00a2
        L_0x0070:
            int r9 = s.f.d(r1)
            if (r9 == 0) goto L_0x009e
            if (r9 == r7) goto L_0x009a
            if (r9 == r3) goto L_0x009c
            r10 = 3
            if (r9 == r10) goto L_0x0084
            r10 = 4
            if (r9 == r10) goto L_0x0081
            goto L_0x0087
        L_0x0081:
            if (r2 < r5) goto L_0x0087
            goto L_0x009f
        L_0x0084:
            if (r2 < r4) goto L_0x0087
            goto L_0x009f
        L_0x0087:
            t0.x r9 = t0.x.e()
            java.lang.String r1 = com.google.common.math.a.t(r1)
            java.lang.String r10 = "API version too low. Cannot convert network type value "
            java.lang.String r1 = r10.concat(r1)
            java.lang.String r10 = f5901d
            r9.a(r10, r1)
        L_0x009a:
            r10 = r7
            goto L_0x009f
        L_0x009c:
            r10 = r3
            goto L_0x009f
        L_0x009e:
            r10 = r6
        L_0x009f:
            r15.setRequiredNetworkType(r10)
        L_0x00a2:
            boolean r1 = r0.i()
            if (r1 != 0) goto L_0x00b4
            int r1 = r14.f161l
            if (r1 != r3) goto L_0x00ae
            r1 = r6
            goto L_0x00af
        L_0x00ae:
            r1 = r7
        L_0x00af:
            long r9 = r14.f162m
            r15.setBackoffCriteria(r9, r1)
        L_0x00b4:
            long r9 = r14.a()
            t0.k r1 = r13.f5903b
            r1.getClass()
            long r11 = t0.k.b()
            long r9 = r9 - r11
            r11 = 0
            long r9 = java.lang.Math.max(r9, r11)
            if (r2 > r8) goto L_0x00ce
        L_0x00ca:
            r15.setMinimumLatency(r9)
            goto L_0x00de
        L_0x00ce:
            int r1 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r1 <= 0) goto L_0x00d3
            goto L_0x00ca
        L_0x00d3:
            boolean r1 = r14.f165q
            if (r1 != 0) goto L_0x00de
            boolean r1 = r13.f5904c
            if (r1 == 0) goto L_0x00de
            r15.setImportantWhileForeground(true)
        L_0x00de:
            if (r2 < r4) goto L_0x0117
            boolean r1 = r0.f()
            if (r1 == 0) goto L_0x0117
            java.util.Set r1 = r0.c()
            java.util.Iterator r1 = r1.iterator()
        L_0x00ee:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0109
            java.lang.Object r2 = r1.next()
            t0.c r2 = (t0.C0407c) r2
            boolean r3 = r2.f5461b
            com.google.android.material.datepicker.f.i()
            android.net.Uri r2 = r2.f5460a
            android.app.job.JobInfo$TriggerContentUri r2 = com.google.android.material.datepicker.f.b(r2, r3)
            r15.addTriggerContentUri(r2)
            goto L_0x00ee
        L_0x0109:
            long r1 = r0.b()
            r15.setTriggerContentUpdateDelay(r1)
            long r1 = r0.a()
            r15.setTriggerContentMaxDelay(r1)
        L_0x0117:
            r15.setPersisted(r6)
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r5) goto L_0x012c
            boolean r2 = r0.g()
            r15.setRequiresBatteryNotLow(r2)
            boolean r0 = r0.j()
            r15.setRequiresStorageNotLow(r0)
        L_0x012c:
            int r0 = r14.f160k
            if (r0 <= 0) goto L_0x0132
            r0 = r7
            goto L_0x0133
        L_0x0132:
            r0 = r6
        L_0x0133:
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 <= 0) goto L_0x0138
            r6 = r7
        L_0x0138:
            r2 = 31
            if (r1 < r2) goto L_0x0147
            boolean r2 = r14.f165q
            if (r2 == 0) goto L_0x0147
            if (r0 != 0) goto L_0x0147
            if (r6 != 0) goto L_0x0147
            r15.setExpedited(true)
        L_0x0147:
            r0 = 35
            if (r1 < r0) goto L_0x0154
            java.lang.String r14 = r14.d()
            if (r14 == 0) goto L_0x0154
            r15.setTraceTag(r14)
        L_0x0154:
            android.app.job.JobInfo r14 = r15.build()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.C0472c.a(C0.o, int):android.app.job.JobInfo");
    }
}
