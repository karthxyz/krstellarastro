package androidx.work.impl.workers;

import F0.b;
import W0.d;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import f1.g;
import java.util.concurrent.Executor;
import m1.C0541v;

public final class ConstraintTrackingWorker extends CoroutineWorker {
    public final WorkerParameters g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        g.e(context, "appContext");
        g.e(workerParameters, "workerParameters");
        this.g = workerParameters;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object d(androidx.work.impl.workers.ConstraintTrackingWorker r4, t0.w r5, f.O r6, C0.o r7, W0.d r8) {
        /*
            r4.getClass()
            boolean r0 = r8 instanceof F0.c
            if (r0 == 0) goto L_0x0016
            r0 = r8
            F0.c r0 = (F0.c) r0
            int r1 = r0.f245j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f245j = r1
            goto L_0x001b
        L_0x0016:
            F0.c r0 = new F0.c
            r0.<init>(r4, r8)
        L_0x001b:
            java.lang.Object r4 = r0.g
            X0.a r8 = X0.a.f1858c
            int r1 = r0.f245j
            r2 = 1
            if (r1 == 0) goto L_0x0032
            if (r1 != r2) goto L_0x002a
            K1.C0512d.G(r4)
            goto L_0x0044
        L_0x002a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0032:
            K1.C0512d.G(r4)
            F0.e r4 = new F0.e
            r1 = 0
            r4.<init>(r5, r6, r7, r1)
            r0.f245j = r2
            java.lang.Object r4 = m1.C0541v.c(r4, r0)
            if (r4 != r8) goto L_0x0044
            goto L_0x004a
        L_0x0044:
            java.lang.String r5 = "delegate: ListenableWork….cancel()\n        }\n    }"
            f1.g.d(r4, r5)
            r8 = r4
        L_0x004a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.d(androidx.work.impl.workers.ConstraintTrackingWorker, t0.w, f.O, C0.o, W0.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object e(androidx.work.impl.workers.ConstraintTrackingWorker r15, W0.d r16) {
        /*
            r7 = r15
            r0 = r16
            androidx.work.WorkerParameters r1 = r7.g
            boolean r2 = r0 instanceof F0.f
            if (r2 == 0) goto L_0x0019
            r2 = r0
            F0.f r2 = (F0.f) r2
            int r3 = r2.f261p
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.f261p = r3
        L_0x0017:
            r0 = r2
            goto L_0x001f
        L_0x0019:
            F0.f r2 = new F0.f
            r2.<init>(r15, r0)
            goto L_0x0017
        L_0x001f:
            java.lang.Object r2 = r0.f259j
            X0.a r8 = X0.a.f1858c
            int r3 = r0.f261p
            r9 = 1
            if (r3 == 0) goto L_0x003f
            if (r3 != r9) goto L_0x0037
            t0.w r1 = r0.f258i
            androidx.work.impl.workers.ConstraintTrackingWorker r3 = r0.g
            K1.C0512d.G(r2)     // Catch:{ CancellationException -> 0x0033 }
            goto L_0x0102
        L_0x0033:
            r0 = move-exception
            r7 = r3
            goto L_0x010b
        L_0x0037:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003f:
            K1.C0512d.G(r2)
            androidx.work.WorkerParameters r2 = r7.f5500b
            t0.i r3 = r2.f4048b
            r3.getClass()
            java.util.HashMap r3 = r3.f5478a
            java.lang.String r4 = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"
            java.lang.Object r3 = r3.get(r4)
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L_0x0058
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0059
        L_0x0058:
            r3 = 0
        L_0x0059:
            java.lang.String r4 = "No worker to delegate to."
            if (r3 == 0) goto L_0x0167
            int r5 = r3.length()
            if (r5 != 0) goto L_0x0065
            goto L_0x0167
        L_0x0065:
            android.content.Context r5 = r7.f5499a
            u0.u r6 = u0.u.G(r5)
            androidx.work.impl.WorkDatabase r10 = r6.f5766r
            C0.q r10 = r10.t()
            java.util.UUID r11 = r2.f4047a
            java.lang.String r11 = r11.toString()
            java.lang.String r12 = "id.toString()"
            f1.g.d(r11, r12)
            C0.o r10 = r10.h(r11)
            if (r10 != 0) goto L_0x0089
            t0.s r8 = new t0.s
            r8.<init>()
            goto L_0x0175
        L_0x0089:
            f.O r11 = new f.O
            java.lang.String r12 = "workManagerImpl.trackers"
            A0.o r13 = r6.f5773y
            f1.g.d(r13, r12)
            r11.<init>((A0.o) r13)
            boolean r12 = r11.a(r10)
            if (r12 != 0) goto L_0x00be
            java.lang.String r0 = F0.m.f275a
            t0.x r1 = t0.x.e()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Constraints not met for delegate "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r3 = ". Requesting retry."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.a(r0, r2)
            t0.t r8 = new t0.t
            r8.<init>()
            goto L_0x0175
        L_0x00be:
            java.lang.String r12 = F0.m.f275a
            t0.x r13 = t0.x.e()
            java.lang.String r14 = "Constraints met for delegate "
            java.lang.String r14 = r14.concat(r3)
            r13.a(r12, r14)
            t0.k r2 = r2.f4052f     // Catch:{ all -> 0x0153 }
            java.lang.String r12 = "applicationContext"
            f1.g.d(r5, r12)     // Catch:{ all -> 0x0153 }
            t0.w r12 = r2.a(r5, r3, r1)     // Catch:{ all -> 0x0153 }
            C0.i r1 = r1.f4051e
            java.lang.Object r1 = r1.g
            E0.a r1 = (E0.a) r1
            java.lang.String r2 = "workerParameters.taskExecutor.mainThreadExecutor"
            f1.g.d(r1, r2)
            m1.r r13 = m1.C0541v.g(r1)     // Catch:{ CancellationException -> 0x0109 }
            F0.g r14 = new F0.g     // Catch:{ CancellationException -> 0x0109 }
            r6 = 0
            r1 = r14
            r2 = r15
            r3 = r12
            r4 = r11
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)     // Catch:{ CancellationException -> 0x0109 }
            r0.g = r7     // Catch:{ CancellationException -> 0x0109 }
            r0.f258i = r12     // Catch:{ CancellationException -> 0x0109 }
            r0.f261p = r9     // Catch:{ CancellationException -> 0x0109 }
            java.lang.Object r2 = m1.C0541v.r(r13, r14, r0)     // Catch:{ CancellationException -> 0x0109 }
            if (r2 != r8) goto L_0x0100
            goto L_0x0175
        L_0x0100:
            r3 = r7
            r1 = r12
        L_0x0102:
            t0.v r2 = (t0.v) r2     // Catch:{ CancellationException -> 0x0033 }
            r8 = r2
            goto L_0x0175
        L_0x0107:
            r1 = r12
            goto L_0x010b
        L_0x0109:
            r0 = move-exception
            goto L_0x0107
        L_0x010b:
            java.util.concurrent.atomic.AtomicInteger r2 = r7.f5501c
            int r2 = r2.get()
            r3 = -256(0xffffffffffffff00, float:NaN)
            if (r2 == r3) goto L_0x0116
            goto L_0x011a
        L_0x0116:
            boolean r2 = r0 instanceof F0.a
            if (r2 == 0) goto L_0x0147
        L_0x011a:
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r2 >= r4) goto L_0x0123
            r2 = -512(0xfffffffffffffe00, float:NaN)
            goto L_0x0139
        L_0x0123:
            java.util.concurrent.atomic.AtomicInteger r2 = r7.f5501c
            int r4 = r2.get()
            if (r4 == r3) goto L_0x0130
            int r2 = r2.get()
            goto L_0x0139
        L_0x0130:
            boolean r2 = r0 instanceof F0.a
            if (r2 == 0) goto L_0x013f
            r2 = r0
            F0.a r2 = (F0.a) r2
            int r2 = r2.f241c
        L_0x0139:
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f5501c
            r1.compareAndSet(r3, r2)
            goto L_0x0147
        L_0x013f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unreachable"
            r0.<init>(r1)
            throw r0
        L_0x0147:
            boolean r1 = r0 instanceof F0.a
            if (r1 == 0) goto L_0x0152
            t0.t r0 = new t0.t
            r0.<init>()
            r8 = r0
            goto L_0x0175
        L_0x0152:
            throw r0
        L_0x0153:
            java.lang.String r0 = F0.m.f275a
            t0.x r1 = t0.x.e()
            r1.a(r0, r4)
            t0.a r0 = r6.f5765q
            r0.getClass()
            t0.s r8 = new t0.s
            r8.<init>()
            goto L_0x0175
        L_0x0167:
            java.lang.String r0 = F0.m.f275a
            t0.x r1 = t0.x.e()
            r1.c(r0, r4)
            t0.s r8 = new t0.s
            r8.<init>()
        L_0x0175:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.e(androidx.work.impl.workers.ConstraintTrackingWorker, W0.d):java.lang.Object");
    }

    public final Object c(d dVar) {
        Executor executor = this.f5500b.f4049c;
        g.d(executor, "backgroundExecutor");
        return C0541v.r(C0541v.g(executor), new b(this, (d) null), dVar);
    }
}
