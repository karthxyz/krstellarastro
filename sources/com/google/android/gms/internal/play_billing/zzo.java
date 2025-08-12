package com.google.android.gms.internal.play_billing;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

public class zzo implements zzcz {
    static final boolean zza = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    static final zzd zzb;
    public static final /* synthetic */ int zzf = 0;
    private static final Logger zzg;
    private static final Object zzh = new Object();
    volatile Object zzc;
    volatile zzh zzd;
    volatile zzm zze;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.google.android.gms.internal.play_billing.zzl} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.google.android.gms.internal.play_billing.zzj} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: com.google.android.gms.internal.play_billing.zzj} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: com.google.android.gms.internal.play_billing.zzj} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "zzc"
            java.lang.Class<com.google.android.gms.internal.play_billing.zzm> r1 = com.google.android.gms.internal.play_billing.zzm.class
            java.lang.String r2 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r3 = "false"
            java.lang.String r2 = java.lang.System.getProperty(r2, r3)
            boolean r2 = java.lang.Boolean.parseBoolean(r2)
            zza = r2
            java.lang.Class<com.google.android.gms.internal.play_billing.zzo> r2 = com.google.android.gms.internal.play_billing.zzo.class
            java.lang.String r3 = r2.getName()
            java.util.logging.Logger r3 = java.util.logging.Logger.getLogger(r3)
            zzg = r3
            com.google.android.gms.internal.play_billing.zzj r3 = new com.google.android.gms.internal.play_billing.zzj     // Catch:{ all -> 0x0047 }
            java.lang.Class<java.lang.Thread> r4 = java.lang.Thread.class
            java.lang.String r5 = "zzb"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r4, r5)     // Catch:{ all -> 0x0047 }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r1, r0)     // Catch:{ all -> 0x0047 }
            java.lang.String r4 = "zze"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r1, r4)     // Catch:{ all -> 0x0047 }
            java.lang.Class<com.google.android.gms.internal.play_billing.zzh> r1 = com.google.android.gms.internal.play_billing.zzh.class
            java.lang.String r4 = "zzd"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r1, r4)     // Catch:{ all -> 0x0047 }
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r1, r0)     // Catch:{ all -> 0x0047 }
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0047 }
            r0 = 0
        L_0x0045:
            r9 = r0
            goto L_0x004e
        L_0x0047:
            r0 = move-exception
            com.google.android.gms.internal.play_billing.zzl r3 = new com.google.android.gms.internal.play_billing.zzl
            r3.<init>()
            goto L_0x0045
        L_0x004e:
            zzb = r3
            if (r9 == 0) goto L_0x005f
            java.util.logging.Logger r4 = zzg
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE
            java.lang.String r7 = "<clinit>"
            java.lang.String r8 = "SafeAtomicHelper is broken!"
            java.lang.String r6 = "com.android.billingclient.util.concurrent.AbstractResolvableFuture"
            r4.logp(r5, r6, r7, r8, r9)
        L_0x005f:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            zzh = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzo.<clinit>():void");
    }

    public static void zzc(zzo zzo) {
        zzm zzm;
        zzd zzd2;
        zzh zzh2;
        do {
            zzm = zzo.zze;
            zzd2 = zzb;
        } while (!zzd2.zze(zzo, zzm, zzm.zza));
        while (zzm != null) {
            Thread thread = zzm.zzb;
            if (thread != null) {
                zzm.zzb = null;
                LockSupport.unpark(thread);
            }
            zzm = zzm.zzc;
        }
        do {
            zzh2 = zzo.zzd;
        } while (!zzd2.zzc(zzo, zzh2, zzh.zza));
        zzh zzh3 = null;
        while (zzh2 != null) {
            zzh zzh4 = zzh2.zzd;
            zzh2.zzd = zzh3;
            zzh3 = zzh2;
            zzh2 = zzh4;
        }
        while (zzh3 != null) {
            Runnable runnable = zzh3.zzb;
            zzh zzh5 = zzh3.zzd;
            if (!(runnable instanceof zzk)) {
                zzf(runnable, zzh3.zzc);
                zzh3 = zzh5;
            } else {
                zzo zzo2 = ((zzk) runnable).zza;
                throw null;
            }
        }
    }

    private final void zze(StringBuilder sb) {
        Object obj;
        String str = "]";
        boolean z2 = false;
        while (true) {
            try {
                obj = get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append(str);
                return;
            } catch (CancellationException unused2) {
                str = "CANCELLED";
                sb.append(str);
                return;
            } catch (RuntimeException e3) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e3.getClass());
                str = " thrown from get()]";
                sb.append(str);
                return;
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
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append(str);
    }

    private static void zzf(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Logger logger = zzg;
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            logger.logp(level, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + valueOf + " with executor " + valueOf2, e2);
        }
    }

    private final void zzg(zzm zzm) {
        zzm.zzb = null;
        while (true) {
            zzm zzm2 = this.zze;
            if (zzm2 != zzm.zza) {
                zzm zzm3 = null;
                while (zzm2 != null) {
                    zzm zzm4 = zzm2.zzc;
                    if (zzm2.zzb != null) {
                        zzm3 = zzm2;
                    } else if (zzm3 != null) {
                        zzm3.zzc = zzm4;
                        if (zzm3.zzb == null) {
                        }
                    } else if (!zzb.zze(this, zzm2, zzm4)) {
                    }
                    zzm2 = zzm4;
                }
                return;
            }
            return;
        }
    }

    private static final Object zzh(Object obj) {
        if (obj instanceof zze) {
            Throwable th = ((zze) obj).zzc;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        } else if (obj instanceof zzg) {
            throw new ExecutionException(((zzg) obj).zza);
        } else if (obj == zzh) {
            return null;
        } else {
            return obj;
        }
    }

    public final boolean cancel(boolean z2) {
        Object obj = this.zzc;
        if ((obj instanceof zzk) || (obj == null)) {
            zze zze2 = zza ? new zze(z2, new CancellationException("Future.cancel() was called.")) : z2 ? zze.zza : zze.zzb;
            while (!zzb.zzd(this, obj, zze2)) {
                obj = this.zzc;
                if (!(obj instanceof zzk)) {
                }
            }
            zzc(this);
            if (!(obj instanceof zzk)) {
                return true;
            }
            zzcz zzcz = ((zzk) obj).zzb;
            throw null;
        }
        return false;
    }

    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.zzc;
            if ((obj2 != null) && (!(obj2 instanceof zzk))) {
                return zzh(obj2);
            }
            zzm zzm = this.zze;
            zzm zzm2 = zzm.zza;
            if (zzm != zzm2) {
                zzm zzm3 = new zzm();
                do {
                    zzd zzd2 = zzb;
                    zzd2.zza(zzm3, zzm);
                    if (zzd2.zze(this, zzm, zzm3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.zzc;
                            } else {
                                zzg(zzm3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof zzk))));
                        return zzh(obj);
                    }
                    zzm = this.zze;
                } while (zzm != zzm2);
            }
            return zzh(this.zzc);
        }
        throw new InterruptedException();
    }

    public final boolean isCancelled() {
        return this.zzc instanceof zze;
    }

    public final boolean isDone() {
        Object obj = this.zzc;
        return (obj != null) & (!(obj instanceof zzk));
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.zzc instanceof zze) {
            str2 = "CANCELLED";
        } else {
            if (!isDone()) {
                try {
                    str = zza();
                } catch (RuntimeException e2) {
                    str = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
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
            zze(sb);
            sb.append("]");
            return sb.toString();
        }
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }

    public String zza() {
        Object obj = this.zzc;
        if (obj instanceof zzk) {
            zzcz zzcz = ((zzk) obj).zzb;
            return "setFuture=[null]";
        } else if (!(this instanceof ScheduledFuture)) {
            return null;
        } else {
            long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
            return "remaining delay=[" + delay + " ms]";
        }
    }

    public final void zzb(Runnable runnable, Executor executor) {
        executor.getClass();
        zzh zzh2 = this.zzd;
        zzh zzh3 = zzh.zza;
        if (zzh2 != zzh3) {
            zzh zzh4 = new zzh(runnable, executor);
            do {
                zzh4.zzd = zzh2;
                if (!zzb.zzc(this, zzh2, zzh4)) {
                    zzh2 = this.zzd;
                } else {
                    return;
                }
            } while (zzh2 != zzh3);
        }
        zzf(runnable, executor);
    }

    public boolean zzd(Object obj) {
        if (obj == null) {
            obj = zzh;
        }
        if (!zzb.zzd(this, (Object) null, obj)) {
            return false;
        }
        zzc(this);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0157  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object get(long r19, java.util.concurrent.TimeUnit r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r3 = r21
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L_0x0163
            java.lang.Object r6 = r0.zzc
            r8 = 1
            if (r6 == 0) goto L_0x0017
            r9 = r8
            goto L_0x0018
        L_0x0017:
            r9 = 0
        L_0x0018:
            boolean r10 = r6 instanceof com.google.android.gms.internal.play_billing.zzk
            r10 = r10 ^ r8
            r9 = r9 & r10
            if (r9 == 0) goto L_0x0023
            java.lang.Object r1 = zzh(r6)
            return r1
        L_0x0023:
            r9 = 0
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto L_0x002f
            long r11 = java.lang.System.nanoTime()
            long r11 = r11 + r4
            goto L_0x0030
        L_0x002f:
            r11 = r9
        L_0x0030:
            r13 = 1000(0x3e8, double:4.94E-321)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 < 0) goto L_0x008b
            com.google.android.gms.internal.play_billing.zzm r6 = r0.zze
            com.google.android.gms.internal.play_billing.zzm r15 = com.google.android.gms.internal.play_billing.zzm.zza
            if (r6 == r15) goto L_0x0084
            com.google.android.gms.internal.play_billing.zzm r7 = new com.google.android.gms.internal.play_billing.zzm
            r7.<init>()
        L_0x0041:
            com.google.android.gms.internal.play_billing.zzd r9 = zzb
            r9.zza(r7, r6)
            boolean r6 = r9.zze(r0, r6, r7)
            if (r6 == 0) goto L_0x0080
        L_0x004c:
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x0077
            java.lang.Object r4 = r0.zzc
            if (r4 == 0) goto L_0x005b
            r5 = r8
            goto L_0x005c
        L_0x005b:
            r5 = 0
        L_0x005c:
            boolean r6 = r4 instanceof com.google.android.gms.internal.play_billing.zzk
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L_0x0067
            java.lang.Object r1 = zzh(r4)
            return r1
        L_0x0067:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L_0x004c
            r0.zzg(r7)
        L_0x0074:
            r6 = 0
            goto L_0x008c
        L_0x0077:
            r0.zzg(r7)
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x0080:
            com.google.android.gms.internal.play_billing.zzm r6 = r0.zze
            if (r6 != r15) goto L_0x0041
        L_0x0084:
            java.lang.Object r1 = r0.zzc
            java.lang.Object r1 = zzh(r1)
            return r1
        L_0x008b:
            r6 = r9
        L_0x008c:
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L_0x00b5
            java.lang.Object r4 = r0.zzc
            if (r4 == 0) goto L_0x0096
            r5 = r8
            goto L_0x0097
        L_0x0096:
            r5 = 0
        L_0x0097:
            boolean r6 = r4 instanceof com.google.android.gms.internal.play_billing.zzk
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L_0x00a2
            java.lang.Object r1 = zzh(r4)
            return r1
        L_0x00a2:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x00af
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto L_0x0074
        L_0x00af:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x00b5:
            java.lang.String r6 = r18.toString()
            java.lang.String r7 = r21.toString()
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r9)
            java.lang.String r10 = r21.toString()
            java.lang.String r9 = r10.toLowerCase(r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Waited "
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r1 = " "
            r10.append(r1)
            r10.append(r9)
            java.lang.String r2 = r10.toString()
            long r9 = r4 + r13
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L_0x0145
            java.lang.String r9 = " (plus "
            java.lang.String r2 = r2.concat(r9)
            long r4 = -r4
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r9 = r3.convert(r4, r9)
            long r16 = r3.toNanos(r9)
            long r4 = r4 - r16
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto L_0x0106
            int r11 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r11 <= 0) goto L_0x0105
            goto L_0x0106
        L_0x0105:
            r8 = 0
        L_0x0106:
            if (r3 <= 0) goto L_0x0129
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r9)
            r3.append(r1)
            r3.append(r7)
            java.lang.String r2 = r3.toString()
            if (r8 == 0) goto L_0x0125
            java.lang.String r3 = ","
            java.lang.String r2 = r2.concat(r3)
        L_0x0125:
            java.lang.String r2 = r2.concat(r1)
        L_0x0129:
            if (r8 == 0) goto L_0x013f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = " nanoseconds "
            r1.append(r2)
            java.lang.String r2 = r1.toString()
        L_0x013f:
            java.lang.String r1 = "delay)"
            java.lang.String r2 = r2.concat(r1)
        L_0x0145:
            boolean r1 = r18.isDone()
            if (r1 == 0) goto L_0x0157
            java.lang.String r1 = " but future completed as timeout expired"
            java.lang.String r1 = r2.concat(r1)
            java.util.concurrent.TimeoutException r2 = new java.util.concurrent.TimeoutException
            r2.<init>(r1)
            throw r2
        L_0x0157:
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " for "
            java.lang.String r2 = com.google.common.math.a.h(r2, r3, r6)
            r1.<init>(r2)
            throw r1
        L_0x0163:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzo.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
