package u0;

import B0.a;
import C0.c;
import C0.h;
import C0.i;
import C0.o;
import C0.q;
import U0.f;
import android.content.Context;
import androidx.appcompat.widget.A1;
import androidx.work.impl.WorkDatabase;
import e1.l;
import f1.g;
import java.util.ArrayList;
import java.util.List;
import l0.j;
import m1.C0541v;
import m1.V;
import t0.C0405a;
import t0.C0413i;
import t0.k;
import t0.s;
import t0.v;

/* renamed from: u0.H  reason: case insensitive filesystem */
public final class C0425H {

    /* renamed from: a  reason: collision with root package name */
    public final o f5695a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f5696b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5697c;

    /* renamed from: d  reason: collision with root package name */
    public final i f5698d;

    /* renamed from: e  reason: collision with root package name */
    public final C0405a f5699e;

    /* renamed from: f  reason: collision with root package name */
    public final k f5700f;
    public final a g;

    /* renamed from: h  reason: collision with root package name */
    public final WorkDatabase f5701h;

    /* renamed from: i  reason: collision with root package name */
    public final q f5702i;

    /* renamed from: j  reason: collision with root package name */
    public final c f5703j;

    /* renamed from: k  reason: collision with root package name */
    public final List f5704k;

    /* renamed from: l  reason: collision with root package name */
    public final String f5705l;

    /* renamed from: m  reason: collision with root package name */
    public final V f5706m = C0541v.b();

    public C0425H(A1 a12) {
        o oVar = (o) a12.f2185f;
        this.f5695a = oVar;
        this.f5696b = a12.f2180a;
        String str = oVar.f151a;
        this.f5697c = str;
        this.f5698d = (i) a12.f2182c;
        C0405a aVar = (C0405a) a12.f2181b;
        this.f5699e = aVar;
        this.f5700f = aVar.f5449d;
        this.g = (a) a12.f2183d;
        WorkDatabase workDatabase = (WorkDatabase) a12.f2184e;
        this.f5701h = workDatabase;
        this.f5702i = workDatabase.t();
        this.f5703j = workDatabase.f();
        List list = (List) a12.g;
        this.f5704k = list;
        this.f5705l = com.google.common.math.a.j(A.a.t("Work [ id=", str, ", tags={ "), f.O(list, ",", (l) null, 62), " } ]");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r0v10, types: [androidx.work.WorkerParameters, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(u0.C0425H r19, W0.d r20) {
        /*
            r1 = r19
            r0 = r20
            r3 = 3
            r4 = 0
            r5 = 1
            r19.getClass()
            boolean r6 = r0 instanceof u0.C0422E
            if (r6 == 0) goto L_0x001d
            r6 = r0
            u0.E r6 = (u0.C0422E) r6
            int r7 = r6.f5687o
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r7 & r8
            if (r9 == 0) goto L_0x001d
            int r7 = r7 - r8
            r6.f5687o = r7
            goto L_0x0022
        L_0x001d:
            u0.E r6 = new u0.E
            r6.<init>(r1, r0)
        L_0x0022:
            java.lang.Object r0 = r6.f5685i
            X0.a r7 = X0.a.f1858c
            int r8 = r6.f5687o
            if (r8 == 0) goto L_0x0041
            if (r8 != r5) goto L_0x0039
            u0.H r1 = r6.g
            K1.C0512d.G(r0)     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            goto L_0x0250
        L_0x0033:
            r0 = move-exception
            goto L_0x025d
        L_0x0036:
            r0 = move-exception
            goto L_0x027e
        L_0x0039:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0041:
            K1.C0512d.G(r0)
            t0.a r8 = r1.f5699e
            t0.k r0 = r8.f5457m
            r0.getClass()
            boolean r9 = C0.f.t()
            C0.o r10 = r1.f5695a
            java.lang.String r11 = r10.f172x
            java.lang.String r12 = r10.f153c
            if (r9 == 0) goto L_0x00b2
            if (r11 == 0) goto L_0x00b2
            int r0 = r10.hashCode()
            t0.k r14 = r8.f5457m
            r14.getClass()
            int r14 = android.os.Build.VERSION.SDK_INT
            r15 = 29
            if (r14 < r15) goto L_0x0070
            java.lang.String r2 = C0.f.D(r11)
            o0.C0373a.a(r2, r0)
            goto L_0x00b2
        L_0x0070:
            java.lang.String r14 = C0.f.D(r11)
            java.lang.String r15 = "asyncTraceBegin"
            java.lang.reflect.Method r16 = C0.f.f131c     // Catch:{ Exception -> 0x0093 }
            if (r16 != 0) goto L_0x0095
            java.lang.Class<android.os.Trace> r13 = android.os.Trace.class
            java.lang.Class[] r2 = new java.lang.Class[r3]     // Catch:{ Exception -> 0x0093 }
            java.lang.Class r17 = java.lang.Long.TYPE     // Catch:{ Exception -> 0x0093 }
            r2[r4] = r17     // Catch:{ Exception -> 0x0093 }
            java.lang.Class<java.lang.String> r17 = java.lang.String.class
            r2[r5] = r17     // Catch:{ Exception -> 0x0093 }
            java.lang.Class r17 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0093 }
            r16 = 2
            r2[r16] = r17     // Catch:{ Exception -> 0x0093 }
            java.lang.reflect.Method r2 = r13.getMethod(r15, r2)     // Catch:{ Exception -> 0x0093 }
            C0.f.f131c = r2     // Catch:{ Exception -> 0x0093 }
            goto L_0x0095
        L_0x0093:
            r0 = move-exception
            goto L_0x00af
        L_0x0095:
            java.lang.reflect.Method r2 = C0.f.f131c     // Catch:{ Exception -> 0x0093 }
            long r17 = C0.f.f129a     // Catch:{ Exception -> 0x0093 }
            java.lang.Long r13 = java.lang.Long.valueOf(r17)     // Catch:{ Exception -> 0x0093 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ Exception -> 0x0093 }
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0093 }
            r3[r4] = r13     // Catch:{ Exception -> 0x0093 }
            r3[r5] = r14     // Catch:{ Exception -> 0x0093 }
            r13 = 2
            r3[r13] = r0     // Catch:{ Exception -> 0x0093 }
            r13 = 0
            r2.invoke(r13, r3)     // Catch:{ Exception -> 0x0093 }
            goto L_0x00b2
        L_0x00af:
            C0.f.q(r15, r0)
        L_0x00b2:
            u0.w r0 = new u0.w
            r0.<init>(r1, r4)
            androidx.work.impl.WorkDatabase r2 = r1.f5701h
            java.lang.Object r0 = r2.n(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            java.lang.String r3 = "shouldExit"
            f1.g.d(r0, r3)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00d1
            u0.z r7 = new u0.z
            r7.<init>()
            goto L_0x02b6
        L_0x00d1:
            boolean r0 = r10.f()
            t0.i r3 = r10.f155e
            java.lang.String r13 = r1.f5697c
            if (r0 == 0) goto L_0x00dd
            goto L_0x01b5
        L_0x00dd:
            t0.k r0 = r8.f5451f
            r0.getClass()
            java.lang.String r10 = r10.f154d
            java.lang.String r0 = "className"
            f1.g.e(r10, r0)
            java.lang.String r0 = t0.o.f5487a
            java.lang.Class r0 = java.lang.Class.forName(r10)     // Catch:{ Exception -> 0x0100 }
            r14 = 0
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r14)     // Catch:{ Exception -> 0x0100 }
            java.lang.Object r0 = r0.newInstance(r14)     // Catch:{ Exception -> 0x0100 }
            java.lang.String r14 = "null cannot be cast to non-null type androidx.work.InputMerger"
            f1.g.c(r0, r14)     // Catch:{ Exception -> 0x0100 }
            androidx.work.OverwritingInputMerger r0 = (androidx.work.OverwritingInputMerger) r0     // Catch:{ Exception -> 0x0100 }
            goto L_0x0111
        L_0x0100:
            r0 = move-exception
            t0.x r14 = t0.x.e()
            java.lang.String r15 = "Trouble instantiating "
            java.lang.String r15 = r15.concat(r10)
            java.lang.String r4 = t0.o.f5487a
            r14.d(r4, r15, r0)
            r0 = 0
        L_0x0111:
            if (r0 != 0) goto L_0x0129
            java.lang.String r0 = u0.C0426I.f5707a
            t0.x r1 = t0.x.e()
            java.lang.String r2 = "Could not create Input Merger "
            java.lang.String r2 = r2.concat(r10)
            r1.c(r0, r2)
            u0.x r7 = new u0.x
            r7.<init>()
            goto L_0x02b6
        L_0x0129:
            java.util.List r0 = android.support.v4.media.session.b.s(r3)
            C0.q r3 = r1.f5702i
            r3.getClass()
            java.lang.String r4 = "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)"
            g0.r r4 = g0.r.b(r5, r4)
            r4.c(r5, r13)
            androidx.work.impl.WorkDatabase r3 = r3.f175a
            r3.b()
            android.database.Cursor r3 = a.C0073a.v(r3, r4)
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x0160 }
            int r14 = r3.getCount()     // Catch:{ all -> 0x0160 }
            r10.<init>(r14)     // Catch:{ all -> 0x0160 }
        L_0x014d:
            boolean r14 = r3.moveToNext()     // Catch:{ all -> 0x0160 }
            if (r14 == 0) goto L_0x0163
            r14 = 0
            byte[] r15 = r3.getBlob(r14)     // Catch:{ all -> 0x0160 }
            t0.i r14 = t0.C0413i.a(r15)     // Catch:{ all -> 0x0160 }
            r10.add(r14)     // Catch:{ all -> 0x0160 }
            goto L_0x014d
        L_0x0160:
            r0 = move-exception
            goto L_0x02b7
        L_0x0163:
            r3.close()
            r4.release()
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0.size()
            int r14 = r10.size()
            int r14 = r14 + r4
            r3.<init>(r14)
            r3.addAll(r0)
            r3.addAll(r10)
            t0.C r0 = new t0.C
            r0.<init>()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L_0x018b:
            boolean r10 = r3.hasNext()
            if (r10 == 0) goto L_0x01a6
            java.lang.Object r10 = r3.next()
            t0.i r10 = (t0.C0413i) r10
            java.util.HashMap r10 = r10.f5478a
            java.util.Map r10 = java.util.Collections.unmodifiableMap(r10)
            java.lang.String r14 = "unmodifiableMap(values)"
            f1.g.d(r10, r14)
            r4.putAll(r10)
            goto L_0x018b
        L_0x01a6:
            r0.a(r4)
            t0.i r3 = new t0.i
            java.lang.Object r0 = r0.f5425a
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r3.<init>((java.util.LinkedHashMap) r0)
            K1.C0512d.H(r3)
        L_0x01b5:
            androidx.work.WorkerParameters r0 = new androidx.work.WorkerParameters
            java.util.UUID r4 = java.util.UUID.fromString(r13)
            D0.w r10 = new D0.w
            D0.v r10 = new D0.v
            B0.a r13 = r1.g
            C0.i r14 = r1.f5698d
            r10.<init>(r2, r13, r14)
            r0.<init>()
            r0.f4047a = r4
            r0.f4048b = r3
            java.util.HashSet r3 = new java.util.HashSet
            java.util.List r4 = r1.f5704k
            r3.<init>(r4)
            java.util.concurrent.ExecutorService r3 = r8.f5446a
            r0.f4049c = r3
            t1.d r3 = r8.f5447b
            r0.f4050d = r3
            r0.f4051e = r14
            t0.k r3 = r8.f5450e
            r0.f4052f = r3
            android.content.Context r4 = r1.f5696b     // Catch:{ all -> 0x029a }
            t0.w r0 = r3.a(r4, r12, r0)     // Catch:{ all -> 0x029a }
            r0.f5502d = r5
            W0.i r3 = r6.f1871d
            f1.g.b(r3)
            m1.s r4 = m1.C0538s.f6442d
            W0.g r3 = r3.e(r4)
            f1.g.b(r3)
            m1.S r3 = (m1.S) r3
            u0.F r4 = new u0.F
            r4.<init>(r0, r9, r11, r1)
            m1.a0 r3 = (m1.a0) r3
            r8 = 0
            r3.I(r8, r5, r4)
            u0.w r4 = new u0.w
            r4.<init>(r1, r5)
            java.lang.Object r2 = r2.n(r4)
            java.lang.String r4 = "workDatabase.runInTransa…e\n            }\n        )"
            f1.g.d(r2, r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x0222
            u0.z r7 = new u0.z
            r7.<init>()
            goto L_0x02b6
        L_0x0222:
            boolean r2 = r3.J()
            if (r2 == 0) goto L_0x022f
            u0.z r7 = new u0.z
            r7.<init>()
            goto L_0x02b6
        L_0x022f:
            java.lang.Object r2 = r14.g
            E0.a r2 = (E0.a) r2
            java.lang.String r3 = "workTaskExecutor.getMainThreadExecutor()"
            f1.g.d(r2, r3)
            m1.r r2 = m1.C0541v.g(r2)
            u0.G r3 = new u0.G     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            r4 = 0
            r3.<init>(r1, r0, r10, r4)     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            r6.g = r1     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            r6.getClass()     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            r6.f5687o = r5     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            java.lang.Object r0 = m1.C0541v.r(r2, r3, r6)     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            if (r0 != r7) goto L_0x0250
            goto L_0x02b6
        L_0x0250:
            t0.v r0 = (t0.v) r0     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            u0.y r7 = new u0.y     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            java.lang.String r2 = "result"
            f1.g.d(r0, r2)     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            r7.<init>(r0)     // Catch:{ CancellationException -> 0x0036, all -> 0x0033 }
            goto L_0x02b6
        L_0x025d:
            java.lang.String r2 = u0.C0426I.f5707a
            t0.x r3 = t0.x.e()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r1.f5705l
            java.lang.String r6 = " failed because it threw an exception/error"
            java.lang.String r4 = com.google.common.math.a.j(r4, r5, r6)
            r3.d(r2, r4, r0)
            t0.a r0 = r1.f5699e
            r0.getClass()
            u0.x r7 = new u0.x
            r7.<init>()
            goto L_0x02b6
        L_0x027e:
            java.lang.String r2 = u0.C0426I.f5707a
            t0.x r3 = t0.x.e()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = r1.f5705l
            java.lang.String r5 = " was cancelled"
            java.lang.String r1 = com.google.common.math.a.j(r4, r1, r5)
            int r3 = r3.f5505a
            r4 = 4
            if (r3 > r4) goto L_0x0299
            android.util.Log.i(r2, r1, r0)
        L_0x0299:
            throw r0
        L_0x029a:
            java.lang.String r0 = u0.C0426I.f5707a
            t0.x r1 = t0.x.e()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not create Worker "
            r2.<init>(r3)
            r2.append(r12)
            java.lang.String r2 = r2.toString()
            r1.c(r0, r2)
            u0.x r7 = new u0.x
            r7.<init>()
        L_0x02b6:
            return r7
        L_0x02b7:
            r3.close()
            r4.release()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.C0425H.a(u0.H, W0.d):java.lang.Object");
    }

    public final void b(int i2) {
        q qVar = this.f5702i;
        String str = this.f5697c;
        qVar.n(1, str);
        this.f5700f.getClass();
        qVar.l(str, System.currentTimeMillis());
        qVar.k(this.f5695a.f170v, str);
        qVar.j(str, -1);
        qVar.o(i2, str);
    }

    public final void c() {
        this.f5700f.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        q qVar = this.f5702i;
        String str = this.f5697c;
        qVar.l(str, currentTimeMillis);
        qVar.n(1, str);
        WorkDatabase workDatabase = qVar.f175a;
        workDatabase.b();
        h hVar = qVar.f183j;
        j a3 = hVar.a();
        a3.c(1, str);
        try {
            workDatabase.c();
            a3.b();
            workDatabase.o();
            workDatabase.k();
            hVar.f(a3);
            qVar.k(this.f5695a.f170v, str);
            workDatabase.b();
            h hVar2 = qVar.f180f;
            j a4 = hVar2.a();
            a4.c(1, str);
            try {
                workDatabase.c();
                a4.b();
                workDatabase.o();
                workDatabase.k();
                hVar2.f(a4);
                qVar.j(str, -1);
            } catch (Throwable th) {
                hVar2.f(a4);
                throw th;
            }
        } catch (Throwable th2) {
            hVar.f(a3);
            throw th2;
        }
    }

    public final void d(v vVar) {
        g.e(vVar, "result");
        String str = this.f5697c;
        ArrayList J2 = U0.g.J(str);
        while (true) {
            boolean z2 = !J2.isEmpty();
            q qVar = this.f5702i;
            if (z2) {
                String str2 = (String) U0.l.L(J2);
                if (qVar.g(str2) != 6) {
                    qVar.n(4, str2);
                }
                J2.addAll(this.f5703j.h(str2));
            } else {
                C0413i iVar = ((s) vVar).f5497a;
                g.d(iVar, "failure.outputData");
                qVar.k(this.f5695a.f170v, str);
                qVar.m(str, iVar);
                return;
            }
        }
    }
}
