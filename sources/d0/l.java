package D0;

import C0.c;
import C0.h;
import C0.q;
import a.C0073a;
import android.database.Cursor;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import com.google.common.math.a;
import f1.g;
import g0.r;
import java.util.ArrayList;
import java.util.List;
import l0.j;
import t0.C0403H;
import t0.C0405a;
import t0.x;
import u0.C0425H;
import u0.C0432f;
import u0.C0434h;
import u0.C0443q;
import u0.u;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f207a = {13, 15, 14};

    public static final void a(u uVar, String str) {
        C0425H b3;
        WorkDatabase workDatabase = uVar.f5766r;
        g.d(workDatabase, "workManagerImpl.workDatabase");
        q t2 = workDatabase.t();
        c f2 = workDatabase.f();
        ArrayList J2 = U0.g.J(str);
        while (!J2.isEmpty()) {
            String str2 = (String) U0.l.L(J2);
            int g = t2.g(str2);
            if (!(g == 3 || g == 4)) {
                WorkDatabase workDatabase2 = t2.f175a;
                workDatabase2.b();
                h hVar = t2.f179e;
                j a3 = hVar.a();
                a3.c(1, str2);
                try {
                    workDatabase2.c();
                    a3.b();
                    workDatabase2.o();
                    workDatabase2.k();
                    hVar.f(a3);
                } catch (Throwable th) {
                    hVar.f(a3);
                    throw th;
                }
            }
            J2.addAll(f2.h(str2));
        }
        C0432f fVar = uVar.f5769u;
        g.d(fVar, "workManagerImpl.processor");
        synchronized (fVar.f5735k) {
            x e2 = x.e();
            String str3 = C0432f.f5725l;
            e2.a(str3, "Processor cancelling " + str);
            fVar.f5733i.add(str);
            b3 = fVar.b(str);
        }
        C0432f.e(str, b3, 1);
        for (C0434h a4 : uVar.f5768t) {
            a4.a(str);
        }
    }

    /* JADX INFO: finally extract failed */
    public static final void b(WorkDatabase workDatabase, C0405a aVar, C0443q qVar) {
        int i2;
        int i3 = 0;
        g.e(aVar, "configuration");
        if (Build.VERSION.SDK_INT >= 24) {
            ArrayList J2 = U0.g.J(qVar);
            int i4 = 0;
            while (!J2.isEmpty()) {
                List<C0403H> list = ((C0443q) U0.l.L(J2)).f5753f;
                g.d(list, "current.work");
                if (list.isEmpty()) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    for (C0403H h2 : list) {
                        if (h2.f5441b.f159j.f() && (i2 = i2 + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                    continue;
                }
                i4 += i2;
            }
            if (i4 != 0) {
                q t2 = workDatabase.t();
                t2.getClass();
                r b3 = r.b(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                WorkDatabase workDatabase2 = t2.f175a;
                workDatabase2.b();
                Cursor v2 = C0073a.v(workDatabase2, b3);
                try {
                    if (v2.moveToFirst()) {
                        i3 = v2.getInt(0);
                    }
                    v2.close();
                    b3.release();
                    int i5 = i3 + i4;
                    int i6 = aVar.f5454j;
                    if (i5 > i6) {
                        StringBuilder sb = new StringBuilder("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ");
                        sb.append(i6);
                        sb.append(";\nalready enqueued count: ");
                        sb.append(i3);
                        sb.append(";\ncurrent enqueue operation count: ");
                        throw new IllegalArgumentException(a.i(sb, i4, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
                    }
                } catch (Throwable th) {
                    v2.close();
                    b3.release();
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r1.removeCapability(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0053, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0054, code lost:
        r9 = t0.x.e();
        r10 = D0.k.f205b;
        r10 = D0.k.f205b;
        r7 = "Ignoring removing default capability '" + r7 + '\'';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006f, code lost:
        if (r9.f5505a <= 5) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0071, code lost:
        android.util.Log.w(r10, r7, r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static D0.k c(int[] r13, int[] r14) {
        /*
            D0.k r0 = new D0.k
            android.net.NetworkRequest$Builder r1 = new android.net.NetworkRequest$Builder
            r1.<init>()
            int r2 = r13.length
            r3 = 0
            r4 = r3
        L_0x000a:
            r5 = 5
            r6 = 39
            if (r4 >= r2) goto L_0x0039
            r7 = r13[r4]
            r1.addCapability(r7)     // Catch:{ IllegalArgumentException -> 0x0015 }
            goto L_0x0036
        L_0x0015:
            r8 = move-exception
            t0.x r9 = t0.x.e()
            java.lang.String r10 = D0.k.f205b
            java.lang.String r10 = D0.k.f205b
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Ignoring adding capability '"
            r11.<init>(r12)
            r11.append(r7)
            r11.append(r6)
            java.lang.String r6 = r11.toString()
            int r7 = r9.f5505a
            if (r7 > r5) goto L_0x0036
            android.util.Log.w(r10, r6, r8)
        L_0x0036:
            int r4 = r4 + 1
            goto L_0x000a
        L_0x0039:
            int[] r2 = f207a
            r4 = r3
        L_0x003c:
            r7 = 3
            if (r4 >= r7) goto L_0x0077
            r7 = r2[r4]
            int r8 = r13.length
            r9 = r3
        L_0x0043:
            if (r9 >= r8) goto L_0x004f
            r10 = r13[r9]
            if (r7 != r10) goto L_0x004c
            if (r9 < 0) goto L_0x004f
            goto L_0x0074
        L_0x004c:
            int r9 = r9 + 1
            goto L_0x0043
        L_0x004f:
            r1.removeCapability(r7)     // Catch:{ IllegalArgumentException -> 0x0053 }
            goto L_0x0074
        L_0x0053:
            r8 = move-exception
            t0.x r9 = t0.x.e()
            java.lang.String r10 = D0.k.f205b
            java.lang.String r10 = D0.k.f205b
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Ignoring removing default capability '"
            r11.<init>(r12)
            r11.append(r7)
            r11.append(r6)
            java.lang.String r7 = r11.toString()
            int r9 = r9.f5505a
            if (r9 > r5) goto L_0x0074
            android.util.Log.w(r10, r7, r8)
        L_0x0074:
            int r4 = r4 + 1
            goto L_0x003c
        L_0x0077:
            int r13 = r14.length
        L_0x0078:
            if (r3 >= r13) goto L_0x0082
            r2 = r14[r3]
            r1.addTransportType(r2)
            int r3 = r3 + 1
            goto L_0x0078
        L_0x0082:
            android.net.NetworkRequest r13 = r1.build()
            java.lang.String r14 = "networkRequest.build()"
            f1.g.d(r13, r14)
            r0.<init>(r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.l.c(int[], int[]):D0.k");
    }
}
