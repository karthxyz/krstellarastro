package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class zzcj<V> extends zzck<V> {

    final class zza {
        static final zza zza;
        static final zza zzb;
        final boolean zzc;
        final Throwable zzd;

        static {
            if (zzck.zzc) {
                zzb = null;
                zza = null;
                return;
            }
            zzb = new zza(false, (Throwable) null);
            zza = new zza(true, (Throwable) null);
        }

        public zza(boolean z2, Throwable th) {
            this.zzc = z2;
            this.zzd = th;
        }
    }

    final class zzb<V> implements Runnable {
        final zzcj<V> zza;
        final zzcz<? extends V> zzb;

        public zzb(zzcj zzcj, zzcz zzcz) {
            this.zza = zzcj;
            this.zzb = zzcz;
        }

        public final void run() {
            if (this.zza.valueField == this) {
                if (zzck.zzq(this.zza, this, zzcj.zzr(this.zzb))) {
                    zzcj.zzu(this.zza, false);
                }
            }
        }
    }

    final class zzc {
        static final zzc zza = new zzc(new Throwable("Failure occurred while trying to finish a future.") {
            public final Throwable fillInStackTrace() {
                return this;
            }
        });
        static final zzc zzb = new zzc(new Throwable("Failure.exception is unexpectedly null.") {
            public final Throwable fillInStackTrace() {
                return this;
            }
        });
        final Throwable zzc;

        public zzc(Throwable th) {
            th.getClass();
            this.zzc = th;
        }
    }

    final class zzd {
        static final zzd zza = new zzd();
        zzd next;
        final Runnable zzb;
        final Executor zzc;

        public zzd() {
            this.zzb = null;
            this.zzc = null;
        }

        public zzd(Runnable runnable, Executor executor) {
            this.zzb = runnable;
            this.zzc = executor;
        }
    }

    interface zze<V> extends zzcz<V> {
    }

    public static Object zzc(Object obj) {
        if (obj instanceof zza) {
            Throwable th = ((zza) obj).zzd;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        } else if (obj instanceof zzc) {
            Throwable th2 = ((zzc) obj).zzc;
            if (th2 == null) {
                zzck.zzb.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                throw new ExecutionException(zzc.zzb.zzc);
            }
            throw new ExecutionException(th2);
        } else if (obj == zzck.zza) {
            return null;
        } else {
            return obj;
        }
    }

    public static boolean zzh(Object obj) {
        return !(obj instanceof zzb);
    }

    /* access modifiers changed from: private */
    public static Object zzr(zzcz zzcz) {
        Throwable zze2;
        if (zzcz instanceof zze) {
            Object obj = ((zzcj) zzcz).valueField;
            if (obj instanceof zza) {
                zza zza2 = (zza) obj;
                if (zza2.zzc) {
                    Throwable th = zza2.zzd;
                    obj = th != null ? new zza(false, th) : zza.zzb;
                }
            }
            Objects.requireNonNull(obj);
            return obj;
        } else if ((zzcz instanceof zzdf) && (zze2 = ((zzdf) zzcz).zze()) != null) {
            return new zzc(zze2);
        } else {
            boolean isCancelled = zzcz.isCancelled();
            if ((!zzck.zzc) && isCancelled) {
                zza zza3 = zza.zzb;
                Objects.requireNonNull(zza3);
                return zza3;
            }
            try {
                Object zzs = zzs(zzcz);
                return isCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zzcz)))) : zzs == null ? zzck.zza : zzs;
            } catch (ExecutionException e2) {
                return isCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zzcz)), e2)) : new zzc(e2.getCause());
            } catch (CancellationException e3) {
                return !isCancelled ? new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(zzcz)), e3)) : new zza(false, e3);
            } catch (Exception e4) {
                e = e4;
                return new zzc(e);
            } catch (Error e5) {
                e = e5;
                return new zzc(e);
            }
        }
    }

    private static Object zzs(Future future) {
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

    private final void zzt(StringBuilder sb) {
        String hexString;
        String str = "]";
        try {
            Object zzs = zzs(this);
            sb.append("SUCCESS, result=[");
            if (zzs == null) {
                hexString = "null";
            } else if (zzs == this) {
                hexString = "this future";
            } else {
                sb.append(zzs.getClass().getName());
                sb.append("@");
                hexString = Integer.toHexString(System.identityHashCode(zzs));
            }
            sb.append(hexString);
            sb.append(str);
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append(str);
        } catch (CancellationException unused) {
            str = "CANCELLED";
            sb.append(str);
        } catch (Exception e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            str = " thrown from get()]";
            sb.append(str);
        }
    }

    /* access modifiers changed from: private */
    public static void zzu(zzcj<V> zzcj, boolean z2) {
        zzd zzd2 = null;
        while (true) {
            zzcj.zzo();
            zzcj.zzg();
            zzd zzd3 = zzd2;
            zzd zzk = zzcj.zzk(zzd.zza);
            zzd zzd4 = zzd3;
            while (zzk != null) {
                zzd zzd5 = zzk.next;
                zzk.next = zzd4;
                zzd4 = zzk;
                zzk = zzd5;
            }
            while (zzd4 != null) {
                Runnable runnable = zzd4.zzb;
                zzd zzd6 = zzd4.next;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof zzb) {
                    zzb zzb2 = (zzb) runnable2;
                    zzcj = zzb2.zza;
                    if (zzcj.valueField == zzb2 && zzck.zzq(zzcj, zzb2, zzr(zzb2.zzb))) {
                        zzd2 = zzd6;
                    }
                } else {
                    Executor executor = zzd4.zzc;
                    Objects.requireNonNull(executor);
                    zzv(runnable2, executor);
                }
                zzd4 = zzd6;
            }
            return;
        }
    }

    private static void zzv(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            Logger zza2 = zzck.zzb.zza();
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            zza2.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + valueOf + " with executor " + valueOf2, e2);
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.util.concurrent.Future, com.google.android.gms.internal.play_billing.zzcz<? extends V>] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.valueField
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.zzcj.zzb
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x000a
            r4 = r3
            goto L_0x000b
        L_0x000a:
            r4 = r2
        L_0x000b:
            r1 = r1 | r4
            if (r1 == 0) goto L_0x0060
            boolean r1 = com.google.android.gms.internal.play_billing.zzck.zzc
            if (r1 == 0) goto L_0x001f
            com.google.android.gms.internal.play_billing.zzcj$zza r1 = new com.google.android.gms.internal.play_billing.zzcj$zza
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r1.<init>(r8, r4)
            goto L_0x0029
        L_0x001f:
            if (r8 == 0) goto L_0x0024
            com.google.android.gms.internal.play_billing.zzcj$zza r1 = com.google.android.gms.internal.play_billing.zzcj.zza.zza
            goto L_0x0026
        L_0x0024:
            com.google.android.gms.internal.play_billing.zzcj$zza r1 = com.google.android.gms.internal.play_billing.zzcj.zza.zzb
        L_0x0026:
            java.util.Objects.requireNonNull(r1)
        L_0x0029:
            r4 = r7
            r5 = r2
        L_0x002b:
            boolean r6 = com.google.android.gms.internal.play_billing.zzck.zzq(r4, r0, r1)
            if (r6 == 0) goto L_0x0057
            zzu(r4, r8)
            boolean r4 = r0 instanceof com.google.android.gms.internal.play_billing.zzcj.zzb
            if (r4 == 0) goto L_0x0051
            com.google.android.gms.internal.play_billing.zzcj$zzb r0 = (com.google.android.gms.internal.play_billing.zzcj.zzb) r0
            com.google.android.gms.internal.play_billing.zzcz<? extends V> r0 = r0.zzb
            boolean r4 = r0 instanceof com.google.android.gms.internal.play_billing.zzcj.zze
            if (r4 == 0) goto L_0x0053
            r4 = r0
            com.google.android.gms.internal.play_billing.zzcj r4 = (com.google.android.gms.internal.play_billing.zzcj) r4
            java.lang.Object r0 = r4.valueField
            if (r0 != 0) goto L_0x0049
            r5 = r3
            goto L_0x004a
        L_0x0049:
            r5 = r2
        L_0x004a:
            boolean r6 = r0 instanceof com.google.android.gms.internal.play_billing.zzcj.zzb
            r5 = r5 | r6
            if (r5 == 0) goto L_0x0051
            r5 = r3
            goto L_0x002b
        L_0x0051:
            r2 = r3
            goto L_0x0060
        L_0x0053:
            r0.cancel(r8)
            goto L_0x0051
        L_0x0057:
            java.lang.Object r0 = r4.valueField
            boolean r6 = zzh(r0)
            if (r6 == 0) goto L_0x002b
            r2 = r5
        L_0x0060:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzcj.cancel(boolean):boolean");
    }

    public final Object get() {
        return zzl();
    }

    public final boolean isCancelled() {
        return this.valueField instanceof zza;
    }

    public final boolean isDone() {
        Object obj = this.valueField;
        return (obj != null) & zzh(obj);
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L_0x0021
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
        L_0x001d:
            r0.append(r1)
            goto L_0x002a
        L_0x0021:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            goto L_0x001d
        L_0x002a:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            java.lang.Object r1 = r6.valueField
            boolean r1 = r1 instanceof com.google.android.gms.internal.play_billing.zzcj.zza
            java.lang.String r2 = "]"
            if (r1 == 0) goto L_0x004e
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto L_0x00ca
        L_0x004e:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L_0x0059
        L_0x0054:
            r6.zzt(r0)
            goto L_0x00ca
        L_0x0059:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.valueField
            boolean r4 = r3 instanceof com.google.android.gms.internal.play_billing.zzcj.zzb
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L_0x0092
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            com.google.android.gms.internal.play_billing.zzcj$zzb r3 = (com.google.android.gms.internal.play_billing.zzcj.zzb) r3
            com.google.android.gms.internal.play_billing.zzcz<? extends V> r3 = r3.zzb
            if (r3 != r6) goto L_0x007d
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch:{ all -> 0x007b }
            goto L_0x008e
        L_0x007b:
            r3 = move-exception
            goto L_0x0081
        L_0x007d:
            r0.append(r3)     // Catch:{ all -> 0x007b }
            goto L_0x008e
        L_0x0081:
            com.google.android.gms.internal.play_billing.zzda.zza(r3)
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L_0x008e:
            r0.append(r2)
            goto L_0x00bc
        L_0x0092:
            java.lang.String r3 = r6.zzd()     // Catch:{ all -> 0x00a1 }
            r4 = 0
            if (r3 == 0) goto L_0x009f
            boolean r5 = r3.isEmpty()     // Catch:{ all -> 0x00a1 }
            if (r5 == 0) goto L_0x00b1
        L_0x009f:
            r3 = r4
            goto L_0x00b1
        L_0x00a1:
            r3 = move-exception
            com.google.android.gms.internal.play_billing.zzda.zza(r3)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r5.concat(r3)
        L_0x00b1:
            if (r3 == 0) goto L_0x00bc
            java.lang.String r4 = ", info=["
            r0.append(r4)
            r0.append(r3)
            goto L_0x008e
        L_0x00bc:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto L_0x00ca
            int r3 = r0.length()
            r0.delete(r1, r3)
            goto L_0x0054
        L_0x00ca:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzcj.toString():java.lang.String");
    }

    public final void zzb(Runnable runnable, Executor executor) {
        zzd zzd2;
        zzbg.zzc(executor, "Executor was null.");
        if (isDone() || (zzd2 = this.listenersField) == zzd.zza) {
            zzv(runnable, executor);
        }
        zzd zzd3 = new zzd(runnable, executor);
        do {
            zzd3.next = zzd2;
            if (!zzp(zzd2, zzd3)) {
                zzd2 = this.listenersField;
            } else {
                return;
            }
        } while (zzd2 != zzd.zza);
        zzv(runnable, executor);
    }

    public String zzd() {
        throw null;
    }

    public final Throwable zze() {
        if (!(this instanceof zze)) {
            return null;
        }
        Object obj = this.valueField;
        if (obj instanceof zzc) {
            return ((zzc) obj).zzc;
        }
        return null;
    }

    public void zzg() {
    }

    public final boolean zzi(Throwable th) {
        if (!zzck.zzq(this, (Object) null, new zzc(th))) {
            return false;
        }
        zzu(this, false);
        return true;
    }

    public final boolean zzj(zzcz zzcz) {
        zzc zzc2;
        Object obj = this.valueField;
        if (obj == null) {
            if (!zzcz.isDone()) {
                zzb zzb2 = new zzb(this, zzcz);
                if (zzck.zzq(this, (Object) null, zzb2)) {
                    try {
                        zzcz.zzb(zzb2, zzcp.INSTANCE);
                    } catch (Throwable th) {
                        try {
                            zzc2 = new zzc(th);
                        } catch (Error | Exception unused) {
                            zzc2 = zzc.zza;
                        }
                        zzck.zzq(this, zzb2, zzc2);
                    }
                    return true;
                }
                obj = this.valueField;
            } else if (!zzck.zzq(this, (Object) null, zzr(zzcz))) {
                return false;
            } else {
                zzu(this, false);
                return true;
            }
        }
        if (obj instanceof zza) {
            zzcz.cancel(((zza) obj).zzc);
        }
        return false;
    }

    public final Object get(long j2, TimeUnit timeUnit) {
        return zzm(j2, timeUnit);
    }
}
