package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzcj;
import com.google.common.math.a;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

abstract class zzck<V> extends zzdf implements zzcz<V> {
    static final Object zza = new Object();
    static final zzcy zzb = new zzcy(zzcj.class);
    static final boolean zzc;
    private static final zza zzd;
    volatile zzcj.zzd listenersField;
    volatile Object valueField;
    volatile zze waitersField;

    abstract class zza {
        public /* synthetic */ zza(zzco zzco) {
        }

        public abstract zzcj.zzd zza(zzck zzck, zzcj.zzd zzd);

        public abstract zze zzb(zzck zzck, zze zze);

        public abstract void zzc(zze zze, zze zze2);

        public abstract void zzd(zze zze, Thread thread);

        public abstract boolean zze(zzck zzck, zzcj.zzd zzd, zzcj.zzd zzd2);

        public abstract boolean zzf(zzck zzck, Object obj, Object obj2);

        public abstract boolean zzg(zzck zzck, zze zze, zze zze2);
    }

    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza;
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb;
        private static final AtomicReferenceFieldUpdater<? super zzck<?>, zze> zzc;
        private static final AtomicReferenceFieldUpdater<? super zzck<?>, zzcj.zzd> zzd;
        private static final AtomicReferenceFieldUpdater<? super zzck<?>, Object> zze;

        static {
            Class<zze> cls = zze.class;
            zza = AtomicReferenceFieldUpdater.newUpdater(cls, Thread.class, "thread");
            zzb = AtomicReferenceFieldUpdater.newUpdater(cls, cls, "next");
            Class<zzck> cls2 = zzck.class;
            zzc = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "waitersField");
            zzd = AtomicReferenceFieldUpdater.newUpdater(cls2, zzcj.zzd.class, "listenersField");
            zze = AtomicReferenceFieldUpdater.newUpdater(cls2, Object.class, "valueField");
        }

        private zzb() {
            throw null;
        }

        public final zzcj.zzd zza(zzck zzck, zzcj.zzd zzd2) {
            return zzd.getAndSet(zzck, zzd2);
        }

        public final zze zzb(zzck zzck, zze zze2) {
            return zzc.getAndSet(zzck, zze2);
        }

        public final void zzc(zze zze2, zze zze3) {
            zzb.lazySet(zze2, zze3);
        }

        public final void zzd(zze zze2, Thread thread) {
            zza.lazySet(zze2, thread);
        }

        public final boolean zze(zzck zzck, zzcj.zzd zzd2, zzcj.zzd zzd3) {
            return zzcl.zza(zzd, zzck, zzd2, zzd3);
        }

        public final boolean zzf(zzck zzck, Object obj, Object obj2) {
            return zzcl.zza(zze, zzck, obj, obj2);
        }

        public final boolean zzg(zzck zzck, zze zze2, zze zze3) {
            return zzcl.zza(zzc, zzck, zze2, zze3);
        }

        public /* synthetic */ zzb(zzco zzco) {
            super((zzco) null);
        }
    }

    final class zzc extends zza {
        private zzc() {
            throw null;
        }

        public final zzcj.zzd zza(zzck zzck, zzcj.zzd zzd) {
            zzcj.zzd zzd2;
            synchronized (zzck) {
                try {
                    zzd2 = zzck.listenersField;
                    if (zzd2 != zzd) {
                        zzck.listenersField = zzd;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzd2;
        }

        public final zze zzb(zzck zzck, zze zze) {
            zze zze2;
            synchronized (zzck) {
                try {
                    zze2 = zzck.waitersField;
                    if (zze2 != zze) {
                        zzck.waitersField = zze;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zze2;
        }

        public final void zzc(zze zze, zze zze2) {
            zze.next = zze2;
        }

        public final void zzd(zze zze, Thread thread) {
            zze.thread = thread;
        }

        public final boolean zze(zzck zzck, zzcj.zzd zzd, zzcj.zzd zzd2) {
            synchronized (zzck) {
                try {
                    if (zzck.listenersField != zzd) {
                        return false;
                    }
                    zzck.listenersField = zzd2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean zzf(zzck zzck, Object obj, Object obj2) {
            synchronized (zzck) {
                try {
                    if (zzck.valueField != obj) {
                        return false;
                    }
                    zzck.valueField = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean zzg(zzck zzck, zze zze, zze zze2) {
            synchronized (zzck) {
                try {
                    if (zzck.waitersField != zze) {
                        return false;
                    }
                    zzck.waitersField = zze2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ zzc(zzco zzco) {
            super((zzco) null);
        }
    }

    final class zzd extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;
        public static final /* synthetic */ int zzg = 0;

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x005a, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0066, code lost:
            throw new java.lang.RuntimeException("Could not initialize intrinsics", r0.getCause());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:4:?, code lost:
            r1 = (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new com.google.android.gms.internal.play_billing.zzcn());
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0007 */
        static {
            /*
                java.lang.Class<com.google.android.gms.internal.play_billing.zzck$zze> r0 = com.google.android.gms.internal.play_billing.zzck.zze.class
                sun.misc.Unsafe r1 = sun.misc.Unsafe.getUnsafe()     // Catch:{ SecurityException -> 0x0007 }
                goto L_0x0012
            L_0x0007:
                com.google.android.gms.internal.play_billing.zzcn r1 = new com.google.android.gms.internal.play_billing.zzcn     // Catch:{ PrivilegedActionException -> 0x005a }
                r1.<init>()     // Catch:{ PrivilegedActionException -> 0x005a }
                java.lang.Object r1 = java.security.AccessController.doPrivileged(r1)     // Catch:{ PrivilegedActionException -> 0x005a }
                sun.misc.Unsafe r1 = (sun.misc.Unsafe) r1     // Catch:{ PrivilegedActionException -> 0x005a }
            L_0x0012:
                java.lang.Class<com.google.android.gms.internal.play_billing.zzck> r2 = com.google.android.gms.internal.play_billing.zzck.class
                java.lang.String r3 = "waitersField"
                java.lang.reflect.Field r3 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r3 = r1.objectFieldOffset(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zzc = r3     // Catch:{ NoSuchFieldException -> 0x0053 }
                java.lang.String r3 = "listenersField"
                java.lang.reflect.Field r3 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r3 = r1.objectFieldOffset(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zzb = r3     // Catch:{ NoSuchFieldException -> 0x0053 }
                java.lang.String r3 = "valueField"
                java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r2 = r1.objectFieldOffset(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zzd = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
                java.lang.String r2 = "thread"
                java.lang.reflect.Field r2 = r0.getDeclaredField(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r2 = r1.objectFieldOffset(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zze = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
                java.lang.String r2 = "next"
                java.lang.reflect.Field r0 = r0.getDeclaredField(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r2 = r1.objectFieldOffset(r0)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zzf = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
                zza = r1     // Catch:{ NoSuchFieldException -> 0x0053 }
                return
            L_0x0053:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0)
                throw r1
            L_0x005a:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.String r2 = "Could not initialize intrinsics"
                java.lang.Throwable r0 = r0.getCause()
                r1.<init>(r2, r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzck.zzd.<clinit>():void");
        }

        private zzd() {
            throw null;
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public final com.google.android.gms.internal.play_billing.zzcj.zzd zza(com.google.android.gms.internal.play_billing.zzck r3, com.google.android.gms.internal.play_billing.zzcj.zzd r4) {
            /*
                r2 = this;
            L_0x0000:
                com.google.android.gms.internal.play_billing.zzcj$zzd r0 = r3.listenersField
                if (r4 != r0) goto L_0x0005
                goto L_0x000b
            L_0x0005:
                boolean r1 = r2.zze(r3, r0, r4)
                if (r1 == 0) goto L_0x0000
            L_0x000b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzck.zzd.zza(com.google.android.gms.internal.play_billing.zzck, com.google.android.gms.internal.play_billing.zzcj$zzd):com.google.android.gms.internal.play_billing.zzcj$zzd");
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public final com.google.android.gms.internal.play_billing.zzck.zze zzb(com.google.android.gms.internal.play_billing.zzck r3, com.google.android.gms.internal.play_billing.zzck.zze r4) {
            /*
                r2 = this;
            L_0x0000:
                com.google.android.gms.internal.play_billing.zzck$zze r0 = r3.waitersField
                if (r4 != r0) goto L_0x0005
                goto L_0x000b
            L_0x0005:
                boolean r1 = r2.zzg(r3, r0, r4)
                if (r1 == 0) goto L_0x0000
            L_0x000b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzck.zzd.zzb(com.google.android.gms.internal.play_billing.zzck, com.google.android.gms.internal.play_billing.zzck$zze):com.google.android.gms.internal.play_billing.zzck$zze");
        }

        public final void zzc(zze zze2, zze zze3) {
            zza.putObject(zze2, zzf, zze3);
        }

        public final void zzd(zze zze2, Thread thread) {
            zza.putObject(zze2, zze, thread);
        }

        public final boolean zze(zzck zzck, zzcj.zzd zzd2, zzcj.zzd zzd3) {
            return zzcm.zza(zza, zzck, zzb, zzd2, zzd3);
        }

        public final boolean zzf(zzck zzck, Object obj, Object obj2) {
            return zzcm.zza(zza, zzck, zzd, obj, obj2);
        }

        public final boolean zzg(zzck zzck, zze zze2, zze zze3) {
            return zzcm.zza(zza, zzck, zzc, zze2, zze3);
        }

        public /* synthetic */ zzd(zzco zzco) {
            super((zzco) null);
        }
    }

    final class zze {
        static final zze zza = new zze(false);
        volatile zze next;
        volatile Thread thread;

        public zze() {
            zzck.zzd.zzd(this, Thread.currentThread());
        }

        public zze(boolean z2) {
        }
    }

    static {
        boolean z2;
        Throwable th;
        Throwable th2;
        zzb zzb2;
        try {
            z2 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z2 = false;
        }
        zzc = z2;
        String property = System.getProperty("java.runtime.name", "");
        if (property == null || property.contains("Android")) {
            try {
                zzb2 = new zzd((zzco) null);
            } catch (Error | Exception e2) {
                try {
                    th = e2;
                    th2 = null;
                    zzb2 = new zzb((zzco) null);
                } catch (Error | Exception e3) {
                    th = e2;
                    th2 = e3;
                    zzb2 = new zzc((zzco) null);
                }
            }
        } else {
            try {
                zzb2 = new zzb((zzco) null);
            } catch (NoClassDefFoundError unused2) {
                zzb2 = new zzc((zzco) null);
            }
        }
        th2 = null;
        th = null;
        zzd = zzb2;
        if (th2 != null) {
            zzcy zzcy = zzb;
            Logger zza2 = zzcy.zza();
            Level level = Level.SEVERE;
            zza2.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th);
            zzcy.zza().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    private final void zza(zze zze2) {
        zze2.thread = null;
        while (true) {
            zze zze3 = this.waitersField;
            if (zze3 != zze.zza) {
                zze zze4 = null;
                while (zze3 != null) {
                    zze zze5 = zze3.next;
                    if (zze3.thread != null) {
                        zze4 = zze3;
                    } else if (zze4 != null) {
                        zze4.next = zze5;
                        if (zze4.thread == null) {
                        }
                    } else if (!zzd.zzg(this, zze3, zze5)) {
                    }
                    zze3 = zze5;
                }
                return;
            }
            return;
        }
    }

    public static boolean zzq(zzck zzck, Object obj, Object obj2) {
        return zzd.zzf(zzck, obj, obj2);
    }

    public final zzcj.zzd zzk(zzcj.zzd zzd2) {
        return zzd.zza(this, zzd2);
    }

    public final Object zzl() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.valueField;
            if ((obj2 != null) && zzcj.zzh(obj2)) {
                return zzcj.zzc(obj2);
            }
            zze zze2 = this.waitersField;
            if (zze2 != zze.zza) {
                zze zze3 = new zze();
                do {
                    zza zza2 = zzd;
                    zza2.zzc(zze3, zze2);
                    if (zza2.zzg(this, zze2, zze3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.valueField;
                            } else {
                                zza(zze3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & zzcj.zzh(obj)));
                        return zzcj.zzc(obj);
                    }
                    zze2 = this.waitersField;
                } while (zze2 != zze.zza);
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return zzcj.zzc(obj3);
        }
        throw new InterruptedException();
    }

    public final Object zzm(long j2, TimeUnit timeUnit) {
        boolean z2;
        long j3;
        boolean z3;
        boolean z4;
        long j4 = j2;
        TimeUnit timeUnit2 = timeUnit;
        long nanos = timeUnit2.toNanos(j4);
        if (!Thread.interrupted()) {
            Object obj = this.valueField;
            boolean z5 = true;
            if (obj != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && zzcj.zzh(obj)) {
                return zzcj.zzc(obj);
            }
            if (nanos > 0) {
                j3 = System.nanoTime() + nanos;
            } else {
                j3 = 0;
            }
            if (nanos >= 1000) {
                zze zze2 = this.waitersField;
                if (zze2 != zze.zza) {
                    zze zze3 = new zze();
                    do {
                        zza zza2 = zzd;
                        zza2.zzc(zze3, zze2);
                        if (zza2.zzg(this, zze2, zze3)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.valueField;
                                    if (obj2 != null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4 && zzcj.zzh(obj2)) {
                                        return zzcj.zzc(obj2);
                                    }
                                    nanos = j3 - System.nanoTime();
                                } else {
                                    zza(zze3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            zza(zze3);
                        } else {
                            zze2 = this.waitersField;
                        }
                    } while (zze2 != zze.zza);
                }
                Object obj3 = this.valueField;
                Objects.requireNonNull(obj3);
                return zzcj.zzc(obj3);
            }
            while (nanos > 0) {
                Object obj4 = this.valueField;
                if (obj4 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 && zzcj.zzh(obj4)) {
                    return zzcj.zzc(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = j3 - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String obj5 = toString();
            String obj6 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj6.toLowerCase(locale);
            String str = "Waited " + j4 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j5 = -nanos;
                long convert = timeUnit2.convert(j5, TimeUnit.NANOSECONDS);
                long nanos2 = j5 - timeUnit2.toNanos(convert);
                int i2 = (convert > 0 ? 1 : (convert == 0 ? 0 : -1));
                if (i2 != 0 && nanos2 <= 1000) {
                    z5 = false;
                }
                if (i2 > 0) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z5) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z5) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(a.h(str, " for ", obj5));
        }
        throw new InterruptedException();
    }

    public final void zzo() {
        for (zze zzb2 = zzd.zzb(this, zze.zza); zzb2 != null; zzb2 = zzb2.next) {
            Thread thread = zzb2.thread;
            if (thread != null) {
                zzb2.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final boolean zzp(zzcj.zzd zzd2, zzcj.zzd zzd3) {
        return zzd.zze(this, zzd2, zzd3);
    }
}
