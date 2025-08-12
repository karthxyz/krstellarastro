package u0;

import B0.a;
import B0.d;
import C0.i;
import C0.o;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import t0.C0405a;
import t0.x;

/* renamed from: u0.f  reason: case insensitive filesystem */
public final class C0432f implements a {

    /* renamed from: l  reason: collision with root package name */
    public static final String f5725l = x.g("Processor");

    /* renamed from: a  reason: collision with root package name */
    public PowerManager.WakeLock f5726a = null;

    /* renamed from: b  reason: collision with root package name */
    public final Context f5727b;

    /* renamed from: c  reason: collision with root package name */
    public final C0405a f5728c;

    /* renamed from: d  reason: collision with root package name */
    public final i f5729d;

    /* renamed from: e  reason: collision with root package name */
    public final WorkDatabase f5730e;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f5731f = new HashMap();
    public final HashMap g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f5732h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public final HashSet f5733i = new HashSet();

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList f5734j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public final Object f5735k = new Object();

    public C0432f(Context context, C0405a aVar, i iVar, WorkDatabase workDatabase) {
        this.f5727b = context;
        this.f5728c = aVar;
        this.f5729d = iVar;
        this.f5730e = workDatabase;
    }

    public static boolean e(String str, C0425H h2, int i2) {
        String str2 = f5725l;
        if (h2 != null) {
            h2.f5706m.a(new v(i2));
            x e2 = x.e();
            e2.a(str2, "WorkerWrapper interrupted for " + str);
            return true;
        }
        x e3 = x.e();
        e3.a(str2, "WorkerWrapper could not be found for " + str);
        return false;
    }

    public final void a(C0428b bVar) {
        synchronized (this.f5735k) {
            this.f5734j.add(bVar);
        }
    }

    public final C0425H b(String str) {
        boolean z2;
        C0425H h2 = (C0425H) this.f5731f.remove(str);
        if (h2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            h2 = (C0425H) this.g.remove(str);
        }
        this.f5732h.remove(str);
        if (z2) {
            synchronized (this.f5735k) {
                try {
                    if (!(true ^ this.f5731f.isEmpty())) {
                        Context context = this.f5727b;
                        String str2 = d.f80r;
                        Intent intent = new Intent(context, SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        this.f5727b.startService(intent);
                        PowerManager.WakeLock wakeLock = this.f5726a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f5726a = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h2;
    }

    public final o c(String str) {
        synchronized (this.f5735k) {
            try {
                C0425H d2 = d(str);
                if (d2 == null) {
                    return null;
                }
                o oVar = d2.f5695a;
                return oVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0425H d(String str) {
        C0425H h2 = (C0425H) this.f5731f.get(str);
        if (h2 == null) {
            return (C0425H) this.g.get(str);
        }
        return h2;
    }

    public final boolean f(String str) {
        boolean z2;
        synchronized (this.f5735k) {
            if (d(str) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public final void g(C0428b bVar) {
        synchronized (this.f5735k) {
            this.f5734j.remove(bVar);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0095, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(u0.C0437k r12, C0.s r13) {
        /*
            r11 = this;
            java.lang.String r13 = "Work "
            C0.j r0 = r12.f5742a
            java.lang.String r1 = r0.f140a
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            androidx.work.impl.WorkDatabase r2 = r11.f5730e
            u0.d r3 = new u0.d
            r3.<init>(r11, r9, r1)
            java.lang.Object r2 = r2.n(r3)
            r8 = r2
            C0.o r8 = (C0.o) r8
            r2 = 0
            if (r8 != 0) goto L_0x0042
            t0.x r12 = t0.x.e()
            java.lang.String r13 = f5725l
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Didn't find WorkSpec for id "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            r12.h(r13, r1)
            C0.i r12 = r11.f5729d
            java.lang.Object r12 = r12.g
            E0.a r12 = (E0.a) r12
            u0.e r13 = new u0.e
            r13.<init>(r11, r0)
            r12.execute(r13)
            return r2
        L_0x0042:
            java.lang.Object r10 = r11.f5735k
            monitor-enter(r10)
            boolean r3 = r11.f(r1)     // Catch:{ all -> 0x0083 }
            if (r3 == 0) goto L_0x0096
            java.util.HashMap r3 = r11.f5732h     // Catch:{ all -> 0x0083 }
            java.lang.Object r1 = r3.get(r1)     // Catch:{ all -> 0x0083 }
            java.util.Set r1 = (java.util.Set) r1     // Catch:{ all -> 0x0083 }
            java.util.Iterator r3 = r1.iterator()     // Catch:{ all -> 0x0083 }
            java.lang.Object r3 = r3.next()     // Catch:{ all -> 0x0083 }
            u0.k r3 = (u0.C0437k) r3     // Catch:{ all -> 0x0083 }
            C0.j r3 = r3.f5742a     // Catch:{ all -> 0x0083 }
            int r3 = r3.f141b     // Catch:{ all -> 0x0083 }
            int r4 = r0.f141b     // Catch:{ all -> 0x0083 }
            if (r3 != r4) goto L_0x0086
            r1.add(r12)     // Catch:{ all -> 0x0083 }
            t0.x r12 = t0.x.e()     // Catch:{ all -> 0x0083 }
            java.lang.String r1 = f5725l     // Catch:{ all -> 0x0083 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0083 }
            r3.<init>(r13)     // Catch:{ all -> 0x0083 }
            r3.append(r0)     // Catch:{ all -> 0x0083 }
            java.lang.String r13 = " is already enqueued for processing"
            r3.append(r13)     // Catch:{ all -> 0x0083 }
            java.lang.String r13 = r3.toString()     // Catch:{ all -> 0x0083 }
            r12.a(r1, r13)     // Catch:{ all -> 0x0083 }
            goto L_0x0094
        L_0x0083:
            r12 = move-exception
            goto L_0x0124
        L_0x0086:
            C0.i r12 = r11.f5729d     // Catch:{ all -> 0x0083 }
            java.lang.Object r12 = r12.g     // Catch:{ all -> 0x0083 }
            E0.a r12 = (E0.a) r12     // Catch:{ all -> 0x0083 }
            u0.e r13 = new u0.e     // Catch:{ all -> 0x0083 }
            r13.<init>(r11, r0)     // Catch:{ all -> 0x0083 }
            r12.execute(r13)     // Catch:{ all -> 0x0083 }
        L_0x0094:
            monitor-exit(r10)     // Catch:{ all -> 0x0083 }
            return r2
        L_0x0096:
            int r13 = r8.f168t     // Catch:{ all -> 0x0083 }
            int r3 = r0.f141b     // Catch:{ all -> 0x0083 }
            if (r13 == r3) goto L_0x00ac
            C0.i r12 = r11.f5729d     // Catch:{ all -> 0x0083 }
            java.lang.Object r12 = r12.g     // Catch:{ all -> 0x0083 }
            E0.a r12 = (E0.a) r12     // Catch:{ all -> 0x0083 }
            u0.e r13 = new u0.e     // Catch:{ all -> 0x0083 }
            r13.<init>(r11, r0)     // Catch:{ all -> 0x0083 }
            r12.execute(r13)     // Catch:{ all -> 0x0083 }
            monitor-exit(r10)     // Catch:{ all -> 0x0083 }
            return r2
        L_0x00ac:
            androidx.appcompat.widget.A1 r13 = new androidx.appcompat.widget.A1     // Catch:{ all -> 0x0083 }
            android.content.Context r3 = r11.f5727b     // Catch:{ all -> 0x0083 }
            t0.a r4 = r11.f5728c     // Catch:{ all -> 0x0083 }
            C0.i r5 = r11.f5729d     // Catch:{ all -> 0x0083 }
            androidx.work.impl.WorkDatabase r7 = r11.f5730e     // Catch:{ all -> 0x0083 }
            r2 = r13
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0083 }
            u0.H r2 = new u0.H     // Catch:{ all -> 0x0083 }
            r2.<init>(r13)     // Catch:{ all -> 0x0083 }
            C0.i r13 = r2.f5698d     // Catch:{ all -> 0x0083 }
            java.lang.Object r13 = r13.f138d     // Catch:{ all -> 0x0083 }
            m1.r r13 = (m1.r) r13     // Catch:{ all -> 0x0083 }
            m1.V r3 = m1.C0541v.b()     // Catch:{ all -> 0x0083 }
            r13.getClass()     // Catch:{ all -> 0x0083 }
            W0.i r13 = android.support.v4.media.session.b.w(r13, r3)     // Catch:{ all -> 0x0083 }
            u0.D r3 = new u0.D     // Catch:{ all -> 0x0083 }
            r4 = 0
            r3.<init>(r2, r4)     // Catch:{ all -> 0x0083 }
            r.l r13 = a.C0073a.q(r13, r3)     // Catch:{ all -> 0x0083 }
            D0.b r3 = new D0.b     // Catch:{ all -> 0x0083 }
            r4 = 2
            r3.<init>(r11, r4, r13, r2)     // Catch:{ all -> 0x0083 }
            C0.i r4 = r11.f5729d     // Catch:{ all -> 0x0083 }
            java.lang.Object r4 = r4.g     // Catch:{ all -> 0x0083 }
            E0.a r4 = (E0.a) r4     // Catch:{ all -> 0x0083 }
            r.k r13 = r13.f5341d     // Catch:{ all -> 0x0083 }
            r13.addListener(r3, r4)     // Catch:{ all -> 0x0083 }
            java.util.HashMap r13 = r11.g     // Catch:{ all -> 0x0083 }
            r13.put(r1, r2)     // Catch:{ all -> 0x0083 }
            java.util.HashSet r13 = new java.util.HashSet     // Catch:{ all -> 0x0083 }
            r13.<init>()     // Catch:{ all -> 0x0083 }
            r13.add(r12)     // Catch:{ all -> 0x0083 }
            java.util.HashMap r12 = r11.f5732h     // Catch:{ all -> 0x0083 }
            r12.put(r1, r13)     // Catch:{ all -> 0x0083 }
            monitor-exit(r10)     // Catch:{ all -> 0x0083 }
            t0.x r12 = t0.x.e()
            java.lang.String r13 = f5725l
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class<u0.f> r2 = u0.C0432f.class
            java.lang.String r2 = r2.getSimpleName()
            r1.append(r2)
            java.lang.String r2 = ": processing "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r12.a(r13, r0)
            r12 = 1
            return r12
        L_0x0124:
            monitor-exit(r10)     // Catch:{ all -> 0x0083 }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.C0432f.h(u0.k, C0.s):boolean");
    }

    public final boolean i(C0437k kVar, int i2) {
        String str = kVar.f5742a.f140a;
        synchronized (this.f5735k) {
            try {
                if (this.f5731f.get(str) != null) {
                    x e2 = x.e();
                    String str2 = f5725l;
                    e2.a(str2, "Ignored stopWork. WorkerWrapper " + str + " is in foreground");
                    return false;
                }
                Set set = (Set) this.f5732h.get(str);
                if (set != null) {
                    if (set.contains(kVar)) {
                        C0425H b3 = b(str);
                        return e(str, b3, i2);
                    }
                }
                return false;
            } finally {
            }
        }
    }
}
