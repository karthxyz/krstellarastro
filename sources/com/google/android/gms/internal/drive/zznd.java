package com.google.android.gms.internal.drive;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

final class zznd {
    private static final Logger logger = Logger.getLogger(zznd.class.getName());
    private static final Class<?> zzni = zzix.zzbs();
    private static final boolean zzog = zzfg();
    private static final Unsafe zzuc;
    private static final boolean zzvy;
    private static final boolean zzvz;
    private static final zzd zzwa;
    private static final boolean zzwb = zzfh();
    private static final long zzwc;
    private static final long zzwd;
    private static final long zzwe;
    private static final long zzwf;
    private static final long zzwg;
    private static final long zzwh;
    private static final long zzwi;
    private static final long zzwj;
    private static final long zzwk;
    private static final long zzwl;
    private static final long zzwm;
    private static final long zzwn;
    private static final long zzwo;
    private static final long zzwp;
    private static final int zzwq;
    static final boolean zzwr = (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN);

    public static final class zza extends zzd {
        public zza(Unsafe unsafe) {
            super(unsafe);
        }

        public final void zza(Object obj, long j2, double d2) {
            zza(obj, j2, Double.doubleToLongBits(d2));
        }

        public final void zze(Object obj, long j2, byte b3) {
            if (zznd.zzwr) {
                zznd.zza(obj, j2, b3);
            } else {
                zznd.zzb(obj, j2, b3);
            }
        }

        public final boolean zzl(Object obj, long j2) {
            return zznd.zzwr ? zznd.zzr(obj, j2) : zznd.zzs(obj, j2);
        }

        public final float zzm(Object obj, long j2) {
            return Float.intBitsToFloat(zzj(obj, j2));
        }

        public final double zzn(Object obj, long j2) {
            return Double.longBitsToDouble(zzk(obj, j2));
        }

        public final byte zzx(Object obj, long j2) {
            return zznd.zzwr ? zznd.zzp(obj, j2) : zznd.zzq(obj, j2);
        }

        public final void zza(Object obj, long j2, float f2) {
            zza(obj, j2, Float.floatToIntBits(f2));
        }

        public final void zza(Object obj, long j2, boolean z2) {
            if (zznd.zzwr) {
                zznd.zzb(obj, j2, z2);
            } else {
                zznd.zzc(obj, j2, z2);
            }
        }
    }

    public static final class zzb extends zzd {
        public zzb(Unsafe unsafe) {
            super(unsafe);
        }

        public final void zza(Object obj, long j2, double d2) {
            zza(obj, j2, Double.doubleToLongBits(d2));
        }

        public final void zze(Object obj, long j2, byte b3) {
            if (zznd.zzwr) {
                zznd.zza(obj, j2, b3);
            } else {
                zznd.zzb(obj, j2, b3);
            }
        }

        public final boolean zzl(Object obj, long j2) {
            return zznd.zzwr ? zznd.zzr(obj, j2) : zznd.zzs(obj, j2);
        }

        public final float zzm(Object obj, long j2) {
            return Float.intBitsToFloat(zzj(obj, j2));
        }

        public final double zzn(Object obj, long j2) {
            return Double.longBitsToDouble(zzk(obj, j2));
        }

        public final byte zzx(Object obj, long j2) {
            return zznd.zzwr ? zznd.zzp(obj, j2) : zznd.zzq(obj, j2);
        }

        public final void zza(Object obj, long j2, float f2) {
            zza(obj, j2, Float.floatToIntBits(f2));
        }

        public final void zza(Object obj, long j2, boolean z2) {
            if (zznd.zzwr) {
                zznd.zzb(obj, j2, z2);
            } else {
                zznd.zzc(obj, j2, z2);
            }
        }
    }

    public static final class zzc extends zzd {
        public zzc(Unsafe unsafe) {
            super(unsafe);
        }

        public final void zza(Object obj, long j2, double d2) {
            this.zzws.putDouble(obj, j2, d2);
        }

        public final void zze(Object obj, long j2, byte b3) {
            this.zzws.putByte(obj, j2, b3);
        }

        public final boolean zzl(Object obj, long j2) {
            return this.zzws.getBoolean(obj, j2);
        }

        public final float zzm(Object obj, long j2) {
            return this.zzws.getFloat(obj, j2);
        }

        public final double zzn(Object obj, long j2) {
            return this.zzws.getDouble(obj, j2);
        }

        public final byte zzx(Object obj, long j2) {
            return this.zzws.getByte(obj, j2);
        }

        public final void zza(Object obj, long j2, float f2) {
            this.zzws.putFloat(obj, j2, f2);
        }

        public final void zza(Object obj, long j2, boolean z2) {
            this.zzws.putBoolean(obj, j2, z2);
        }
    }

    public static abstract class zzd {
        Unsafe zzws;

        public zzd(Unsafe unsafe) {
            this.zzws = unsafe;
        }

        public abstract void zza(Object obj, long j2, double d2);

        public abstract void zza(Object obj, long j2, float f2);

        public final void zza(Object obj, long j2, int i2) {
            this.zzws.putInt(obj, j2, i2);
        }

        public abstract void zza(Object obj, long j2, boolean z2);

        public abstract void zze(Object obj, long j2, byte b3);

        public final int zzj(Object obj, long j2) {
            return this.zzws.getInt(obj, j2);
        }

        public final long zzk(Object obj, long j2) {
            return this.zzws.getLong(obj, j2);
        }

        public abstract boolean zzl(Object obj, long j2);

        public abstract float zzm(Object obj, long j2);

        public abstract double zzn(Object obj, long j2);

        public abstract byte zzx(Object obj, long j2);

        public final void zza(Object obj, long j2, long j3) {
            this.zzws.putLong(obj, j2, j3);
        }
    }

    static {
        Unsafe zzff = zzff();
        zzuc = zzff;
        boolean zzk = zzk(Long.TYPE);
        zzvy = zzk;
        boolean zzk2 = zzk(Integer.TYPE);
        zzvz = zzk2;
        zzd zzd2 = null;
        if (zzff != null) {
            if (!zzix.zzbr()) {
                zzd2 = new zzc(zzff);
            } else if (zzk) {
                zzd2 = new zzb(zzff);
            } else if (zzk2) {
                zzd2 = new zza(zzff);
            }
        }
        zzwa = zzd2;
        long zzi = (long) zzi(byte[].class);
        zzwc = zzi;
        Class<boolean[]> cls = boolean[].class;
        zzwd = (long) zzi(cls);
        zzwe = (long) zzj(cls);
        Class<int[]> cls2 = int[].class;
        zzwf = (long) zzi(cls2);
        zzwg = (long) zzj(cls2);
        Class<long[]> cls3 = long[].class;
        zzwh = (long) zzi(cls3);
        zzwi = (long) zzj(cls3);
        Class<float[]> cls4 = float[].class;
        zzwj = (long) zzi(cls4);
        zzwk = (long) zzj(cls4);
        Class<double[]> cls5 = double[].class;
        zzwl = (long) zzi(cls5);
        zzwm = (long) zzj(cls5);
        Class<Object[]> cls6 = Object[].class;
        zzwn = (long) zzi(cls6);
        zzwo = (long) zzj(cls6);
        Field zzfi = zzfi();
        zzwp = (zzfi == null || zzd2 == null) ? -1 : zzd2.zzws.objectFieldOffset(zzfi);
        zzwq = (int) (zzi & 7);
    }

    private zznd() {
    }

    public static byte zza(byte[] bArr, long j2) {
        return zzwa.zzx(bArr, zzwc + j2);
    }

    private static Field zzb(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean zzfd() {
        return zzog;
    }

    public static boolean zzfe() {
        return zzwb;
    }

    public static Unsafe zzff() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzne());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean zzfg() {
        Class<Class> cls = Class.class;
        Class<Object> cls2 = Object.class;
        Unsafe unsafe = zzuc;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls3 = unsafe.getClass();
            cls3.getMethod("objectFieldOffset", new Class[]{Field.class});
            cls3.getMethod("arrayBaseOffset", new Class[]{cls});
            cls3.getMethod("arrayIndexScale", new Class[]{cls});
            Class cls4 = Long.TYPE;
            cls3.getMethod("getInt", new Class[]{cls2, cls4});
            cls3.getMethod("putInt", new Class[]{cls2, cls4, Integer.TYPE});
            cls3.getMethod("getLong", new Class[]{cls2, cls4});
            cls3.getMethod("putLong", new Class[]{cls2, cls4, cls4});
            cls3.getMethod("getObject", new Class[]{cls2, cls4});
            cls3.getMethod("putObject", new Class[]{cls2, cls4, cls2});
            if (zzix.zzbr()) {
                return true;
            }
            cls3.getMethod("getByte", new Class[]{cls2, cls4});
            cls3.getMethod("putByte", new Class[]{cls2, cls4, Byte.TYPE});
            cls3.getMethod("getBoolean", new Class[]{cls2, cls4});
            cls3.getMethod("putBoolean", new Class[]{cls2, cls4, Boolean.TYPE});
            cls3.getMethod("getFloat", new Class[]{cls2, cls4});
            cls3.getMethod("putFloat", new Class[]{cls2, cls4, Float.TYPE});
            cls3.getMethod("getDouble", new Class[]{cls2, cls4});
            cls3.getMethod("putDouble", new Class[]{cls2, cls4, Double.TYPE});
            return true;
        } catch (Throwable th) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(valueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean zzfh() {
        Class<Object> cls = Object.class;
        Unsafe unsafe = zzuc;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls2 = unsafe.getClass();
            cls2.getMethod("objectFieldOffset", new Class[]{Field.class});
            Class cls3 = Long.TYPE;
            cls2.getMethod("getLong", new Class[]{cls, cls3});
            if (zzfi() == null) {
                return false;
            }
            if (zzix.zzbr()) {
                return true;
            }
            cls2.getMethod("getByte", new Class[]{cls3});
            cls2.getMethod("putByte", new Class[]{cls3, Byte.TYPE});
            cls2.getMethod("getInt", new Class[]{cls3});
            cls2.getMethod("putInt", new Class[]{cls3, Integer.TYPE});
            cls2.getMethod("getLong", new Class[]{cls3});
            cls2.getMethod("putLong", new Class[]{cls3, cls3});
            cls2.getMethod("copyMemory", new Class[]{cls3, cls3, cls3});
            cls2.getMethod("copyMemory", new Class[]{cls, cls3, cls, cls3, cls3});
            return true;
        } catch (Throwable th) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(valueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static Field zzfi() {
        Field zzb2;
        Class<Buffer> cls = Buffer.class;
        if (zzix.zzbr() && (zzb2 = zzb(cls, "effectiveDirectAddress")) != null) {
            return zzb2;
        }
        Field zzb3 = zzb(cls, "address");
        if (zzb3 == null || zzb3.getType() != Long.TYPE) {
            return null;
        }
        return zzb3;
    }

    public static <T> T zzh(Class<T> cls) {
        try {
            return zzuc.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static int zzi(Class<?> cls) {
        if (zzog) {
            return zzwa.zzws.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzj(Class<?> cls) {
        if (zzog) {
            return zzwa.zzws.arrayIndexScale(cls);
        }
        return -1;
    }

    public static long zzk(Object obj, long j2) {
        return zzwa.zzk(obj, j2);
    }

    public static boolean zzl(Object obj, long j2) {
        return zzwa.zzl(obj, j2);
    }

    public static float zzm(Object obj, long j2) {
        return zzwa.zzm(obj, j2);
    }

    public static double zzn(Object obj, long j2) {
        return zzwa.zzn(obj, j2);
    }

    public static Object zzo(Object obj, long j2) {
        return zzwa.zzws.getObject(obj, j2);
    }

    /* access modifiers changed from: private */
    public static byte zzp(Object obj, long j2) {
        return (byte) (zzj(obj, -4 & j2) >>> ((int) (((~j2) & 3) << 3)));
    }

    /* access modifiers changed from: private */
    public static byte zzq(Object obj, long j2) {
        return (byte) (zzj(obj, -4 & j2) >>> ((int) ((j2 & 3) << 3)));
    }

    /* access modifiers changed from: private */
    public static boolean zzr(Object obj, long j2) {
        return zzp(obj, j2) != 0;
    }

    /* access modifiers changed from: private */
    public static boolean zzs(Object obj, long j2) {
        return zzq(obj, j2) != 0;
    }

    /* access modifiers changed from: private */
    public static void zza(Object obj, long j2, byte b3) {
        long j3 = -4 & j2;
        int zzj = zzj(obj, j3);
        int i2 = ((~((int) j2)) & 3) << 3;
        zza(obj, j3, ((255 & b3) << i2) | (zzj & (~(255 << i2))));
    }

    /* access modifiers changed from: private */
    public static void zzb(Object obj, long j2, byte b3) {
        long j3 = -4 & j2;
        int i2 = (((int) j2) & 3) << 3;
        zza(obj, j3, ((255 & b3) << i2) | (zzj(obj, j3) & (~(255 << i2))));
    }

    /* access modifiers changed from: private */
    public static void zzc(Object obj, long j2, boolean z2) {
        zzb(obj, j2, z2 ? (byte) 1 : 0);
    }

    public static int zzj(Object obj, long j2) {
        return zzwa.zzj(obj, j2);
    }

    private static boolean zzk(Class<?> cls) {
        Class<byte[]> cls2 = byte[].class;
        if (!zzix.zzbr()) {
            return false;
        }
        try {
            Class<?> cls3 = zzni;
            Class cls4 = Boolean.TYPE;
            cls3.getMethod("peekLong", new Class[]{cls, cls4});
            cls3.getMethod("pokeLong", new Class[]{cls, Long.TYPE, cls4});
            Class cls5 = Integer.TYPE;
            cls3.getMethod("pokeInt", new Class[]{cls, cls5, cls4});
            cls3.getMethod("peekInt", new Class[]{cls, cls4});
            cls3.getMethod("pokeByte", new Class[]{cls, Byte.TYPE});
            cls3.getMethod("peekByte", new Class[]{cls});
            cls3.getMethod("pokeByteArray", new Class[]{cls, cls2, cls5, cls5});
            cls3.getMethod("peekByteArray", new Class[]{cls, cls2, cls5, cls5});
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void zza(Object obj, long j2, double d2) {
        zzwa.zza(obj, j2, d2);
    }

    /* access modifiers changed from: private */
    public static void zzb(Object obj, long j2, boolean z2) {
        zza(obj, j2, z2 ? (byte) 1 : 0);
    }

    public static void zza(Object obj, long j2, float f2) {
        zzwa.zza(obj, j2, f2);
    }

    public static void zza(Object obj, long j2, int i2) {
        zzwa.zza(obj, j2, i2);
    }

    public static void zza(Object obj, long j2, long j3) {
        zzwa.zza(obj, j2, j3);
    }

    public static void zza(Object obj, long j2, Object obj2) {
        zzwa.zzws.putObject(obj, j2, obj2);
    }

    public static void zza(Object obj, long j2, boolean z2) {
        zzwa.zza(obj, j2, z2);
    }

    public static void zza(byte[] bArr, long j2, byte b3) {
        zzwa.zze(bArr, zzwc + j2, b3);
    }
}
