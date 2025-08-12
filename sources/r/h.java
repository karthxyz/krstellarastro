package r;

import C0.f;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class h implements ListenableFuture {
    public static final boolean g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: i  reason: collision with root package name */
    public static final Logger f5329i;

    /* renamed from: j  reason: collision with root package name */
    public static final f f5330j;

    /* renamed from: o  reason: collision with root package name */
    public static final Object f5331o = new Object();

    /* renamed from: c  reason: collision with root package name */
    public volatile Object f5332c;

    /* renamed from: d  reason: collision with root package name */
    public volatile d f5333d;

    /* renamed from: f  reason: collision with root package name */
    public volatile g f5334f;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: r.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: r.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: r.e} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<r.g> r0 = r.g.class
            java.lang.String r1 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r2 = "false"
            java.lang.String r1 = java.lang.System.getProperty(r1, r2)
            boolean r1 = java.lang.Boolean.parseBoolean(r1)
            g = r1
            java.lang.Class<r.h> r1 = r.h.class
            java.lang.String r2 = r1.getName()
            java.util.logging.Logger r2 = java.util.logging.Logger.getLogger(r2)
            f5329i = r2
            r.e r2 = new r.e     // Catch:{ all -> 0x0048 }
            java.lang.Class<java.lang.Thread> r3 = java.lang.Thread.class
            java.lang.String r4 = "a"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r3, r4)     // Catch:{ all -> 0x0048 }
            java.lang.String r3 = "b"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.String r3 = "f"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.Class<r.d> r0 = r.d.class
            java.lang.String r3 = "d"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r3 = "c"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0048 }
            r0 = 0
            goto L_0x004e
        L_0x0048:
            r0 = move-exception
            r.f r2 = new r.f
            r2.<init>()
        L_0x004e:
            f5330j = r2
            if (r0 == 0) goto L_0x005b
            java.util.logging.Logger r1 = f5329i
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "SafeAtomicHelper is broken!"
            r1.log(r2, r3, r0)
        L_0x005b:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            f5331o = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r.h.<clinit>():void");
    }

    public static void b(h hVar) {
        g gVar;
        d dVar;
        d dVar2;
        d dVar3;
        do {
            gVar = hVar.f5334f;
        } while (!f5330j.j(hVar, gVar, g.f5326c));
        while (true) {
            dVar = null;
            if (gVar == null) {
                break;
            }
            Thread thread = gVar.f5327a;
            if (thread != null) {
                gVar.f5327a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f5328b;
        }
        do {
            dVar2 = hVar.f5333d;
        } while (!f5330j.h(hVar, dVar2, d.f5318d));
        while (true) {
            dVar3 = dVar;
            dVar = dVar2;
            if (dVar == null) {
                break;
            }
            dVar2 = dVar.f5321c;
            dVar.f5321c = dVar3;
        }
        while (dVar3 != null) {
            d dVar4 = dVar3.f5321c;
            c(dVar3.f5319a, dVar3.f5320b);
            dVar3 = dVar4;
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Level level = Level.SEVERE;
            f5329i.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, e2);
        }
    }

    public static Object d(Object obj) {
        if (obj instanceof C0389a) {
            Throwable th = ((C0389a) obj).f5315a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        } else if (obj instanceof C0391c) {
            throw new ExecutionException(((C0391c) obj).f5317a);
        } else if (obj == f5331o) {
            return null;
        } else {
            return obj;
        }
    }

    public static Object e(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        String str;
        String str2 = "]";
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == this) {
                str = "this future";
            } else {
                str = String.valueOf(e2);
            }
            sb.append(str);
            sb.append(str2);
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append(str2);
        } catch (CancellationException unused) {
            str2 = "CANCELLED";
            sb.append(str2);
        } catch (RuntimeException e4) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e4.getClass());
            str2 = " thrown from get()]";
            sb.append(str2);
        }
    }

    public final void addListener(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        d dVar = this.f5333d;
        d dVar2 = d.f5318d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f5321c = dVar;
                if (!f5330j.h(this, dVar, dVar3)) {
                    dVar = this.f5333d;
                } else {
                    return;
                }
            } while (dVar != dVar2);
        }
        c(runnable, executor);
    }

    public final boolean cancel(boolean z2) {
        boolean z3;
        C0389a aVar;
        Object obj = this.f5332c;
        if (obj == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (g) {
                aVar = new C0389a(z2, new CancellationException("Future.cancel() was called."));
            } else if (z2) {
                aVar = C0389a.f5313b;
            } else {
                aVar = C0389a.f5314c;
            }
            if (f5330j.i(this, obj, aVar)) {
                b(this);
                return true;
            }
        }
        return false;
    }

    public String f() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void g(g gVar) {
        gVar.f5327a = null;
        while (true) {
            g gVar2 = this.f5334f;
            if (gVar2 != g.f5326c) {
                g gVar3 = null;
                while (gVar2 != null) {
                    g gVar4 = gVar2.f5328b;
                    if (gVar2.f5327a != null) {
                        gVar3 = gVar2;
                    } else if (gVar3 != null) {
                        gVar3.f5328b = gVar4;
                        if (gVar3.f5327a == null) {
                        }
                    } else if (!f5330j.j(this, gVar2, gVar4)) {
                    }
                    gVar2 = gVar4;
                }
                return;
            }
            return;
        }
    }

    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5332c;
            if ((obj2 != null) && true) {
                return d(obj2);
            }
            g gVar = this.f5334f;
            g gVar2 = g.f5326c;
            if (gVar != gVar2) {
                g gVar3 = new g();
                do {
                    f fVar = f5330j;
                    fVar.x(gVar3, gVar);
                    if (fVar.j(this, gVar, gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5332c;
                            } else {
                                g(gVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & true));
                        return d(obj);
                    }
                    gVar = this.f5334f;
                } while (gVar != gVar2);
            }
            return d(this.f5332c);
        }
        throw new InterruptedException();
    }

    public boolean h(Throwable th) {
        if (!f5330j.i(this, (Object) null, new C0391c(th))) {
            return false;
        }
        b(this);
        return true;
    }

    public final boolean isCancelled() {
        return this.f5332c instanceof C0389a;
    }

    public final boolean isDone() {
        boolean z2;
        if (this.f5332c != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        return z2 & true;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f5332c instanceof C0389a) {
            str2 = "CANCELLED";
        } else {
            if (!isDone()) {
                try {
                    str = f();
                } catch (RuntimeException e2) {
                    str = "Exception thrown from implementation: " + e2.getClass();
                }
                if (str != null && !str.isEmpty()) {
                    sb.append("PENDING, info=[");
                    sb.append(str);
                    sb.append("]");
                    sb.append("]");
                    return sb.toString();
                } else if (!isDone()) {
                    str2 = "PENDING";
                }
            }
            a(sb);
            sb.append("]");
            return sb.toString();
        }
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0152  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L_0x015e
            java.lang.Object r6 = r0.f5332c
            r8 = 1
            if (r6 == 0) goto L_0x0017
            r9 = r8
            goto L_0x0018
        L_0x0017:
            r9 = 0
        L_0x0018:
            r9 = r9 & r8
            if (r9 == 0) goto L_0x0020
            java.lang.Object r1 = d(r6)
            return r1
        L_0x0020:
            r9 = 0
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto L_0x002c
            long r11 = java.lang.System.nanoTime()
            long r11 = r11 + r4
            goto L_0x002d
        L_0x002c:
            r11 = r9
        L_0x002d:
            r13 = 1000(0x3e8, double:4.94E-321)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 < 0) goto L_0x0085
            r.g r6 = r0.f5334f
            r.g r15 = r.g.f5326c
            if (r6 == r15) goto L_0x007e
            r.g r7 = new r.g
            r7.<init>()
        L_0x003e:
            C0.f r9 = f5330j
            r9.x(r7, r6)
            boolean r6 = r9.j(r0, r6, r7)
            if (r6 == 0) goto L_0x007a
        L_0x0049:
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x0071
            java.lang.Object r4 = r0.f5332c
            if (r4 == 0) goto L_0x0058
            r5 = r8
            goto L_0x0059
        L_0x0058:
            r5 = 0
        L_0x0059:
            r5 = r5 & r8
            if (r5 == 0) goto L_0x0061
            java.lang.Object r1 = d(r4)
            return r1
        L_0x0061:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L_0x0049
            r0.g(r7)
        L_0x006e:
            r6 = 0
            goto L_0x0086
        L_0x0071:
            r0.g(r7)
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x007a:
            r.g r6 = r0.f5334f
            if (r6 != r15) goto L_0x003e
        L_0x007e:
            java.lang.Object r1 = r0.f5332c
            java.lang.Object r1 = d(r1)
            return r1
        L_0x0085:
            r6 = r9
        L_0x0086:
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L_0x00ac
            java.lang.Object r4 = r0.f5332c
            if (r4 == 0) goto L_0x0090
            r5 = r8
            goto L_0x0091
        L_0x0090:
            r5 = 0
        L_0x0091:
            r5 = r5 & r8
            if (r5 == 0) goto L_0x0099
            java.lang.Object r1 = d(r4)
            return r1
        L_0x0099:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x00a6
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto L_0x006e
        L_0x00a6:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x00ac:
            java.lang.String r6 = r19.toString()
            java.lang.String r7 = r22.toString()
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Waited "
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r1 = " "
            r10.append(r1)
            java.lang.String r2 = r22.toString()
            java.lang.String r2 = r2.toLowerCase(r9)
            r10.append(r2)
            java.lang.String r2 = r10.toString()
            long r9 = r4 + r13
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L_0x0140
            java.lang.String r9 = " (plus "
            java.lang.String r2 = com.google.common.math.a.g(r2, r9)
            long r4 = -r4
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r9 = r3.convert(r4, r9)
            long r17 = r3.toNanos(r9)
            long r4 = r4 - r17
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto L_0x00ff
            int r11 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r11 <= 0) goto L_0x00fc
            goto L_0x00ff
        L_0x00fc:
            r16 = 0
            goto L_0x0101
        L_0x00ff:
            r16 = r8
        L_0x0101:
            if (r3 <= 0) goto L_0x0124
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r9)
            r3.append(r1)
            r3.append(r7)
            java.lang.String r2 = r3.toString()
            if (r16 == 0) goto L_0x0120
            java.lang.String r3 = ","
            java.lang.String r2 = com.google.common.math.a.g(r2, r3)
        L_0x0120:
            java.lang.String r2 = com.google.common.math.a.g(r2, r1)
        L_0x0124:
            if (r16 == 0) goto L_0x013a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = " nanoseconds "
            r1.append(r2)
            java.lang.String r2 = r1.toString()
        L_0x013a:
            java.lang.String r1 = "delay)"
            java.lang.String r2 = com.google.common.math.a.g(r2, r1)
        L_0x0140:
            boolean r1 = r19.isDone()
            if (r1 == 0) goto L_0x0152
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " but future completed as timeout expired"
            java.lang.String r2 = com.google.common.math.a.g(r2, r3)
            r1.<init>(r2)
            throw r1
        L_0x0152:
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " for "
            java.lang.String r2 = com.google.common.math.a.h(r2, r3, r6)
            r1.<init>(r2)
            throw r1
        L_0x015e:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r.h.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
