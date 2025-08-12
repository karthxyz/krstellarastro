package com.google.android.gms.internal.drive;

import A.a;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.internal.drive.zzkk;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

final class zzlu<T> implements zzmf<T> {
    private static final int[] zzub = new int[0];
    private static final Unsafe zzuc = zznd.zzff();
    private final int[] zzud;
    private final Object[] zzue;
    private final int zzuf;
    private final int zzug;
    private final zzlq zzuh;
    private final boolean zzui;
    private final boolean zzuj;
    private final boolean zzuk;
    private final boolean zzul;
    private final int[] zzum;
    private final int zzun;
    private final int zzuo;
    private final zzly zzup;
    private final zzla zzuq;
    private final zzmx<?, ?> zzur;
    private final zzjy<?> zzus;
    private final zzll zzut;

    private zzlu(int[] iArr, Object[] objArr, int i2, int i3, zzlq zzlq, boolean z2, boolean z3, int[] iArr2, int i4, int i5, zzly zzly, zzla zzla, zzmx<?, ?> zzmx, zzjy<?> zzjy, zzll zzll) {
        this.zzud = iArr;
        this.zzue = objArr;
        this.zzuf = i2;
        this.zzug = i3;
        this.zzuj = zzlq instanceof zzkk;
        this.zzuk = z2;
        this.zzui = zzjy != null && zzjy.zze(zzlq);
        this.zzul = false;
        this.zzum = iArr2;
        this.zzun = i4;
        this.zzuo = i5;
        this.zzup = zzly;
        this.zzuq = zzla;
        this.zzur = zzmx;
        this.zzus = zzjy;
        this.zzuh = zzlq;
        this.zzut = zzll;
    }

    private static <UT, UB> int zza(zzmx<UT, UB> zzmx, T t2) {
        return zzmx.zzn(zzmx.zzr(t2));
    }

    private final zzmf zzap(int i2) {
        int i3 = (i2 / 3) << 1;
        zzmf zzmf = (zzmf) this.zzue[i3];
        if (zzmf != null) {
            return zzmf;
        }
        zzmf zzf = zzmd.zzej().zzf((Class) this.zzue[i3 + 1]);
        this.zzue[i3] = zzf;
        return zzf;
    }

    private final Object zzaq(int i2) {
        return this.zzue[(i2 / 3) << 1];
    }

    private final zzko zzar(int i2) {
        return (zzko) this.zzue[((i2 / 3) << 1) + 1];
    }

    private final int zzas(int i2) {
        return this.zzud[i2 + 1];
    }

    private final int zzat(int i2) {
        return this.zzud[i2 + 2];
    }

    private final int zzau(int i2) {
        if (i2 < this.zzuf || i2 > this.zzug) {
            return -1;
        }
        return zzq(i2, 0);
    }

    private final void zzb(T t2, int i2) {
        if (!this.zzuk) {
            int zzat = zzat(i2);
            long j2 = (long) (zzat & 1048575);
            zznd.zza((Object) t2, j2, zznd.zzj(t2, j2) | (1 << (zzat >>> 20)));
        }
    }

    private static <E> List<E> zzd(Object obj, long j2) {
        return (List) zznd.zzo(obj, j2);
    }

    private static <T> double zze(T t2, long j2) {
        return ((Double) zznd.zzo(t2, j2)).doubleValue();
    }

    private static <T> float zzf(T t2, long j2) {
        return ((Float) zznd.zzo(t2, j2)).floatValue();
    }

    private static <T> int zzg(T t2, long j2) {
        return ((Integer) zznd.zzo(t2, j2)).intValue();
    }

    private static <T> long zzh(T t2, long j2) {
        return ((Long) zznd.zzo(t2, j2)).longValue();
    }

    private static <T> boolean zzi(T t2, long j2) {
        return ((Boolean) zznd.zzo(t2, j2)).booleanValue();
    }

    private static zzmy zzo(Object obj) {
        zzkk zzkk = (zzkk) obj;
        zzmy zzmy = zzkk.zzrq;
        if (zzmy != zzmy.zzfa()) {
            return zzmy;
        }
        zzmy zzfb = zzmy.zzfb();
        zzkk.zzrq = zzfb;
        return zzfb;
    }

    private final int zzp(int i2, int i3) {
        if (i2 < this.zzuf || i2 > this.zzug) {
            return -1;
        }
        return zzq(i2, i3);
    }

    private final int zzq(int i2, int i3) {
        int length = (this.zzud.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.zzud[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01b6, code lost:
        r2 = r2 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(T r9, T r10) {
        /*
            r8 = this;
            int[] r0 = r8.zzud
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r2 >= r0) goto L_0x01bb
            int r3 = r8.zzas(r2)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r3 & r4
            long r5 = (long) r5
            r7 = 267386880(0xff00000, float:2.3665827E-29)
            r3 = r3 & r7
            int r3 = r3 >>> 20
            switch(r3) {
                case 0: goto L_0x019b;
                case 1: goto L_0x0182;
                case 2: goto L_0x016f;
                case 3: goto L_0x015c;
                case 4: goto L_0x014b;
                case 5: goto L_0x0137;
                case 6: goto L_0x0125;
                case 7: goto L_0x0113;
                case 8: goto L_0x00fd;
                case 9: goto L_0x00e7;
                case 10: goto L_0x00d1;
                case 11: goto L_0x00bf;
                case 12: goto L_0x00ad;
                case 13: goto L_0x009b;
                case 14: goto L_0x0087;
                case 15: goto L_0x0075;
                case 16: goto L_0x0061;
                case 17: goto L_0x004b;
                case 18: goto L_0x003b;
                case 19: goto L_0x003b;
                case 20: goto L_0x003b;
                case 21: goto L_0x003b;
                case 22: goto L_0x003b;
                case 23: goto L_0x003b;
                case 24: goto L_0x003b;
                case 25: goto L_0x003b;
                case 26: goto L_0x003b;
                case 27: goto L_0x003b;
                case 28: goto L_0x003b;
                case 29: goto L_0x003b;
                case 30: goto L_0x003b;
                case 31: goto L_0x003b;
                case 32: goto L_0x003b;
                case 33: goto L_0x003b;
                case 34: goto L_0x003b;
                case 35: goto L_0x003b;
                case 36: goto L_0x003b;
                case 37: goto L_0x003b;
                case 38: goto L_0x003b;
                case 39: goto L_0x003b;
                case 40: goto L_0x003b;
                case 41: goto L_0x003b;
                case 42: goto L_0x003b;
                case 43: goto L_0x003b;
                case 44: goto L_0x003b;
                case 45: goto L_0x003b;
                case 46: goto L_0x003b;
                case 47: goto L_0x003b;
                case 48: goto L_0x003b;
                case 49: goto L_0x003b;
                case 50: goto L_0x003b;
                case 51: goto L_0x001b;
                case 52: goto L_0x001b;
                case 53: goto L_0x001b;
                case 54: goto L_0x001b;
                case 55: goto L_0x001b;
                case 56: goto L_0x001b;
                case 57: goto L_0x001b;
                case 58: goto L_0x001b;
                case 59: goto L_0x001b;
                case 60: goto L_0x001b;
                case 61: goto L_0x001b;
                case 62: goto L_0x001b;
                case 63: goto L_0x001b;
                case 64: goto L_0x001b;
                case 65: goto L_0x001b;
                case 66: goto L_0x001b;
                case 67: goto L_0x001b;
                case 68: goto L_0x001b;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x01b6
        L_0x001b:
            int r3 = r8.zzat(r2)
            r3 = r3 & r4
            long r3 = (long) r3
            int r7 = com.google.android.gms.internal.drive.zznd.zzj(r9, r3)
            int r3 = com.google.android.gms.internal.drive.zznd.zzj(r10, r3)
            if (r7 != r3) goto L_0x01ba
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r10, r5)
            boolean r3 = com.google.android.gms.internal.drive.zzmh.zzd((java.lang.Object) r3, (java.lang.Object) r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01ba
        L_0x003b:
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r10, r5)
            boolean r3 = com.google.android.gms.internal.drive.zzmh.zzd((java.lang.Object) r3, (java.lang.Object) r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01ba
        L_0x004b:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r10, r5)
            boolean r3 = com.google.android.gms.internal.drive.zzmh.zzd((java.lang.Object) r3, (java.lang.Object) r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01ba
        L_0x0061:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            long r3 = com.google.android.gms.internal.drive.zznd.zzk(r9, r5)
            long r5 = com.google.android.gms.internal.drive.zznd.zzk(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x01b6
            goto L_0x01ba
        L_0x0075:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            int r3 = com.google.android.gms.internal.drive.zznd.zzj(r9, r5)
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r10, r5)
            if (r3 == r4) goto L_0x01b6
            goto L_0x01ba
        L_0x0087:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            long r3 = com.google.android.gms.internal.drive.zznd.zzk(r9, r5)
            long r5 = com.google.android.gms.internal.drive.zznd.zzk(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x01b6
            goto L_0x01ba
        L_0x009b:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            int r3 = com.google.android.gms.internal.drive.zznd.zzj(r9, r5)
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r10, r5)
            if (r3 == r4) goto L_0x01b6
            goto L_0x01ba
        L_0x00ad:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            int r3 = com.google.android.gms.internal.drive.zznd.zzj(r9, r5)
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r10, r5)
            if (r3 == r4) goto L_0x01b6
            goto L_0x01ba
        L_0x00bf:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            int r3 = com.google.android.gms.internal.drive.zznd.zzj(r9, r5)
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r10, r5)
            if (r3 == r4) goto L_0x01b6
            goto L_0x01ba
        L_0x00d1:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r10, r5)
            boolean r3 = com.google.android.gms.internal.drive.zzmh.zzd((java.lang.Object) r3, (java.lang.Object) r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01ba
        L_0x00e7:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r10, r5)
            boolean r3 = com.google.android.gms.internal.drive.zzmh.zzd((java.lang.Object) r3, (java.lang.Object) r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01ba
        L_0x00fd:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r10, r5)
            boolean r3 = com.google.android.gms.internal.drive.zzmh.zzd((java.lang.Object) r3, (java.lang.Object) r4)
            if (r3 != 0) goto L_0x01b6
            goto L_0x01ba
        L_0x0113:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            boolean r3 = com.google.android.gms.internal.drive.zznd.zzl(r9, r5)
            boolean r4 = com.google.android.gms.internal.drive.zznd.zzl(r10, r5)
            if (r3 == r4) goto L_0x01b6
            goto L_0x01ba
        L_0x0125:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            int r3 = com.google.android.gms.internal.drive.zznd.zzj(r9, r5)
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r10, r5)
            if (r3 == r4) goto L_0x01b6
            goto L_0x01ba
        L_0x0137:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            long r3 = com.google.android.gms.internal.drive.zznd.zzk(r9, r5)
            long r5 = com.google.android.gms.internal.drive.zznd.zzk(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x01b6
            goto L_0x01ba
        L_0x014b:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            int r3 = com.google.android.gms.internal.drive.zznd.zzj(r9, r5)
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r10, r5)
            if (r3 == r4) goto L_0x01b6
            goto L_0x01ba
        L_0x015c:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            long r3 = com.google.android.gms.internal.drive.zznd.zzk(r9, r5)
            long r5 = com.google.android.gms.internal.drive.zznd.zzk(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x01b6
            goto L_0x01ba
        L_0x016f:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            long r3 = com.google.android.gms.internal.drive.zznd.zzk(r9, r5)
            long r5 = com.google.android.gms.internal.drive.zznd.zzk(r10, r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x01b6
            goto L_0x01ba
        L_0x0182:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            float r3 = com.google.android.gms.internal.drive.zznd.zzm(r9, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            float r4 = com.google.android.gms.internal.drive.zznd.zzm(r10, r5)
            int r4 = java.lang.Float.floatToIntBits(r4)
            if (r3 == r4) goto L_0x01b6
            goto L_0x01ba
        L_0x019b:
            boolean r3 = r8.zzc(r9, r10, r2)
            if (r3 == 0) goto L_0x01ba
            double r3 = com.google.android.gms.internal.drive.zznd.zzn(r9, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            double r5 = com.google.android.gms.internal.drive.zznd.zzn(r10, r5)
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x01b6
            goto L_0x01ba
        L_0x01b6:
            int r2 = r2 + 3
            goto L_0x0005
        L_0x01ba:
            return r1
        L_0x01bb:
            com.google.android.gms.internal.drive.zzmx<?, ?> r0 = r8.zzur
            java.lang.Object r0 = r0.zzr(r9)
            com.google.android.gms.internal.drive.zzmx<?, ?> r2 = r8.zzur
            java.lang.Object r2 = r2.zzr(r10)
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x01ce
            return r1
        L_0x01ce:
            boolean r0 = r8.zzui
            if (r0 == 0) goto L_0x01e3
            com.google.android.gms.internal.drive.zzjy<?> r0 = r8.zzus
            com.google.android.gms.internal.drive.zzkb r9 = r0.zzb(r9)
            com.google.android.gms.internal.drive.zzjy<?> r0 = r8.zzus
            com.google.android.gms.internal.drive.zzkb r10 = r0.zzb(r10)
            boolean r9 = r9.equals(r10)
            return r9
        L_0x01e3:
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.equals(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003a, code lost:
        r2 = r2 * 53;
        r3 = zzh(r9, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0040, code lost:
        r3 = com.google.android.gms.internal.drive.zzkm.zzu(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004b, code lost:
        r2 = r2 * 53;
        r3 = zzg(r9, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0051, code lost:
        r2 = r2 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0076, code lost:
        r2 = r2 * 53;
        r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008a, code lost:
        r2 = r2 * 53;
        r3 = ((java.lang.String) com.google.android.gms.internal.drive.zznd.zzo(r9, r5)).hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a3, code lost:
        r3 = com.google.android.gms.internal.drive.zzkm.zze(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d9, code lost:
        r3 = java.lang.Float.floatToIntBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00eb, code lost:
        r3 = java.lang.Double.doubleToLongBits(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00f5, code lost:
        if (r3 != null) goto L_0x00f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00f7, code lost:
        r7 = r3.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00fb, code lost:
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0113, code lost:
        if (r3 != null) goto L_0x00f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x012b, code lost:
        r1 = r1 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0026, code lost:
        r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5);
        r2 = r2 * 53;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002c, code lost:
        r3 = r3.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0030, code lost:
        r2 = r3 + r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int hashCode(T r9) {
        /*
            r8 = this;
            int[] r0 = r8.zzud
            int r0 = r0.length
            r1 = 0
            r2 = r1
        L_0x0005:
            if (r1 >= r0) goto L_0x012f
            int r3 = r8.zzas(r1)
            int[] r4 = r8.zzud
            r4 = r4[r1]
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r3
            long r5 = (long) r5
            r7 = 267386880(0xff00000, float:2.3665827E-29)
            r3 = r3 & r7
            int r3 = r3 >>> 20
            r7 = 37
            switch(r3) {
                case 0: goto L_0x0124;
                case 1: goto L_0x011d;
                case 2: goto L_0x00ff;
                case 3: goto L_0x00ff;
                case 4: goto L_0x0107;
                case 5: goto L_0x00ff;
                case 6: goto L_0x0107;
                case 7: goto L_0x0116;
                case 8: goto L_0x008a;
                case 9: goto L_0x010f;
                case 10: goto L_0x0076;
                case 11: goto L_0x0107;
                case 12: goto L_0x0107;
                case 13: goto L_0x0107;
                case 14: goto L_0x00ff;
                case 15: goto L_0x0107;
                case 16: goto L_0x00ff;
                case 17: goto L_0x00f1;
                case 18: goto L_0x0076;
                case 19: goto L_0x0076;
                case 20: goto L_0x0076;
                case 21: goto L_0x0076;
                case 22: goto L_0x0076;
                case 23: goto L_0x0076;
                case 24: goto L_0x0076;
                case 25: goto L_0x0076;
                case 26: goto L_0x0076;
                case 27: goto L_0x0076;
                case 28: goto L_0x0076;
                case 29: goto L_0x0076;
                case 30: goto L_0x0076;
                case 31: goto L_0x0076;
                case 32: goto L_0x0076;
                case 33: goto L_0x0076;
                case 34: goto L_0x0076;
                case 35: goto L_0x0076;
                case 36: goto L_0x0076;
                case 37: goto L_0x0076;
                case 38: goto L_0x0076;
                case 39: goto L_0x0076;
                case 40: goto L_0x0076;
                case 41: goto L_0x0076;
                case 42: goto L_0x0076;
                case 43: goto L_0x0076;
                case 44: goto L_0x0076;
                case 45: goto L_0x0076;
                case 46: goto L_0x0076;
                case 47: goto L_0x0076;
                case 48: goto L_0x0076;
                case 49: goto L_0x0076;
                case 50: goto L_0x0076;
                case 51: goto L_0x00df;
                case 52: goto L_0x00cd;
                case 53: goto L_0x00c5;
                case 54: goto L_0x00bd;
                case 55: goto L_0x00b6;
                case 56: goto L_0x00af;
                case 57: goto L_0x00a8;
                case 58: goto L_0x0097;
                case 59: goto L_0x0084;
                case 60: goto L_0x007d;
                case 61: goto L_0x0070;
                case 62: goto L_0x0069;
                case 63: goto L_0x0062;
                case 64: goto L_0x005b;
                case 65: goto L_0x0054;
                case 66: goto L_0x0045;
                case 67: goto L_0x0034;
                case 68: goto L_0x0020;
                default: goto L_0x001e;
            }
        L_0x001e:
            goto L_0x012b
        L_0x0020:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
        L_0x0026:
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            int r2 = r2 * 53
        L_0x002c:
            int r3 = r3.hashCode()
        L_0x0030:
            int r3 = r3 + r2
            r2 = r3
            goto L_0x012b
        L_0x0034:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
        L_0x003a:
            int r2 = r2 * 53
            long r3 = zzh(r9, r5)
        L_0x0040:
            int r3 = com.google.android.gms.internal.drive.zzkm.zzu(r3)
            goto L_0x0030
        L_0x0045:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
        L_0x004b:
            int r2 = r2 * 53
            int r3 = zzg(r9, r5)
        L_0x0051:
            int r2 = r2 + r3
            goto L_0x012b
        L_0x0054:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x003a
        L_0x005b:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x004b
        L_0x0062:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x004b
        L_0x0069:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x004b
        L_0x0070:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
        L_0x0076:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            goto L_0x002c
        L_0x007d:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x0026
        L_0x0084:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
        L_0x008a:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x0030
        L_0x0097:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            int r2 = r2 * 53
            boolean r3 = zzi(r9, r5)
        L_0x00a3:
            int r3 = com.google.android.gms.internal.drive.zzkm.zze((boolean) r3)
            goto L_0x0030
        L_0x00a8:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x004b
        L_0x00af:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x003a
        L_0x00b6:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x004b
        L_0x00bd:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x003a
        L_0x00c5:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            goto L_0x003a
        L_0x00cd:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            int r2 = r2 * 53
            float r3 = zzf(r9, r5)
        L_0x00d9:
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x0030
        L_0x00df:
            boolean r3 = r8.zza(r9, (int) r4, (int) r1)
            if (r3 == 0) goto L_0x012b
            int r2 = r2 * 53
            double r3 = zze(r9, r5)
        L_0x00eb:
            long r3 = java.lang.Double.doubleToLongBits(r3)
            goto L_0x0040
        L_0x00f1:
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            if (r3 == 0) goto L_0x00fb
        L_0x00f7:
            int r7 = r3.hashCode()
        L_0x00fb:
            int r2 = r2 * 53
            int r2 = r2 + r7
            goto L_0x012b
        L_0x00ff:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.drive.zznd.zzk(r9, r5)
            goto L_0x0040
        L_0x0107:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.drive.zznd.zzj(r9, r5)
            goto L_0x0051
        L_0x010f:
            java.lang.Object r3 = com.google.android.gms.internal.drive.zznd.zzo(r9, r5)
            if (r3 == 0) goto L_0x00fb
            goto L_0x00f7
        L_0x0116:
            int r2 = r2 * 53
            boolean r3 = com.google.android.gms.internal.drive.zznd.zzl(r9, r5)
            goto L_0x00a3
        L_0x011d:
            int r2 = r2 * 53
            float r3 = com.google.android.gms.internal.drive.zznd.zzm(r9, r5)
            goto L_0x00d9
        L_0x0124:
            int r2 = r2 * 53
            double r3 = com.google.android.gms.internal.drive.zznd.zzn(r9, r5)
            goto L_0x00eb
        L_0x012b:
            int r1 = r1 + 3
            goto L_0x0005
        L_0x012f:
            int r2 = r2 * 53
            com.google.android.gms.internal.drive.zzmx<?, ?> r0 = r8.zzur
            java.lang.Object r0 = r0.zzr(r9)
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            boolean r1 = r8.zzui
            if (r1 == 0) goto L_0x014d
            int r0 = r0 * 53
            com.google.android.gms.internal.drive.zzjy<?> r1 = r8.zzus
            com.google.android.gms.internal.drive.zzkb r9 = r1.zzb(r9)
            int r9 = r9.hashCode()
            int r0 = r0 + r9
        L_0x014d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.hashCode(java.lang.Object):int");
    }

    public final T newInstance() {
        return this.zzup.newInstance(this.zzuh);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0057, code lost:
        com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, r2, com.google.android.gms.internal.drive.zznd.zzk(r8, r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005e, code lost:
        zzb(r7, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0069, code lost:
        com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, r2, com.google.android.gms.internal.drive.zznd.zzj(r8, r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0093, code lost:
        com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, r2, com.google.android.gms.internal.drive.zznd.zzo(r8, r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f1, code lost:
        r0 = r0 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002b, code lost:
        com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, r2, com.google.android.gms.internal.drive.zznd.zzo(r8, r2));
        zzb(r7, r4, r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzc(T r7, T r8) {
        /*
            r6 = this;
            r8.getClass()
            r0 = 0
        L_0x0004:
            int[] r1 = r6.zzud
            int r1 = r1.length
            if (r0 >= r1) goto L_0x00f5
            int r1 = r6.zzas(r0)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r1
            long r2 = (long) r2
            int[] r4 = r6.zzud
            r4 = r4[r0]
            r5 = 267386880(0xff00000, float:2.3665827E-29)
            r1 = r1 & r5
            int r1 = r1 >>> 20
            switch(r1) {
                case 0: goto L_0x00e2;
                case 1: goto L_0x00d3;
                case 2: goto L_0x00cc;
                case 3: goto L_0x00c5;
                case 4: goto L_0x00be;
                case 5: goto L_0x00b7;
                case 6: goto L_0x00b0;
                case 7: goto L_0x00a2;
                case 8: goto L_0x009b;
                case 9: goto L_0x004c;
                case 10: goto L_0x008d;
                case 11: goto L_0x0086;
                case 12: goto L_0x007f;
                case 13: goto L_0x0078;
                case 14: goto L_0x0071;
                case 15: goto L_0x0063;
                case 16: goto L_0x0051;
                case 17: goto L_0x004c;
                case 18: goto L_0x0045;
                case 19: goto L_0x0045;
                case 20: goto L_0x0045;
                case 21: goto L_0x0045;
                case 22: goto L_0x0045;
                case 23: goto L_0x0045;
                case 24: goto L_0x0045;
                case 25: goto L_0x0045;
                case 26: goto L_0x0045;
                case 27: goto L_0x0045;
                case 28: goto L_0x0045;
                case 29: goto L_0x0045;
                case 30: goto L_0x0045;
                case 31: goto L_0x0045;
                case 32: goto L_0x0045;
                case 33: goto L_0x0045;
                case 34: goto L_0x0045;
                case 35: goto L_0x0045;
                case 36: goto L_0x0045;
                case 37: goto L_0x0045;
                case 38: goto L_0x0045;
                case 39: goto L_0x0045;
                case 40: goto L_0x0045;
                case 41: goto L_0x0045;
                case 42: goto L_0x0045;
                case 43: goto L_0x0045;
                case 44: goto L_0x0045;
                case 45: goto L_0x0045;
                case 46: goto L_0x0045;
                case 47: goto L_0x0045;
                case 48: goto L_0x0045;
                case 49: goto L_0x0045;
                case 50: goto L_0x003e;
                case 51: goto L_0x0037;
                case 52: goto L_0x0037;
                case 53: goto L_0x0037;
                case 54: goto L_0x0037;
                case 55: goto L_0x0037;
                case 56: goto L_0x0037;
                case 57: goto L_0x0037;
                case 58: goto L_0x0037;
                case 59: goto L_0x0037;
                case 60: goto L_0x0020;
                case 61: goto L_0x0025;
                case 62: goto L_0x0025;
                case 63: goto L_0x0025;
                case 64: goto L_0x0025;
                case 65: goto L_0x0025;
                case 66: goto L_0x0025;
                case 67: goto L_0x0025;
                case 68: goto L_0x0020;
                default: goto L_0x001e;
            }
        L_0x001e:
            goto L_0x00f1
        L_0x0020:
            r6.zzb(r7, r8, (int) r0)
            goto L_0x00f1
        L_0x0025:
            boolean r1 = r6.zza(r8, (int) r4, (int) r0)
            if (r1 == 0) goto L_0x00f1
        L_0x002b:
            java.lang.Object r1 = com.google.android.gms.internal.drive.zznd.zzo(r8, r2)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, (long) r2, (java.lang.Object) r1)
            r6.zzb(r7, (int) r4, (int) r0)
            goto L_0x00f1
        L_0x0037:
            boolean r1 = r6.zza(r8, (int) r4, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x002b
        L_0x003e:
            com.google.android.gms.internal.drive.zzll r1 = r6.zzut
            com.google.android.gms.internal.drive.zzmh.zza((com.google.android.gms.internal.drive.zzll) r1, r7, r8, (long) r2)
            goto L_0x00f1
        L_0x0045:
            com.google.android.gms.internal.drive.zzla r1 = r6.zzuq
            r1.zza(r7, r8, r2)
            goto L_0x00f1
        L_0x004c:
            r6.zza(r7, r8, (int) r0)
            goto L_0x00f1
        L_0x0051:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
        L_0x0057:
            long r4 = com.google.android.gms.internal.drive.zznd.zzk(r8, r2)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, (long) r2, (long) r4)
        L_0x005e:
            r6.zzb(r7, (int) r0)
            goto L_0x00f1
        L_0x0063:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
        L_0x0069:
            int r1 = com.google.android.gms.internal.drive.zznd.zzj(r8, r2)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, (long) r2, (int) r1)
            goto L_0x005e
        L_0x0071:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0057
        L_0x0078:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0069
        L_0x007f:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0069
        L_0x0086:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0069
        L_0x008d:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
        L_0x0093:
            java.lang.Object r1 = com.google.android.gms.internal.drive.zznd.zzo(r8, r2)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, (long) r2, (java.lang.Object) r1)
            goto L_0x005e
        L_0x009b:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0093
        L_0x00a2:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            boolean r1 = com.google.android.gms.internal.drive.zznd.zzl(r8, r2)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, (long) r2, (boolean) r1)
            goto L_0x005e
        L_0x00b0:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0069
        L_0x00b7:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0057
        L_0x00be:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0069
        L_0x00c5:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0057
        L_0x00cc:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            goto L_0x0057
        L_0x00d3:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            float r1 = com.google.android.gms.internal.drive.zznd.zzm(r8, r2)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, (long) r2, (float) r1)
            goto L_0x005e
        L_0x00e2:
            boolean r1 = r6.zza(r8, (int) r0)
            if (r1 == 0) goto L_0x00f1
            double r4 = com.google.android.gms.internal.drive.zznd.zzn(r8, r2)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r7, (long) r2, (double) r4)
            goto L_0x005e
        L_0x00f1:
            int r0 = r0 + 3
            goto L_0x0004
        L_0x00f5:
            boolean r0 = r6.zzuk
            if (r0 != 0) goto L_0x0107
            com.google.android.gms.internal.drive.zzmx<?, ?> r0 = r6.zzur
            com.google.android.gms.internal.drive.zzmh.zza(r0, r7, r8)
            boolean r0 = r6.zzui
            if (r0 == 0) goto L_0x0107
            com.google.android.gms.internal.drive.zzjy<?> r0 = r6.zzus
            com.google.android.gms.internal.drive.zzmh.zza(r0, r7, r8)
        L_0x0107:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zzc(java.lang.Object, java.lang.Object):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x01f1, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0202, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0213, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0224, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0235, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0247, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0259, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x026b, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x027d, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x037f, code lost:
        r3 = com.google.android.gms.internal.drive.zzjr.zzc(r3, (com.google.android.gms.internal.drive.zzjc) r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0420, code lost:
        r12 = r12 + 3;
        r3 = 267386880;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x048a, code lost:
        if (zza(r1, r15, r4) != false) goto L_0x048c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x048c, code lost:
        r6 = com.google.android.gms.internal.drive.zzjr.zzc(r15, (com.google.android.gms.internal.drive.zzlq) r2.getObject(r1, r9), zzap(r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x049a, code lost:
        r5 = r5 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x049d, code lost:
        r9 = false;
        r13 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x04ae, code lost:
        r6 = com.google.android.gms.internal.drive.zzjr.zzf(r15, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x04bd, code lost:
        r6 = com.google.android.gms.internal.drive.zzjr.zzi(r15, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x04c6, code lost:
        if (zza(r1, r15, r4) != false) goto L_0x04c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x04c8, code lost:
        r6 = com.google.android.gms.internal.drive.zzjr.zzh(r15, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x04d3, code lost:
        if (zza(r1, r15, r4) != false) goto L_0x04d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x04d5, code lost:
        r8 = com.google.android.gms.internal.drive.zzjr.zzk(r15, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x04da, code lost:
        r5 = r5 + r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x04e6, code lost:
        r6 = com.google.android.gms.internal.drive.zzjr.zzl(r15, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x04f5, code lost:
        r6 = com.google.android.gms.internal.drive.zzjr.zzh(r15, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x04fe, code lost:
        if (zza(r1, r15, r4) != false) goto L_0x0500;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x0500, code lost:
        r6 = r2.getObject(r1, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x0504, code lost:
        r6 = com.google.android.gms.internal.drive.zzjr.zzc(r15, (com.google.android.gms.internal.drive.zzjc) r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x050f, code lost:
        if (zza(r1, r15, r4) != false) goto L_0x0511;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x0511, code lost:
        r6 = com.google.android.gms.internal.drive.zzmh.zzc(r15, r2.getObject(r1, r9), zzap(r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x051d, code lost:
        r5 = r5 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:0x052c, code lost:
        if ((r6 instanceof com.google.android.gms.internal.drive.zzjc) != false) goto L_0x0504;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x052f, code lost:
        r6 = com.google.android.gms.internal.drive.zzjr.zzb(r15, (java.lang.String) r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x05d6, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x05d8, code lost:
        r2.putInt(r1, (long) r8, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x05dc, code lost:
        r5 = A.a.i(r6, com.google.android.gms.internal.drive.zzjr.zzab(r15), r6, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x05f4, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:309:0x0605, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x0616, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:317:0x0627, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:321:0x0638, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:325:0x0649, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:329:0x065a, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:333:0x066c, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:0x067e, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:341:0x0690, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:345:0x06a2, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:349:0x06b4, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:353:0x06c6, code lost:
        if (r0.zzul != false) goto L_0x05d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:355:0x06d5, code lost:
        r5 = r5 + r6;
        r6 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:370:0x0780, code lost:
        if ((r12 & r18) != 0) goto L_0x048c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:378:0x079a, code lost:
        if ((r12 & r18) != 0) goto L_0x04c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ba, code lost:
        r3 = com.google.android.gms.internal.drive.zzjr.zzc(r3, (com.google.android.gms.internal.drive.zzjc) r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:380:0x07a0, code lost:
        if ((r12 & r18) != 0) goto L_0x04d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:388:0x07ba, code lost:
        if ((r12 & r18) != 0) goto L_0x0500;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:390:0x07c0, code lost:
        if ((r12 & r18) != 0) goto L_0x0511;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:394:0x07ce, code lost:
        if ((r6 instanceof com.google.android.gms.internal.drive.zzjc) != false) goto L_0x0504;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:404:0x07f7, code lost:
        r5 = r5 + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:422:0x084e, code lost:
        r4 = r4 + 3;
        r11 = r8;
        r8 = r6;
        r6 = r9;
        r9 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0191, code lost:
        r13 = A.a.i(r4, r3, r4, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01a5, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01a7, code lost:
        r2.putInt(r1, (long) r14, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01ab, code lost:
        r3 = com.google.android.gms.internal.drive.zzjr.zzab(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01be, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01cf, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01e0, code lost:
        if (r0.zzul != false) goto L_0x01a7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzn(T r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            boolean r2 = r0.zzuk
            r3 = 267386880(0xff00000, float:2.3665827E-29)
            r6 = 0
            r7 = 1048575(0xfffff, float:1.469367E-39)
            r8 = 1
            r9 = 0
            r11 = 0
            if (r2 == 0) goto L_0x042e
            sun.misc.Unsafe r2 = zzuc
            r12 = r11
            r13 = r12
        L_0x0016:
            int[] r14 = r0.zzud
            int r14 = r14.length
            if (r12 >= r14) goto L_0x0426
            int r14 = r0.zzas(r12)
            r15 = r14 & r3
            int r15 = r15 >>> 20
            int[] r3 = r0.zzud
            r3 = r3[r12]
            r14 = r14 & r7
            long r4 = (long) r14
            com.google.android.gms.internal.drive.zzke r14 = com.google.android.gms.internal.drive.zzke.DOUBLE_LIST_PACKED
            int r14 = r14.id()
            if (r15 < r14) goto L_0x0041
            com.google.android.gms.internal.drive.zzke r14 = com.google.android.gms.internal.drive.zzke.SINT64_LIST_PACKED
            int r14 = r14.id()
            if (r15 > r14) goto L_0x0041
            int[] r14 = r0.zzud
            int r17 = r12 + 2
            r14 = r14[r17]
            r14 = r14 & r7
            goto L_0x0042
        L_0x0041:
            r14 = r11
        L_0x0042:
            switch(r15) {
                case 0: goto L_0x0412;
                case 1: goto L_0x0406;
                case 2: goto L_0x03f6;
                case 3: goto L_0x03e6;
                case 4: goto L_0x03d6;
                case 5: goto L_0x03ca;
                case 6: goto L_0x03be;
                case 7: goto L_0x03b2;
                case 8: goto L_0x039b;
                case 9: goto L_0x0387;
                case 10: goto L_0x0375;
                case 11: goto L_0x0365;
                case 12: goto L_0x0355;
                case 13: goto L_0x0349;
                case 14: goto L_0x033d;
                case 15: goto L_0x032d;
                case 16: goto L_0x031d;
                case 17: goto L_0x0307;
                case 18: goto L_0x0295;
                case 19: goto L_0x029f;
                case 20: goto L_0x02fd;
                case 21: goto L_0x02f3;
                case 22: goto L_0x02e9;
                case 23: goto L_0x0295;
                case 24: goto L_0x029f;
                case 25: goto L_0x02df;
                case 26: goto L_0x02d5;
                case 27: goto L_0x02c7;
                case 28: goto L_0x02bd;
                case 29: goto L_0x02b3;
                case 30: goto L_0x02a9;
                case 31: goto L_0x029f;
                case 32: goto L_0x0295;
                case 33: goto L_0x028b;
                case 34: goto L_0x0281;
                case 35: goto L_0x026f;
                case 36: goto L_0x025d;
                case 37: goto L_0x024b;
                case 38: goto L_0x0239;
                case 39: goto L_0x0227;
                case 40: goto L_0x0216;
                case 41: goto L_0x0205;
                case 42: goto L_0x01f4;
                case 43: goto L_0x01e3;
                case 44: goto L_0x01d2;
                case 45: goto L_0x01c1;
                case 46: goto L_0x01b0;
                case 47: goto L_0x0197;
                case 48: goto L_0x0179;
                case 49: goto L_0x016b;
                case 50: goto L_0x015b;
                case 51: goto L_0x014d;
                case 52: goto L_0x0141;
                case 53: goto L_0x0131;
                case 54: goto L_0x0121;
                case 55: goto L_0x0111;
                case 56: goto L_0x0105;
                case 57: goto L_0x00f9;
                case 58: goto L_0x00ed;
                case 59: goto L_0x00d6;
                case 60: goto L_0x00c1;
                case 61: goto L_0x00b0;
                case 62: goto L_0x00a1;
                case 63: goto L_0x0092;
                case 64: goto L_0x0087;
                case 65: goto L_0x007c;
                case 66: goto L_0x006d;
                case 67: goto L_0x005e;
                case 68: goto L_0x0047;
                default: goto L_0x0045;
            }
        L_0x0045:
            goto L_0x0420
        L_0x0047:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
            com.google.android.gms.internal.drive.zzlq r4 = (com.google.android.gms.internal.drive.zzlq) r4
            com.google.android.gms.internal.drive.zzmf r5 = r0.zzap(r12)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzc(r3, r4, r5)
        L_0x005b:
            int r13 = r13 + r3
            goto L_0x0420
        L_0x005e:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            long r4 = zzh(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzf((int) r3, (long) r4)
            goto L_0x005b
        L_0x006d:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            int r4 = zzg(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzi(r3, r4)
            goto L_0x005b
        L_0x007c:
            boolean r4 = r0.zza(r1, (int) r3, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzh((int) r3, (long) r9)
            goto L_0x005b
        L_0x0087:
            boolean r4 = r0.zza(r1, (int) r3, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzk(r3, r11)
            goto L_0x005b
        L_0x0092:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            int r4 = zzg(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzl(r3, r4)
            goto L_0x005b
        L_0x00a1:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            int r4 = zzg(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzh((int) r3, (int) r4)
            goto L_0x005b
        L_0x00b0:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
        L_0x00ba:
            com.google.android.gms.internal.drive.zzjc r4 = (com.google.android.gms.internal.drive.zzjc) r4
            int r3 = com.google.android.gms.internal.drive.zzjr.zzc((int) r3, (com.google.android.gms.internal.drive.zzjc) r4)
            goto L_0x005b
        L_0x00c1:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
            com.google.android.gms.internal.drive.zzmf r5 = r0.zzap(r12)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzc((int) r3, (java.lang.Object) r4, (com.google.android.gms.internal.drive.zzmf) r5)
        L_0x00d3:
            int r13 = r13 + r3
            goto L_0x0420
        L_0x00d6:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.drive.zzjc
            if (r5 == 0) goto L_0x00e5
            goto L_0x00ba
        L_0x00e5:
            java.lang.String r4 = (java.lang.String) r4
            int r3 = com.google.android.gms.internal.drive.zzjr.zzb((int) r3, (java.lang.String) r4)
            goto L_0x005b
        L_0x00ed:
            boolean r4 = r0.zza(r1, (int) r3, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzc((int) r3, (boolean) r8)
            goto L_0x005b
        L_0x00f9:
            boolean r4 = r0.zza(r1, (int) r3, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzj(r3, r11)
            goto L_0x005b
        L_0x0105:
            boolean r4 = r0.zza(r1, (int) r3, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzg((int) r3, (long) r9)
            goto L_0x005b
        L_0x0111:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            int r4 = zzg(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzg((int) r3, (int) r4)
            goto L_0x005b
        L_0x0121:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            long r4 = zzh(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zze((int) r3, (long) r4)
            goto L_0x005b
        L_0x0131:
            boolean r14 = r0.zza(r1, (int) r3, (int) r12)
            if (r14 == 0) goto L_0x0420
            long r4 = zzh(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzd((int) r3, (long) r4)
            goto L_0x005b
        L_0x0141:
            boolean r4 = r0.zza(r1, (int) r3, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzb((int) r3, (float) r6)
            goto L_0x005b
        L_0x014d:
            boolean r4 = r0.zza(r1, (int) r3, (int) r12)
            if (r4 == 0) goto L_0x0420
            r4 = 0
            int r3 = com.google.android.gms.internal.drive.zzjr.zzb((int) r3, (double) r4)
            goto L_0x005b
        L_0x015b:
            com.google.android.gms.internal.drive.zzll r14 = r0.zzut
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
            java.lang.Object r5 = r0.zzaq(r12)
            int r3 = r14.zzb(r3, r4, r5)
            goto L_0x00d3
        L_0x016b:
            java.util.List r4 = zzd(r1, r4)
            com.google.android.gms.internal.drive.zzmf r5 = r0.zzap(r12)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzd(r3, r4, r5)
            goto L_0x00d3
        L_0x0179:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzc(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x018d
            long r14 = (long) r14
            r2.putInt(r1, r14, r4)
        L_0x018d:
            int r3 = com.google.android.gms.internal.drive.zzjr.zzab(r3)
        L_0x0191:
            int r13 = A.a.i(r4, r3, r4, r13)
            goto L_0x0420
        L_0x0197:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzg((java.util.List<java.lang.Integer>) r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
        L_0x01a7:
            long r14 = (long) r14
            r2.putInt(r1, r14, r4)
        L_0x01ab:
            int r3 = com.google.android.gms.internal.drive.zzjr.zzab(r3)
            goto L_0x0191
        L_0x01b0:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzi(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x01c1:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzh(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x01d2:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzd(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x01e3:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzf((java.util.List<java.lang.Integer>) r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x01f4:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzj(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x0205:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzh(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x0216:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzi(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x0227:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zze(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x0239:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzb(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x024b:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zza(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x025d:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzh(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x026f:
            java.lang.Object r4 = r2.getObject(r1, r4)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.drive.zzmh.zzi(r4)
            if (r4 <= 0) goto L_0x0420
            boolean r5 = r0.zzul
            if (r5 == 0) goto L_0x01ab
            goto L_0x01a7
        L_0x0281:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzq(r3, r4, r11)
            goto L_0x00d3
        L_0x028b:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzu(r3, r4, r11)
            goto L_0x00d3
        L_0x0295:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzw(r3, r4, r11)
            goto L_0x00d3
        L_0x029f:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzv(r3, r4, r11)
            goto L_0x00d3
        L_0x02a9:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzr(r3, r4, r11)
            goto L_0x00d3
        L_0x02b3:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzt(r3, r4, r11)
            goto L_0x00d3
        L_0x02bd:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzd((int) r3, (java.util.List<com.google.android.gms.internal.drive.zzjc>) r4)
            goto L_0x00d3
        L_0x02c7:
            java.util.List r4 = zzd(r1, r4)
            com.google.android.gms.internal.drive.zzmf r5 = r0.zzap(r12)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzc((int) r3, (java.util.List<?>) r4, (com.google.android.gms.internal.drive.zzmf) r5)
            goto L_0x00d3
        L_0x02d5:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzc(r3, r4)
            goto L_0x00d3
        L_0x02df:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzx(r3, r4, r11)
            goto L_0x00d3
        L_0x02e9:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzs(r3, r4, r11)
            goto L_0x00d3
        L_0x02f3:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzp(r3, r4, r11)
            goto L_0x00d3
        L_0x02fd:
            java.util.List r4 = zzd(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzo(r3, r4, r11)
            goto L_0x00d3
        L_0x0307:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
            com.google.android.gms.internal.drive.zzlq r4 = (com.google.android.gms.internal.drive.zzlq) r4
            com.google.android.gms.internal.drive.zzmf r5 = r0.zzap(r12)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzc(r3, r4, r5)
            goto L_0x005b
        L_0x031d:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            long r4 = com.google.android.gms.internal.drive.zznd.zzk(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzf((int) r3, (long) r4)
            goto L_0x005b
        L_0x032d:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzi(r3, r4)
            goto L_0x005b
        L_0x033d:
            boolean r4 = r0.zza(r1, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzh((int) r3, (long) r9)
            goto L_0x005b
        L_0x0349:
            boolean r4 = r0.zza(r1, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzk(r3, r11)
            goto L_0x005b
        L_0x0355:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzl(r3, r4)
            goto L_0x005b
        L_0x0365:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzh((int) r3, (int) r4)
            goto L_0x005b
        L_0x0375:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
        L_0x037f:
            com.google.android.gms.internal.drive.zzjc r4 = (com.google.android.gms.internal.drive.zzjc) r4
            int r3 = com.google.android.gms.internal.drive.zzjr.zzc((int) r3, (com.google.android.gms.internal.drive.zzjc) r4)
            goto L_0x005b
        L_0x0387:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
            com.google.android.gms.internal.drive.zzmf r5 = r0.zzap(r12)
            int r3 = com.google.android.gms.internal.drive.zzmh.zzc((int) r3, (java.lang.Object) r4, (com.google.android.gms.internal.drive.zzmf) r5)
            goto L_0x00d3
        L_0x039b:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            java.lang.Object r4 = com.google.android.gms.internal.drive.zznd.zzo(r1, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.drive.zzjc
            if (r5 == 0) goto L_0x03aa
            goto L_0x037f
        L_0x03aa:
            java.lang.String r4 = (java.lang.String) r4
            int r3 = com.google.android.gms.internal.drive.zzjr.zzb((int) r3, (java.lang.String) r4)
            goto L_0x005b
        L_0x03b2:
            boolean r4 = r0.zza(r1, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzc((int) r3, (boolean) r8)
            goto L_0x005b
        L_0x03be:
            boolean r4 = r0.zza(r1, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzj(r3, r11)
            goto L_0x005b
        L_0x03ca:
            boolean r4 = r0.zza(r1, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzg((int) r3, (long) r9)
            goto L_0x005b
        L_0x03d6:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            int r4 = com.google.android.gms.internal.drive.zznd.zzj(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzg((int) r3, (int) r4)
            goto L_0x005b
        L_0x03e6:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            long r4 = com.google.android.gms.internal.drive.zznd.zzk(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zze((int) r3, (long) r4)
            goto L_0x005b
        L_0x03f6:
            boolean r14 = r0.zza(r1, (int) r12)
            if (r14 == 0) goto L_0x0420
            long r4 = com.google.android.gms.internal.drive.zznd.zzk(r1, r4)
            int r3 = com.google.android.gms.internal.drive.zzjr.zzd((int) r3, (long) r4)
            goto L_0x005b
        L_0x0406:
            boolean r4 = r0.zza(r1, (int) r12)
            if (r4 == 0) goto L_0x0420
            int r3 = com.google.android.gms.internal.drive.zzjr.zzb((int) r3, (float) r6)
            goto L_0x005b
        L_0x0412:
            boolean r4 = r0.zza(r1, (int) r12)
            if (r4 == 0) goto L_0x0420
            r4 = 0
            int r3 = com.google.android.gms.internal.drive.zzjr.zzb((int) r3, (double) r4)
            goto L_0x005b
        L_0x0420:
            int r12 = r12 + 3
            r3 = 267386880(0xff00000, float:2.3665827E-29)
            goto L_0x0016
        L_0x0426:
            com.google.android.gms.internal.drive.zzmx<?, ?> r2 = r0.zzur
            int r1 = zza(r2, r1)
            int r13 = r13 + r1
            return r13
        L_0x042e:
            sun.misc.Unsafe r2 = zzuc
            r3 = -1
            r4 = r11
            r5 = r4
            r12 = r5
        L_0x0434:
            int[] r13 = r0.zzud
            int r13 = r13.length
            if (r4 >= r13) goto L_0x0856
            int r13 = r0.zzas(r4)
            int[] r14 = r0.zzud
            r15 = r14[r4]
            r16 = 267386880(0xff00000, float:2.3665827E-29)
            r17 = r13 & r16
            int r6 = r17 >>> 20
            r11 = 17
            if (r6 > r11) goto L_0x045f
            int r11 = r4 + 2
            r11 = r14[r11]
            r14 = r11 & r7
            int r18 = r11 >>> 20
            int r18 = r8 << r18
            if (r14 == r3) goto L_0x045d
            long r8 = (long) r14
            int r12 = r2.getInt(r1, r8)
            r3 = r14
        L_0x045d:
            r8 = r11
            goto L_0x047f
        L_0x045f:
            boolean r8 = r0.zzul
            if (r8 == 0) goto L_0x047d
            com.google.android.gms.internal.drive.zzke r8 = com.google.android.gms.internal.drive.zzke.DOUBLE_LIST_PACKED
            int r8 = r8.id()
            if (r6 < r8) goto L_0x047d
            com.google.android.gms.internal.drive.zzke r8 = com.google.android.gms.internal.drive.zzke.SINT64_LIST_PACKED
            int r8 = r8.id()
            if (r6 > r8) goto L_0x047d
            int[] r8 = r0.zzud
            int r9 = r4 + 2
            r8 = r8[r9]
            r8 = r8 & r7
        L_0x047a:
            r18 = 0
            goto L_0x047f
        L_0x047d:
            r8 = 0
            goto L_0x047a
        L_0x047f:
            r9 = r13 & r7
            long r9 = (long) r9
            switch(r6) {
                case 0: goto L_0x083e;
                case 1: goto L_0x082f;
                case 2: goto L_0x081e;
                case 3: goto L_0x080d;
                case 4: goto L_0x07fc;
                case 5: goto L_0x07eb;
                case 6: goto L_0x07de;
                case 7: goto L_0x07d2;
                case 8: goto L_0x07c4;
                case 9: goto L_0x07be;
                case 10: goto L_0x07b8;
                case 11: goto L_0x07ae;
                case 12: goto L_0x07a4;
                case 13: goto L_0x079e;
                case 14: goto L_0x0798;
                case 15: goto L_0x078e;
                case 16: goto L_0x0784;
                case 17: goto L_0x077e;
                case 18: goto L_0x0771;
                case 19: goto L_0x06f1;
                case 20: goto L_0x0764;
                case 21: goto L_0x0757;
                case 22: goto L_0x074a;
                case 23: goto L_0x06e5;
                case 24: goto L_0x06f1;
                case 25: goto L_0x073e;
                case 26: goto L_0x0732;
                case 27: goto L_0x0722;
                case 28: goto L_0x0716;
                case 29: goto L_0x0709;
                case 30: goto L_0x06fd;
                case 31: goto L_0x06f1;
                case 32: goto L_0x06e5;
                case 33: goto L_0x06d9;
                case 34: goto L_0x06ca;
                case 35: goto L_0x06b8;
                case 36: goto L_0x06a6;
                case 37: goto L_0x0694;
                case 38: goto L_0x0682;
                case 39: goto L_0x0670;
                case 40: goto L_0x065e;
                case 41: goto L_0x064c;
                case 42: goto L_0x063b;
                case 43: goto L_0x062a;
                case 44: goto L_0x0619;
                case 45: goto L_0x0608;
                case 46: goto L_0x05f7;
                case 47: goto L_0x05e6;
                case 48: goto L_0x05c8;
                case 49: goto L_0x05b8;
                case 50: goto L_0x05a8;
                case 51: goto L_0x059a;
                case 52: goto L_0x058d;
                case 53: goto L_0x057d;
                case 54: goto L_0x056d;
                case 55: goto L_0x055d;
                case 56: goto L_0x054f;
                case 57: goto L_0x0543;
                case 58: goto L_0x0537;
                case 59: goto L_0x0520;
                case 60: goto L_0x050b;
                case 61: goto L_0x04fa;
                case 62: goto L_0x04eb;
                case 63: goto L_0x04dc;
                case 64: goto L_0x04cf;
                case 65: goto L_0x04c2;
                case 66: goto L_0x04b3;
                case 67: goto L_0x04a4;
                case 68: goto L_0x0486;
                default: goto L_0x0485;
            }
        L_0x0485:
            goto L_0x049b
        L_0x0486:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
        L_0x048c:
            java.lang.Object r6 = r2.getObject(r1, r9)
            com.google.android.gms.internal.drive.zzlq r6 = (com.google.android.gms.internal.drive.zzlq) r6
            com.google.android.gms.internal.drive.zzmf r8 = r0.zzap(r4)
            int r6 = com.google.android.gms.internal.drive.zzjr.zzc(r15, r6, r8)
        L_0x049a:
            int r5 = r5 + r6
        L_0x049b:
            r6 = 1
        L_0x049c:
            r8 = 0
        L_0x049d:
            r9 = 0
            r10 = 0
            r13 = 0
            goto L_0x084e
        L_0x04a4:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            long r8 = zzh(r1, r9)
        L_0x04ae:
            int r6 = com.google.android.gms.internal.drive.zzjr.zzf((int) r15, (long) r8)
            goto L_0x049a
        L_0x04b3:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            int r6 = zzg(r1, r9)
        L_0x04bd:
            int r6 = com.google.android.gms.internal.drive.zzjr.zzi(r15, r6)
            goto L_0x049a
        L_0x04c2:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
        L_0x04c8:
            r8 = 0
            int r6 = com.google.android.gms.internal.drive.zzjr.zzh((int) r15, (long) r8)
            goto L_0x049a
        L_0x04cf:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
        L_0x04d5:
            r6 = 0
            int r8 = com.google.android.gms.internal.drive.zzjr.zzk(r15, r6)
        L_0x04da:
            int r5 = r5 + r8
            goto L_0x049b
        L_0x04dc:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            int r6 = zzg(r1, r9)
        L_0x04e6:
            int r6 = com.google.android.gms.internal.drive.zzjr.zzl(r15, r6)
            goto L_0x049a
        L_0x04eb:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            int r6 = zzg(r1, r9)
        L_0x04f5:
            int r6 = com.google.android.gms.internal.drive.zzjr.zzh((int) r15, (int) r6)
            goto L_0x049a
        L_0x04fa:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
        L_0x0500:
            java.lang.Object r6 = r2.getObject(r1, r9)
        L_0x0504:
            com.google.android.gms.internal.drive.zzjc r6 = (com.google.android.gms.internal.drive.zzjc) r6
            int r6 = com.google.android.gms.internal.drive.zzjr.zzc((int) r15, (com.google.android.gms.internal.drive.zzjc) r6)
            goto L_0x049a
        L_0x050b:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
        L_0x0511:
            java.lang.Object r6 = r2.getObject(r1, r9)
            com.google.android.gms.internal.drive.zzmf r8 = r0.zzap(r4)
            int r6 = com.google.android.gms.internal.drive.zzmh.zzc((int) r15, (java.lang.Object) r6, (com.google.android.gms.internal.drive.zzmf) r8)
        L_0x051d:
            int r5 = r5 + r6
            goto L_0x049b
        L_0x0520:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            java.lang.Object r6 = r2.getObject(r1, r9)
            boolean r8 = r6 instanceof com.google.android.gms.internal.drive.zzjc
            if (r8 == 0) goto L_0x052f
        L_0x052e:
            goto L_0x0504
        L_0x052f:
            java.lang.String r6 = (java.lang.String) r6
            int r6 = com.google.android.gms.internal.drive.zzjr.zzb((int) r15, (java.lang.String) r6)
            goto L_0x049a
        L_0x0537:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            r6 = 1
            int r8 = com.google.android.gms.internal.drive.zzjr.zzc((int) r15, (boolean) r6)
            goto L_0x04da
        L_0x0543:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            r6 = 0
            int r8 = com.google.android.gms.internal.drive.zzjr.zzj(r15, r6)
            goto L_0x04da
        L_0x054f:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            r8 = 0
            int r6 = com.google.android.gms.internal.drive.zzjr.zzg((int) r15, (long) r8)
            goto L_0x049a
        L_0x055d:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            int r6 = zzg(r1, r9)
            int r6 = com.google.android.gms.internal.drive.zzjr.zzg((int) r15, (int) r6)
            goto L_0x049a
        L_0x056d:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            long r8 = zzh(r1, r9)
            int r6 = com.google.android.gms.internal.drive.zzjr.zze((int) r15, (long) r8)
            goto L_0x049a
        L_0x057d:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            long r8 = zzh(r1, r9)
            int r6 = com.google.android.gms.internal.drive.zzjr.zzd((int) r15, (long) r8)
            goto L_0x049a
        L_0x058d:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            r6 = 0
            int r8 = com.google.android.gms.internal.drive.zzjr.zzb((int) r15, (float) r6)
            goto L_0x04da
        L_0x059a:
            boolean r6 = r0.zza(r1, (int) r15, (int) r4)
            if (r6 == 0) goto L_0x049b
            r8 = 0
            int r6 = com.google.android.gms.internal.drive.zzjr.zzb((int) r15, (double) r8)
            goto L_0x049a
        L_0x05a8:
            com.google.android.gms.internal.drive.zzll r6 = r0.zzut
            java.lang.Object r8 = r2.getObject(r1, r9)
            java.lang.Object r9 = r0.zzaq(r4)
            int r6 = r6.zzb(r15, r8, r9)
            goto L_0x051d
        L_0x05b8:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.drive.zzmf r8 = r0.zzap(r4)
            int r6 = com.google.android.gms.internal.drive.zzmh.zzd(r15, r6, r8)
            goto L_0x051d
        L_0x05c8:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzc(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
        L_0x05d8:
            long r8 = (long) r8
            r2.putInt(r1, r8, r6)
        L_0x05dc:
            int r8 = com.google.android.gms.internal.drive.zzjr.zzab(r15)
            int r5 = A.a.i(r6, r8, r6, r5)
            goto L_0x049b
        L_0x05e6:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzg((java.util.List<java.lang.Integer>) r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x05f7:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzi(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x0608:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzh(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x0619:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzd(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x062a:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzf((java.util.List<java.lang.Integer>) r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x063b:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzj(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x064c:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzh(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x065e:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzi(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x0670:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zze(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x0682:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzb(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x0694:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zza(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x06a6:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzh(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x06b8:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzi(r6)
            if (r6 <= 0) goto L_0x049b
            boolean r9 = r0.zzul
            if (r9 == 0) goto L_0x05dc
            goto L_0x05d8
        L_0x06ca:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            r8 = 0
            int r6 = com.google.android.gms.internal.drive.zzmh.zzq(r15, r6, r8)
        L_0x06d5:
            int r5 = r5 + r6
            r6 = 1
            goto L_0x049d
        L_0x06d9:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzu(r15, r6, r8)
            goto L_0x06d5
        L_0x06e5:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzw(r15, r6, r8)
            goto L_0x06d5
        L_0x06f1:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzv(r15, r6, r8)
            goto L_0x06d5
        L_0x06fd:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzr(r15, r6, r8)
            goto L_0x06d5
        L_0x0709:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzt(r15, r6, r8)
            goto L_0x051d
        L_0x0716:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzd((int) r15, (java.util.List<com.google.android.gms.internal.drive.zzjc>) r6)
            goto L_0x051d
        L_0x0722:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            com.google.android.gms.internal.drive.zzmf r8 = r0.zzap(r4)
            int r6 = com.google.android.gms.internal.drive.zzmh.zzc((int) r15, (java.util.List<?>) r6, (com.google.android.gms.internal.drive.zzmf) r8)
            goto L_0x051d
        L_0x0732:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzc(r15, r6)
            goto L_0x051d
        L_0x073e:
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            r8 = 0
            int r6 = com.google.android.gms.internal.drive.zzmh.zzx(r15, r6, r8)
            goto L_0x06d5
        L_0x074a:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzs(r15, r6, r8)
            goto L_0x06d5
        L_0x0757:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzp(r15, r6, r8)
            goto L_0x06d5
        L_0x0764:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzo(r15, r6, r8)
            goto L_0x06d5
        L_0x0771:
            r8 = 0
            java.lang.Object r6 = r2.getObject(r1, r9)
            java.util.List r6 = (java.util.List) r6
            int r6 = com.google.android.gms.internal.drive.zzmh.zzw(r15, r6, r8)
            goto L_0x051d
        L_0x077e:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            goto L_0x048c
        L_0x0784:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            long r8 = r2.getLong(r1, r9)
            goto L_0x04ae
        L_0x078e:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            int r6 = r2.getInt(r1, r9)
            goto L_0x04bd
        L_0x0798:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            goto L_0x04c8
        L_0x079e:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            goto L_0x04d5
        L_0x07a4:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            int r6 = r2.getInt(r1, r9)
            goto L_0x04e6
        L_0x07ae:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            int r6 = r2.getInt(r1, r9)
            goto L_0x04f5
        L_0x07b8:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            goto L_0x0500
        L_0x07be:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            goto L_0x0511
        L_0x07c4:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            java.lang.Object r6 = r2.getObject(r1, r9)
            boolean r8 = r6 instanceof com.google.android.gms.internal.drive.zzjc
            if (r8 == 0) goto L_0x052f
            goto L_0x052e
        L_0x07d2:
            r6 = r12 & r18
            if (r6 == 0) goto L_0x049b
            r6 = 1
            int r8 = com.google.android.gms.internal.drive.zzjr.zzc((int) r15, (boolean) r6)
            int r5 = r5 + r8
            goto L_0x049c
        L_0x07de:
            r6 = 1
            r8 = r12 & r18
            if (r8 == 0) goto L_0x049c
            r8 = 0
            int r9 = com.google.android.gms.internal.drive.zzjr.zzj(r15, r8)
            int r5 = r5 + r9
            goto L_0x049d
        L_0x07eb:
            r6 = 1
            r8 = 0
            r9 = r12 & r18
            r13 = 0
            if (r9 == 0) goto L_0x07f8
            int r9 = com.google.android.gms.internal.drive.zzjr.zzg((int) r15, (long) r13)
        L_0x07f7:
            int r5 = r5 + r9
        L_0x07f8:
            r9 = 0
        L_0x07f9:
            r10 = 0
            goto L_0x084e
        L_0x07fc:
            r6 = 1
            r8 = 0
            r13 = 0
            r11 = r12 & r18
            if (r11 == 0) goto L_0x07f8
            int r9 = r2.getInt(r1, r9)
            int r9 = com.google.android.gms.internal.drive.zzjr.zzg((int) r15, (int) r9)
            goto L_0x07f7
        L_0x080d:
            r6 = 1
            r8 = 0
            r13 = 0
            r11 = r12 & r18
            if (r11 == 0) goto L_0x07f8
            long r9 = r2.getLong(r1, r9)
            int r9 = com.google.android.gms.internal.drive.zzjr.zze((int) r15, (long) r9)
            goto L_0x07f7
        L_0x081e:
            r6 = 1
            r8 = 0
            r13 = 0
            r11 = r12 & r18
            if (r11 == 0) goto L_0x07f8
            long r9 = r2.getLong(r1, r9)
            int r9 = com.google.android.gms.internal.drive.zzjr.zzd((int) r15, (long) r9)
            goto L_0x07f7
        L_0x082f:
            r6 = 1
            r8 = 0
            r13 = 0
            r9 = r12 & r18
            if (r9 == 0) goto L_0x07f8
            r9 = 0
            int r10 = com.google.android.gms.internal.drive.zzjr.zzb((int) r15, (float) r9)
            int r5 = r5 + r10
            goto L_0x07f9
        L_0x083e:
            r6 = 1
            r8 = 0
            r9 = 0
            r13 = 0
            r10 = r12 & r18
            if (r10 == 0) goto L_0x07f9
            r10 = 0
            int r15 = com.google.android.gms.internal.drive.zzjr.zzb((int) r15, (double) r10)
            int r5 = r5 + r15
        L_0x084e:
            int r4 = r4 + 3
            r11 = r8
            r8 = r6
            r6 = r9
            r9 = r13
            goto L_0x0434
        L_0x0856:
            r8 = r11
            com.google.android.gms.internal.drive.zzmx<?, ?> r2 = r0.zzur
            int r2 = zza(r2, r1)
            int r5 = r5 + r2
            boolean r2 = r0.zzui
            if (r2 == 0) goto L_0x08b0
            com.google.android.gms.internal.drive.zzjy<?> r2 = r0.zzus
            com.google.android.gms.internal.drive.zzkb r1 = r2.zzb(r1)
            r11 = r8
        L_0x0869:
            com.google.android.gms.internal.drive.zzmi<FieldDescriptorType, java.lang.Object> r2 = r1.zzos
            int r2 = r2.zzer()
            if (r11 >= r2) goto L_0x0889
            com.google.android.gms.internal.drive.zzmi<FieldDescriptorType, java.lang.Object> r2 = r1.zzos
            java.util.Map$Entry r2 = r2.zzaw(r11)
            java.lang.Object r3 = r2.getKey()
            com.google.android.gms.internal.drive.zzkd r3 = (com.google.android.gms.internal.drive.zzkd) r3
            java.lang.Object r2 = r2.getValue()
            int r2 = com.google.android.gms.internal.drive.zzkb.zzb((com.google.android.gms.internal.drive.zzkd<?>) r3, (java.lang.Object) r2)
            int r8 = r8 + r2
            int r11 = r11 + 1
            goto L_0x0869
        L_0x0889:
            com.google.android.gms.internal.drive.zzmi<FieldDescriptorType, java.lang.Object> r1 = r1.zzos
            java.lang.Iterable r1 = r1.zzes()
            java.util.Iterator r1 = r1.iterator()
        L_0x0893:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x08af
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.google.android.gms.internal.drive.zzkd r3 = (com.google.android.gms.internal.drive.zzkd) r3
            java.lang.Object r2 = r2.getValue()
            int r2 = com.google.android.gms.internal.drive.zzkb.zzb((com.google.android.gms.internal.drive.zzkd<?>) r3, (java.lang.Object) r2)
            int r8 = r8 + r2
            goto L_0x0893
        L_0x08af:
            int r5 = r5 + r8
        L_0x08b0:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zzn(java.lang.Object):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0064, code lost:
        r3 = java.lang.Long.valueOf(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0075, code lost:
        r3 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00cc, code lost:
        r12.putObject(r1, r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00d5, code lost:
        r12.putInt(r1, r13, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0127, code lost:
        r12.putObject(r1, r9, r2);
        r2 = r4 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0138, code lost:
        r12.putObject(r1, r9, r2);
        r2 = r4 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zza(T r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, com.google.android.gms.internal.drive.zziz r29) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = r19
            r2 = r21
            r8 = r22
            r5 = r23
            r9 = r26
            r6 = r28
            r11 = r29
            sun.misc.Unsafe r12 = zzuc
            int[] r7 = r0.zzud
            int r13 = r6 + 2
            r7 = r7[r13]
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r7 & r13
            long r13 = (long) r7
            r7 = 5
            r15 = 2
            switch(r25) {
                case 51: goto L_0x015d;
                case 52: goto L_0x0152;
                case 53: goto L_0x0148;
                case 54: goto L_0x0148;
                case 55: goto L_0x013e;
                case 56: goto L_0x012d;
                case 57: goto L_0x011d;
                case 58: goto L_0x0107;
                case 59: goto L_0x00da;
                case 60: goto L_0x00b0;
                case 61: goto L_0x00a7;
                case 62: goto L_0x013e;
                case 63: goto L_0x007a;
                case 64: goto L_0x011d;
                case 65: goto L_0x012d;
                case 66: goto L_0x0069;
                case 67: goto L_0x0058;
                case 68: goto L_0x0028;
                default: goto L_0x0026;
            }
        L_0x0026:
            goto L_0x0169
        L_0x0028:
            r7 = 3
            if (r5 != r7) goto L_0x0169
            r2 = r2 & -8
            r7 = r2 | 4
            com.google.android.gms.internal.drive.zzmf r2 = r0.zzap(r6)
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r7
            r7 = r29
            int r2 = com.google.android.gms.internal.drive.zziy.zza((com.google.android.gms.internal.drive.zzmf) r2, (byte[]) r3, (int) r4, (int) r5, (int) r6, (com.google.android.gms.internal.drive.zziz) r7)
            int r3 = r12.getInt(r1, r13)
            if (r3 != r8) goto L_0x004b
            java.lang.Object r15 = r12.getObject(r1, r9)
            goto L_0x004c
        L_0x004b:
            r15 = 0
        L_0x004c:
            java.lang.Object r3 = r11.zznm
            if (r15 != 0) goto L_0x0052
            goto L_0x00cc
        L_0x0052:
            java.lang.Object r3 = com.google.android.gms.internal.drive.zzkm.zza((java.lang.Object) r15, (java.lang.Object) r3)
            goto L_0x00cc
        L_0x0058:
            if (r5 != 0) goto L_0x0169
            int r2 = com.google.android.gms.internal.drive.zziy.zzb(r3, r4, r11)
            long r3 = r11.zznl
            long r3 = com.google.android.gms.internal.drive.zzjo.zzk(r3)
        L_0x0064:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L_0x00cc
        L_0x0069:
            if (r5 != 0) goto L_0x0169
            int r2 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r11)
            int r3 = r11.zznk
            int r3 = com.google.android.gms.internal.drive.zzjo.zzw(r3)
        L_0x0075:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x00cc
        L_0x007a:
            if (r5 != 0) goto L_0x0169
            int r3 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r11)
            int r4 = r11.zznk
            com.google.android.gms.internal.drive.zzko r5 = r0.zzar(r6)
            if (r5 == 0) goto L_0x009e
            boolean r5 = r5.zzan(r4)
            if (r5 == 0) goto L_0x008f
            goto L_0x009e
        L_0x008f:
            com.google.android.gms.internal.drive.zzmy r1 = zzo(r17)
            long r4 = (long) r4
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r1.zzb(r2, r4)
            r2 = r3
            goto L_0x016a
        L_0x009e:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r12.putObject(r1, r9, r2)
            r2 = r3
            goto L_0x00d5
        L_0x00a7:
            if (r5 != r15) goto L_0x0169
            int r2 = com.google.android.gms.internal.drive.zziy.zze(r3, r4, r11)
            java.lang.Object r3 = r11.zznm
            goto L_0x00cc
        L_0x00b0:
            if (r5 != r15) goto L_0x0169
            com.google.android.gms.internal.drive.zzmf r2 = r0.zzap(r6)
            r5 = r20
            int r2 = com.google.android.gms.internal.drive.zziy.zza((com.google.android.gms.internal.drive.zzmf) r2, (byte[]) r3, (int) r4, (int) r5, (com.google.android.gms.internal.drive.zziz) r11)
            int r3 = r12.getInt(r1, r13)
            if (r3 != r8) goto L_0x00c7
            java.lang.Object r15 = r12.getObject(r1, r9)
            goto L_0x00c8
        L_0x00c7:
            r15 = 0
        L_0x00c8:
            java.lang.Object r3 = r11.zznm
            if (r15 != 0) goto L_0x00d0
        L_0x00cc:
            r12.putObject(r1, r9, r3)
            goto L_0x00d5
        L_0x00d0:
            java.lang.Object r3 = com.google.android.gms.internal.drive.zzkm.zza((java.lang.Object) r15, (java.lang.Object) r3)
            goto L_0x00cc
        L_0x00d5:
            r12.putInt(r1, r13, r8)
            goto L_0x016a
        L_0x00da:
            if (r5 != r15) goto L_0x0169
            int r2 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r11)
            int r4 = r11.zznk
            if (r4 != 0) goto L_0x00e7
            java.lang.String r3 = ""
            goto L_0x00cc
        L_0x00e7:
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            r5 = r24 & r5
            if (r5 == 0) goto L_0x00fb
            int r5 = r2 + r4
            boolean r5 = com.google.android.gms.internal.drive.zznf.zze(r3, r2, r5)
            if (r5 == 0) goto L_0x00f6
            goto L_0x00fb
        L_0x00f6:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdn()
            throw r1
        L_0x00fb:
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r6 = com.google.android.gms.internal.drive.zzkm.UTF_8
            r5.<init>(r3, r2, r4, r6)
            r12.putObject(r1, r9, r5)
            int r2 = r2 + r4
            goto L_0x00d5
        L_0x0107:
            if (r5 != 0) goto L_0x0169
            int r2 = com.google.android.gms.internal.drive.zziy.zzb(r3, r4, r11)
            long r3 = r11.zznl
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0117
            r15 = 1
            goto L_0x0118
        L_0x0117:
            r15 = 0
        L_0x0118:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r15)
            goto L_0x00cc
        L_0x011d:
            if (r5 != r7) goto L_0x0169
            int r2 = com.google.android.gms.internal.drive.zziy.zza(r18, r19)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L_0x0127:
            r12.putObject(r1, r9, r2)
            int r2 = r4 + 4
            goto L_0x00d5
        L_0x012d:
            r2 = 1
            if (r5 != r2) goto L_0x0169
            long r2 = com.google.android.gms.internal.drive.zziy.zzb(r18, r19)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L_0x0138:
            r12.putObject(r1, r9, r2)
            int r2 = r4 + 8
            goto L_0x00d5
        L_0x013e:
            if (r5 != 0) goto L_0x0169
            int r2 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r11)
            int r3 = r11.zznk
            goto L_0x0075
        L_0x0148:
            if (r5 != 0) goto L_0x0169
            int r2 = com.google.android.gms.internal.drive.zziy.zzb(r3, r4, r11)
            long r3 = r11.zznl
            goto L_0x0064
        L_0x0152:
            if (r5 != r7) goto L_0x0169
            float r2 = com.google.android.gms.internal.drive.zziy.zzd(r18, r19)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            goto L_0x0127
        L_0x015d:
            r2 = 1
            if (r5 != r2) goto L_0x0169
            double r2 = com.google.android.gms.internal.drive.zziy.zzc(r18, r19)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            goto L_0x0138
        L_0x0169:
            r2 = r4
        L_0x016a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zza(java.lang.Object, byte[], int, int, int, int, int, int, int, long, int, com.google.android.gms.internal.drive.zziz):int");
    }

    private final void zzb(T t2, int i2, int i3) {
        zznd.zza((Object) t2, (long) (zzat(i3) & 1048575), i2);
    }

    private final boolean zzc(T t2, T t3, int i2) {
        return zza(t2, i2) == zza(t3, i2);
    }

    public final void zzd(T t2) {
        int i2;
        int i3 = this.zzun;
        while (true) {
            i2 = this.zzuo;
            if (i3 >= i2) {
                break;
            }
            long zzas = (long) (zzas(this.zzum[i3]) & 1048575);
            Object zzo = zznd.zzo(t2, zzas);
            if (zzo != null) {
                zznd.zza((Object) t2, zzas, this.zzut.zzk(zzo));
            }
            i3++;
        }
        int length = this.zzum.length;
        while (i2 < length) {
            this.zzuq.zza(t2, (long) this.zzum[i2]);
            i2++;
        }
        this.zzur.zzd(t2);
        if (this.zzui) {
            this.zzus.zzd(t2);
        }
    }

    public final boolean zzp(T t2) {
        int i2;
        int i3 = -1;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzun; i5++) {
            int i6 = this.zzum[i5];
            int i7 = this.zzud[i6];
            int zzas = zzas(i6);
            if (!this.zzuk) {
                int i8 = this.zzud[i6 + 2];
                int i9 = i8 & 1048575;
                i2 = 1 << (i8 >>> 20);
                if (i9 != i3) {
                    i4 = zzuc.getInt(t2, (long) i9);
                    i3 = i9;
                }
            } else {
                i2 = 0;
            }
            if ((268435456 & zzas) != 0 && !zza(t2, i6, i4, i2)) {
                return false;
            }
            int i10 = (267386880 & zzas) >>> 20;
            if (i10 != 9 && i10 != 17) {
                if (i10 != 27) {
                    if (i10 == 60 || i10 == 68) {
                        if (zza(t2, i7, i6) && !zza((Object) t2, zzas, zzap(i6))) {
                            return false;
                        }
                    } else if (i10 != 49) {
                        if (i10 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzi = this.zzut.zzi(zznd.zzo(t2, (long) (zzas & 1048575)));
                            if (!zzi.isEmpty()) {
                                if (this.zzut.zzm(zzaq(i6)).zztw.zzfj() == zznr.MESSAGE) {
                                    zzmf<?> zzmf = null;
                                    for (Object next : zzi.values()) {
                                        if (zzmf == null) {
                                            zzmf = zzmd.zzej().zzf(next.getClass());
                                        }
                                        if (!zzmf.zzp(next)) {
                                            return false;
                                        }
                                    }
                                    continue;
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zznd.zzo(t2, (long) (zzas & 1048575));
                if (!list.isEmpty()) {
                    zzmf zzap = zzap(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzap.zzp(list.get(i11))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (zza(t2, i6, i4, i2) && !zza((Object) t2, zzas, zzap(i6))) {
                return false;
            }
        }
        return !this.zzui || this.zzus.zzb(t2).isInitialized();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0271, code lost:
        if (r7.zznl != 0) goto L_0x0273;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0273, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0275, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0276, code lost:
        r12.addBoolean(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0279, code lost:
        if (r4 >= r5) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x027b, code lost:
        r6 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0281, code lost:
        if (r2 != r7.zznk) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0283, code lost:
        r4 = com.google.android.gms.internal.drive.zziy.zzb(r3, r6, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x028b, code lost:
        if (r7.zznl == 0) goto L_0x0275;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:?, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x013f, code lost:
        if (r4 == 0) goto L_0x0141;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0141, code lost:
        r12.add(com.google.android.gms.internal.drive.zzjc.zznq);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0147, code lost:
        r12.add(com.google.android.gms.internal.drive.zzjc.zzb(r3, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x014f, code lost:
        if (r1 >= r5) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0151, code lost:
        r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0157, code lost:
        if (r2 != r7.zznk) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0159, code lost:
        r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7);
        r4 = r7.zznk;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x015f, code lost:
        if (r4 < 0) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0163, code lost:
        if (r4 > (r3.length - r1)) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0165, code lost:
        if (r4 != 0) goto L_0x0147;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x016c, code lost:
        throw com.google.android.gms.internal.drive.zzkq.zzdi();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0171, code lost:
        throw com.google.android.gms.internal.drive.zzkq.zzdj();
     */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0206  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zza(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.drive.zziz r29) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r2 = r20
            r6 = r22
            r8 = r23
            r9 = r27
            r7 = r29
            sun.misc.Unsafe r11 = zzuc
            java.lang.Object r12 = r11.getObject(r1, r9)
            com.google.android.gms.internal.drive.zzkp r12 = (com.google.android.gms.internal.drive.zzkp) r12
            boolean r13 = r12.zzbo()
            r14 = 1
            if (r13 != 0) goto L_0x0033
            int r13 = r12.size()
            if (r13 != 0) goto L_0x002b
            r13 = 10
            goto L_0x002c
        L_0x002b:
            int r13 = r13 << r14
        L_0x002c:
            com.google.android.gms.internal.drive.zzkp r12 = r12.zzr(r13)
            r11.putObject(r1, r9, r12)
        L_0x0033:
            r9 = 5
            r10 = 0
            r13 = 2
            switch(r26) {
                case 18: goto L_0x039c;
                case 19: goto L_0x035e;
                case 20: goto L_0x0326;
                case 21: goto L_0x0326;
                case 22: goto L_0x030c;
                case 23: goto L_0x02cd;
                case 24: goto L_0x028e;
                case 25: goto L_0x023d;
                case 26: goto L_0x0196;
                case 27: goto L_0x017c;
                case 28: goto L_0x0131;
                case 29: goto L_0x030c;
                case 30: goto L_0x00f9;
                case 31: goto L_0x028e;
                case 32: goto L_0x02cd;
                case 33: goto L_0x00b9;
                case 34: goto L_0x0079;
                case 35: goto L_0x039c;
                case 36: goto L_0x035e;
                case 37: goto L_0x0326;
                case 38: goto L_0x0326;
                case 39: goto L_0x030c;
                case 40: goto L_0x02cd;
                case 41: goto L_0x028e;
                case 42: goto L_0x023d;
                case 43: goto L_0x030c;
                case 44: goto L_0x00f9;
                case 45: goto L_0x028e;
                case 46: goto L_0x02cd;
                case 47: goto L_0x00b9;
                case 48: goto L_0x0079;
                case 49: goto L_0x003b;
                default: goto L_0x003a;
            }
        L_0x003a:
            goto L_0x0076
        L_0x003b:
            r1 = 3
            if (r6 != r1) goto L_0x0076
            com.google.android.gms.internal.drive.zzmf r1 = r15.zzap(r8)
            r6 = r2 & -8
            r6 = r6 | 4
            r21 = r1
            r22 = r17
            r23 = r18
            r24 = r19
            r25 = r6
            r26 = r29
            int r4 = com.google.android.gms.internal.drive.zziy.zza((com.google.android.gms.internal.drive.zzmf) r21, (byte[]) r22, (int) r23, (int) r24, (int) r25, (com.google.android.gms.internal.drive.zziz) r26)
        L_0x0056:
            java.lang.Object r8 = r7.zznm
            r12.add(r8)
            if (r4 >= r5) goto L_0x0076
            int r8 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r9 = r7.zznk
            if (r2 != r9) goto L_0x0076
            r21 = r1
            r22 = r17
            r23 = r8
            r24 = r19
            r25 = r6
            r26 = r29
            int r4 = com.google.android.gms.internal.drive.zziy.zza((com.google.android.gms.internal.drive.zzmf) r21, (byte[]) r22, (int) r23, (int) r24, (int) r25, (com.google.android.gms.internal.drive.zziz) r26)
            goto L_0x0056
        L_0x0076:
            r1 = r4
            goto L_0x03da
        L_0x0079:
            if (r6 != r13) goto L_0x009d
            com.google.android.gms.internal.drive.zzle r12 = (com.google.android.gms.internal.drive.zzle) r12
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r2 = r7.zznk
            int r2 = r2 + r1
        L_0x0084:
            if (r1 >= r2) goto L_0x0094
            int r1 = com.google.android.gms.internal.drive.zziy.zzb(r3, r1, r7)
            long r4 = r7.zznl
            long r4 = com.google.android.gms.internal.drive.zzjo.zzk(r4)
            r12.zzv(r4)
            goto L_0x0084
        L_0x0094:
            if (r1 != r2) goto L_0x0098
            goto L_0x03da
        L_0x0098:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x009d:
            if (r6 != 0) goto L_0x0076
            com.google.android.gms.internal.drive.zzle r12 = (com.google.android.gms.internal.drive.zzle) r12
        L_0x00a1:
            int r1 = com.google.android.gms.internal.drive.zziy.zzb(r3, r4, r7)
            long r8 = r7.zznl
            long r8 = com.google.android.gms.internal.drive.zzjo.zzk(r8)
            r12.zzv(r8)
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r6 = r7.zznk
            if (r2 != r6) goto L_0x03da
            goto L_0x00a1
        L_0x00b9:
            if (r6 != r13) goto L_0x00dd
            com.google.android.gms.internal.drive.zzkl r12 = (com.google.android.gms.internal.drive.zzkl) r12
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r2 = r7.zznk
            int r2 = r2 + r1
        L_0x00c4:
            if (r1 >= r2) goto L_0x00d4
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r4 = r7.zznk
            int r4 = com.google.android.gms.internal.drive.zzjo.zzw(r4)
            r12.zzam(r4)
            goto L_0x00c4
        L_0x00d4:
            if (r1 != r2) goto L_0x00d8
            goto L_0x03da
        L_0x00d8:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x00dd:
            if (r6 != 0) goto L_0x0076
            com.google.android.gms.internal.drive.zzkl r12 = (com.google.android.gms.internal.drive.zzkl) r12
        L_0x00e1:
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r4 = r7.zznk
            int r4 = com.google.android.gms.internal.drive.zzjo.zzw(r4)
            r12.zzam(r4)
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r6 = r7.zznk
            if (r2 != r6) goto L_0x03da
            goto L_0x00e1
        L_0x00f9:
            if (r6 != r13) goto L_0x0100
            int r2 = com.google.android.gms.internal.drive.zziy.zza((byte[]) r3, (int) r4, (com.google.android.gms.internal.drive.zzkp<?>) r12, (com.google.android.gms.internal.drive.zziz) r7)
            goto L_0x0111
        L_0x0100:
            if (r6 != 0) goto L_0x0076
            r2 = r20
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r12
            r7 = r29
            int r2 = com.google.android.gms.internal.drive.zziy.zza((int) r2, (byte[]) r3, (int) r4, (int) r5, (com.google.android.gms.internal.drive.zzkp<?>) r6, (com.google.android.gms.internal.drive.zziz) r7)
        L_0x0111:
            com.google.android.gms.internal.drive.zzkk r1 = (com.google.android.gms.internal.drive.zzkk) r1
            com.google.android.gms.internal.drive.zzmy r3 = r1.zzrq
            com.google.android.gms.internal.drive.zzmy r4 = com.google.android.gms.internal.drive.zzmy.zzfa()
            if (r3 != r4) goto L_0x011c
            r3 = 0
        L_0x011c:
            com.google.android.gms.internal.drive.zzko r4 = r15.zzar(r8)
            com.google.android.gms.internal.drive.zzmx<?, ?> r5 = r0.zzur
            r6 = r21
            java.lang.Object r3 = com.google.android.gms.internal.drive.zzmh.zza(r6, r12, r4, r3, r5)
            com.google.android.gms.internal.drive.zzmy r3 = (com.google.android.gms.internal.drive.zzmy) r3
            if (r3 == 0) goto L_0x012e
            r1.zzrq = r3
        L_0x012e:
            r1 = r2
            goto L_0x03da
        L_0x0131:
            if (r6 != r13) goto L_0x0076
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r4 = r7.zznk
            if (r4 < 0) goto L_0x0177
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x0172
            if (r4 != 0) goto L_0x0147
        L_0x0141:
            com.google.android.gms.internal.drive.zzjc r4 = com.google.android.gms.internal.drive.zzjc.zznq
            r12.add(r4)
            goto L_0x014f
        L_0x0147:
            com.google.android.gms.internal.drive.zzjc r6 = com.google.android.gms.internal.drive.zzjc.zzb((byte[]) r3, (int) r1, (int) r4)
            r12.add(r6)
            int r1 = r1 + r4
        L_0x014f:
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r6 = r7.zznk
            if (r2 != r6) goto L_0x03da
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r4 = r7.zznk
            if (r4 < 0) goto L_0x016d
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x0168
            if (r4 != 0) goto L_0x0147
            goto L_0x0141
        L_0x0168:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x016d:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdj()
            throw r1
        L_0x0172:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x0177:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdj()
            throw r1
        L_0x017c:
            if (r6 != r13) goto L_0x0076
            com.google.android.gms.internal.drive.zzmf r1 = r15.zzap(r8)
            r21 = r1
            r22 = r20
            r23 = r17
            r24 = r18
            r25 = r19
            r26 = r12
            r27 = r29
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r21, r22, r23, r24, r25, r26, r27)
            goto L_0x03da
        L_0x0196:
            if (r6 != r13) goto L_0x0076
            r8 = 536870912(0x20000000, double:2.652494739E-315)
            long r8 = r24 & r8
            int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            java.lang.String r6 = ""
            if (r1 != 0) goto L_0x01e3
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r4 = r7.zznk
            if (r4 < 0) goto L_0x01de
            if (r4 != 0) goto L_0x01b1
        L_0x01ad:
            r12.add(r6)
            goto L_0x01bc
        L_0x01b1:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.drive.zzkm.UTF_8
            r8.<init>(r3, r1, r4, r9)
        L_0x01b8:
            r12.add(r8)
            int r1 = r1 + r4
        L_0x01bc:
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r8 = r7.zznk
            if (r2 != r8) goto L_0x03da
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r4 = r7.zznk
            if (r4 < 0) goto L_0x01d9
            if (r4 != 0) goto L_0x01d1
            goto L_0x01ad
        L_0x01d1:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.drive.zzkm.UTF_8
            r8.<init>(r3, r1, r4, r9)
            goto L_0x01b8
        L_0x01d9:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdj()
            throw r1
        L_0x01de:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdj()
            throw r1
        L_0x01e3:
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r4 = r7.zznk
            if (r4 < 0) goto L_0x0238
            if (r4 != 0) goto L_0x01f1
        L_0x01ed:
            r12.add(r6)
            goto L_0x0204
        L_0x01f1:
            int r8 = r1 + r4
            boolean r9 = com.google.android.gms.internal.drive.zznf.zze(r3, r1, r8)
            if (r9 == 0) goto L_0x0233
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.drive.zzkm.UTF_8
            r9.<init>(r3, r1, r4, r10)
        L_0x0200:
            r12.add(r9)
            r1 = r8
        L_0x0204:
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r8 = r7.zznk
            if (r2 != r8) goto L_0x03da
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r4 = r7.zznk
            if (r4 < 0) goto L_0x022e
            if (r4 != 0) goto L_0x0219
            goto L_0x01ed
        L_0x0219:
            int r8 = r1 + r4
            boolean r9 = com.google.android.gms.internal.drive.zznf.zze(r3, r1, r8)
            if (r9 == 0) goto L_0x0229
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.drive.zzkm.UTF_8
            r9.<init>(r3, r1, r4, r10)
            goto L_0x0200
        L_0x0229:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdn()
            throw r1
        L_0x022e:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdj()
            throw r1
        L_0x0233:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdn()
            throw r1
        L_0x0238:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdj()
            throw r1
        L_0x023d:
            r1 = 0
            if (r6 != r13) goto L_0x0265
            com.google.android.gms.internal.drive.zzja r12 = (com.google.android.gms.internal.drive.zzja) r12
            int r2 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r4 = r7.zznk
            int r4 = r4 + r2
        L_0x0249:
            if (r2 >= r4) goto L_0x025c
            int r2 = com.google.android.gms.internal.drive.zziy.zzb(r3, r2, r7)
            long r5 = r7.zznl
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 == 0) goto L_0x0257
            r5 = r14
            goto L_0x0258
        L_0x0257:
            r5 = r1
        L_0x0258:
            r12.addBoolean(r5)
            goto L_0x0249
        L_0x025c:
            if (r2 != r4) goto L_0x0260
            goto L_0x012e
        L_0x0260:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x0265:
            if (r6 != 0) goto L_0x0076
            com.google.android.gms.internal.drive.zzja r12 = (com.google.android.gms.internal.drive.zzja) r12
            int r4 = com.google.android.gms.internal.drive.zziy.zzb(r3, r4, r7)
            long r8 = r7.zznl
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 == 0) goto L_0x0275
        L_0x0273:
            r6 = r14
            goto L_0x0276
        L_0x0275:
            r6 = r1
        L_0x0276:
            r12.addBoolean(r6)
            if (r4 >= r5) goto L_0x0076
            int r6 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r8 = r7.zznk
            if (r2 != r8) goto L_0x0076
            int r4 = com.google.android.gms.internal.drive.zziy.zzb(r3, r6, r7)
            long r8 = r7.zznl
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 == 0) goto L_0x0275
            goto L_0x0273
        L_0x028e:
            if (r6 != r13) goto L_0x02ae
            com.google.android.gms.internal.drive.zzkl r12 = (com.google.android.gms.internal.drive.zzkl) r12
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r2 = r7.zznk
            int r2 = r2 + r1
        L_0x0299:
            if (r1 >= r2) goto L_0x02a5
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1)
            r12.zzam(r4)
            int r1 = r1 + 4
            goto L_0x0299
        L_0x02a5:
            if (r1 != r2) goto L_0x02a9
            goto L_0x03da
        L_0x02a9:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x02ae:
            if (r6 != r9) goto L_0x0076
            com.google.android.gms.internal.drive.zzkl r12 = (com.google.android.gms.internal.drive.zzkl) r12
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r17, r18)
            r12.zzam(r1)
        L_0x02b9:
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r6 = r7.zznk
            if (r2 != r6) goto L_0x03da
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4)
            r12.zzam(r1)
            goto L_0x02b9
        L_0x02cd:
            if (r6 != r13) goto L_0x02ed
            com.google.android.gms.internal.drive.zzle r12 = (com.google.android.gms.internal.drive.zzle) r12
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r2 = r7.zznk
            int r2 = r2 + r1
        L_0x02d8:
            if (r1 >= r2) goto L_0x02e4
            long r4 = com.google.android.gms.internal.drive.zziy.zzb(r3, r1)
            r12.zzv(r4)
            int r1 = r1 + 8
            goto L_0x02d8
        L_0x02e4:
            if (r1 != r2) goto L_0x02e8
            goto L_0x03da
        L_0x02e8:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x02ed:
            if (r6 != r14) goto L_0x0076
            com.google.android.gms.internal.drive.zzle r12 = (com.google.android.gms.internal.drive.zzle) r12
            long r8 = com.google.android.gms.internal.drive.zziy.zzb(r17, r18)
            r12.zzv(r8)
        L_0x02f8:
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r6 = r7.zznk
            if (r2 != r6) goto L_0x03da
            long r8 = com.google.android.gms.internal.drive.zziy.zzb(r3, r4)
            r12.zzv(r8)
            goto L_0x02f8
        L_0x030c:
            if (r6 != r13) goto L_0x0314
            int r1 = com.google.android.gms.internal.drive.zziy.zza((byte[]) r3, (int) r4, (com.google.android.gms.internal.drive.zzkp<?>) r12, (com.google.android.gms.internal.drive.zziz) r7)
            goto L_0x03da
        L_0x0314:
            if (r6 != 0) goto L_0x0076
            r21 = r17
            r22 = r18
            r23 = r19
            r24 = r12
            r25 = r29
            int r1 = com.google.android.gms.internal.drive.zziy.zza((int) r20, (byte[]) r21, (int) r22, (int) r23, (com.google.android.gms.internal.drive.zzkp<?>) r24, (com.google.android.gms.internal.drive.zziz) r25)
            goto L_0x03da
        L_0x0326:
            if (r6 != r13) goto L_0x0346
            com.google.android.gms.internal.drive.zzle r12 = (com.google.android.gms.internal.drive.zzle) r12
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r2 = r7.zznk
            int r2 = r2 + r1
        L_0x0331:
            if (r1 >= r2) goto L_0x033d
            int r1 = com.google.android.gms.internal.drive.zziy.zzb(r3, r1, r7)
            long r4 = r7.zznl
            r12.zzv(r4)
            goto L_0x0331
        L_0x033d:
            if (r1 != r2) goto L_0x0341
            goto L_0x03da
        L_0x0341:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x0346:
            if (r6 != 0) goto L_0x0076
            com.google.android.gms.internal.drive.zzle r12 = (com.google.android.gms.internal.drive.zzle) r12
        L_0x034a:
            int r1 = com.google.android.gms.internal.drive.zziy.zzb(r3, r4, r7)
            long r8 = r7.zznl
            r12.zzv(r8)
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r6 = r7.zznk
            if (r2 != r6) goto L_0x03da
            goto L_0x034a
        L_0x035e:
            if (r6 != r13) goto L_0x037d
            com.google.android.gms.internal.drive.zzkh r12 = (com.google.android.gms.internal.drive.zzkh) r12
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r2 = r7.zznk
            int r2 = r2 + r1
        L_0x0369:
            if (r1 >= r2) goto L_0x0375
            float r4 = com.google.android.gms.internal.drive.zziy.zzd(r3, r1)
            r12.zzc(r4)
            int r1 = r1 + 4
            goto L_0x0369
        L_0x0375:
            if (r1 != r2) goto L_0x0378
            goto L_0x03da
        L_0x0378:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x037d:
            if (r6 != r9) goto L_0x0076
            com.google.android.gms.internal.drive.zzkh r12 = (com.google.android.gms.internal.drive.zzkh) r12
            float r1 = com.google.android.gms.internal.drive.zziy.zzd(r17, r18)
            r12.zzc(r1)
        L_0x0388:
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r6 = r7.zznk
            if (r2 != r6) goto L_0x03da
            float r1 = com.google.android.gms.internal.drive.zziy.zzd(r3, r4)
            r12.zzc(r1)
            goto L_0x0388
        L_0x039c:
            if (r6 != r13) goto L_0x03bb
            com.google.android.gms.internal.drive.zzju r12 = (com.google.android.gms.internal.drive.zzju) r12
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r3, r4, r7)
            int r2 = r7.zznk
            int r2 = r2 + r1
        L_0x03a7:
            if (r1 >= r2) goto L_0x03b3
            double r4 = com.google.android.gms.internal.drive.zziy.zzc(r3, r1)
            r12.zzc(r4)
            int r1 = r1 + 8
            goto L_0x03a7
        L_0x03b3:
            if (r1 != r2) goto L_0x03b6
            goto L_0x03da
        L_0x03b6:
            com.google.android.gms.internal.drive.zzkq r1 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r1
        L_0x03bb:
            if (r6 != r14) goto L_0x0076
            com.google.android.gms.internal.drive.zzju r12 = (com.google.android.gms.internal.drive.zzju) r12
            double r8 = com.google.android.gms.internal.drive.zziy.zzc(r17, r18)
            r12.zzc(r8)
        L_0x03c6:
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x03da
            int r4 = com.google.android.gms.internal.drive.zziy.zza(r3, r1, r7)
            int r6 = r7.zznk
            if (r2 != r6) goto L_0x03da
            double r8 = com.google.android.gms.internal.drive.zziy.zzc(r3, r4)
            r12.zzc(r8)
            goto L_0x03c6
        L_0x03da:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zza(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.drive.zziz):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0486, code lost:
        r10 = r10 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x029d, code lost:
        r15 = r14;
     */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x048c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzb(T r18, com.google.android.gms.internal.drive.zzns r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r0.zzui
            if (r3 == 0) goto L_0x0023
            com.google.android.gms.internal.drive.zzjy<?> r3 = r0.zzus
            com.google.android.gms.internal.drive.zzkb r3 = r3.zzb(r1)
            com.google.android.gms.internal.drive.zzmi<FieldDescriptorType, java.lang.Object> r5 = r3.zzos
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0023
            java.util.Iterator r3 = r3.iterator()
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            goto L_0x0025
        L_0x0023:
            r3 = 0
            r5 = 0
        L_0x0025:
            int[] r6 = r0.zzud
            int r6 = r6.length
            sun.misc.Unsafe r7 = zzuc
            r9 = -1
            r10 = 0
            r11 = 0
        L_0x002d:
            if (r10 >= r6) goto L_0x048a
            int r12 = r0.zzas(r10)
            int[] r13 = r0.zzud
            r14 = r13[r10]
            r15 = 267386880(0xff00000, float:2.3665827E-29)
            r15 = r15 & r12
            int r15 = r15 >>> 20
            boolean r4 = r0.zzuk
            r16 = 1048575(0xfffff, float:1.469367E-39)
            if (r4 != 0) goto L_0x005b
            r4 = 17
            if (r15 > r4) goto L_0x005b
            int r4 = r10 + 2
            r4 = r13[r4]
            r13 = r4 & r16
            if (r13 == r9) goto L_0x0055
            long r8 = (long) r13
            int r11 = r7.getInt(r1, r8)
            r9 = r13
        L_0x0055:
            int r4 = r4 >>> 20
            r8 = 1
            int r4 = r8 << r4
            goto L_0x005c
        L_0x005b:
            r4 = 0
        L_0x005c:
            if (r5 == 0) goto L_0x007a
            com.google.android.gms.internal.drive.zzjy<?> r8 = r0.zzus
            int r8 = r8.zza(r5)
            if (r8 > r14) goto L_0x007a
            com.google.android.gms.internal.drive.zzjy<?> r8 = r0.zzus
            r8.zza(r2, r5)
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x0078
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            goto L_0x005c
        L_0x0078:
            r5 = 0
            goto L_0x005c
        L_0x007a:
            r8 = r12 & r16
            long r12 = (long) r8
            switch(r15) {
                case 0: goto L_0x047b;
                case 1: goto L_0x046f;
                case 2: goto L_0x0463;
                case 3: goto L_0x0457;
                case 4: goto L_0x044b;
                case 5: goto L_0x043f;
                case 6: goto L_0x0433;
                case 7: goto L_0x0427;
                case 8: goto L_0x041b;
                case 9: goto L_0x040a;
                case 10: goto L_0x03fb;
                case 11: goto L_0x03ee;
                case 12: goto L_0x03e1;
                case 13: goto L_0x03d4;
                case 14: goto L_0x03c7;
                case 15: goto L_0x03ba;
                case 16: goto L_0x03ad;
                case 17: goto L_0x039c;
                case 18: goto L_0x038c;
                case 19: goto L_0x037c;
                case 20: goto L_0x036c;
                case 21: goto L_0x035c;
                case 22: goto L_0x034c;
                case 23: goto L_0x033c;
                case 24: goto L_0x032c;
                case 25: goto L_0x031c;
                case 26: goto L_0x030d;
                case 27: goto L_0x02fa;
                case 28: goto L_0x02eb;
                case 29: goto L_0x02dc;
                case 30: goto L_0x02cd;
                case 31: goto L_0x02be;
                case 32: goto L_0x02af;
                case 33: goto L_0x02a0;
                case 34: goto L_0x028f;
                case 35: goto L_0x027f;
                case 36: goto L_0x026f;
                case 37: goto L_0x025f;
                case 38: goto L_0x024f;
                case 39: goto L_0x023f;
                case 40: goto L_0x022f;
                case 41: goto L_0x021f;
                case 42: goto L_0x020f;
                case 43: goto L_0x01ff;
                case 44: goto L_0x01ef;
                case 45: goto L_0x01df;
                case 46: goto L_0x01cf;
                case 47: goto L_0x01bf;
                case 48: goto L_0x01af;
                case 49: goto L_0x019c;
                case 50: goto L_0x0193;
                case 51: goto L_0x0184;
                case 52: goto L_0x0175;
                case 53: goto L_0x0166;
                case 54: goto L_0x0157;
                case 55: goto L_0x0148;
                case 56: goto L_0x0139;
                case 57: goto L_0x012a;
                case 58: goto L_0x011b;
                case 59: goto L_0x010c;
                case 60: goto L_0x00f9;
                case 61: goto L_0x00e9;
                case 62: goto L_0x00db;
                case 63: goto L_0x00cd;
                case 64: goto L_0x00bf;
                case 65: goto L_0x00b1;
                case 66: goto L_0x00a3;
                case 67: goto L_0x0095;
                case 68: goto L_0x0083;
                default: goto L_0x0080;
            }
        L_0x0080:
            r15 = 0
            goto L_0x0486
        L_0x0083:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            java.lang.Object r4 = r7.getObject(r1, r12)
            com.google.android.gms.internal.drive.zzmf r8 = r0.zzap(r10)
            r2.zzb((int) r14, (java.lang.Object) r4, (com.google.android.gms.internal.drive.zzmf) r8)
            goto L_0x0080
        L_0x0095:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            long r12 = zzh(r1, r12)
            r2.zzb((int) r14, (long) r12)
            goto L_0x0080
        L_0x00a3:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            int r4 = zzg(r1, r12)
            r2.zze(r14, r4)
            goto L_0x0080
        L_0x00b1:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            long r12 = zzh(r1, r12)
            r2.zzj(r14, r12)
            goto L_0x0080
        L_0x00bf:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            int r4 = zzg(r1, r12)
            r2.zzm(r14, r4)
            goto L_0x0080
        L_0x00cd:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            int r4 = zzg(r1, r12)
            r2.zzn(r14, r4)
            goto L_0x0080
        L_0x00db:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            int r4 = zzg(r1, r12)
            r2.zzd(r14, r4)
            goto L_0x0080
        L_0x00e9:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            java.lang.Object r4 = r7.getObject(r1, r12)
            com.google.android.gms.internal.drive.zzjc r4 = (com.google.android.gms.internal.drive.zzjc) r4
            r2.zza((int) r14, (com.google.android.gms.internal.drive.zzjc) r4)
            goto L_0x0080
        L_0x00f9:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            java.lang.Object r4 = r7.getObject(r1, r12)
            com.google.android.gms.internal.drive.zzmf r8 = r0.zzap(r10)
            r2.zza((int) r14, (java.lang.Object) r4, (com.google.android.gms.internal.drive.zzmf) r8)
            goto L_0x0080
        L_0x010c:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            java.lang.Object r4 = r7.getObject(r1, r12)
            zza((int) r14, (java.lang.Object) r4, (com.google.android.gms.internal.drive.zzns) r2)
            goto L_0x0080
        L_0x011b:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            boolean r4 = zzi(r1, r12)
            r2.zzb((int) r14, (boolean) r4)
            goto L_0x0080
        L_0x012a:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            int r4 = zzg(r1, r12)
            r2.zzf(r14, r4)
            goto L_0x0080
        L_0x0139:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            long r12 = zzh(r1, r12)
            r2.zzc((int) r14, (long) r12)
            goto L_0x0080
        L_0x0148:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            int r4 = zzg(r1, r12)
            r2.zzc((int) r14, (int) r4)
            goto L_0x0080
        L_0x0157:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            long r12 = zzh(r1, r12)
            r2.zza((int) r14, (long) r12)
            goto L_0x0080
        L_0x0166:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            long r12 = zzh(r1, r12)
            r2.zzi(r14, r12)
            goto L_0x0080
        L_0x0175:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            float r4 = zzf(r1, r12)
            r2.zza((int) r14, (float) r4)
            goto L_0x0080
        L_0x0184:
            boolean r4 = r0.zza(r1, (int) r14, (int) r10)
            if (r4 == 0) goto L_0x0080
            double r12 = zze(r1, r12)
            r2.zza((int) r14, (double) r12)
            goto L_0x0080
        L_0x0193:
            java.lang.Object r4 = r7.getObject(r1, r12)
            r0.zza((com.google.android.gms.internal.drive.zzns) r2, (int) r14, (java.lang.Object) r4, (int) r10)
            goto L_0x0080
        L_0x019c:
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmf r12 = r0.zzap(r10)
            com.google.android.gms.internal.drive.zzmh.zzb((int) r4, (java.util.List<?>) r8, (com.google.android.gms.internal.drive.zzns) r2, (com.google.android.gms.internal.drive.zzmf) r12)
            goto L_0x0080
        L_0x01af:
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            r14 = 1
            com.google.android.gms.internal.drive.zzmh.zze(r4, r8, r2, r14)
            goto L_0x0080
        L_0x01bf:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzj(r4, r8, r2, r14)
            goto L_0x0080
        L_0x01cf:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzg(r4, r8, r2, r14)
            goto L_0x0080
        L_0x01df:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzl(r4, r8, r2, r14)
            goto L_0x0080
        L_0x01ef:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzm(r4, r8, r2, r14)
            goto L_0x0080
        L_0x01ff:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzi(r4, r8, r2, r14)
            goto L_0x0080
        L_0x020f:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzn(r4, r8, r2, r14)
            goto L_0x0080
        L_0x021f:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzk(r4, r8, r2, r14)
            goto L_0x0080
        L_0x022f:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzf(r4, r8, r2, r14)
            goto L_0x0080
        L_0x023f:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzh(r4, r8, r2, r14)
            goto L_0x0080
        L_0x024f:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzd(r4, r8, r2, r14)
            goto L_0x0080
        L_0x025f:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzc(r4, r8, r2, r14)
            goto L_0x0080
        L_0x026f:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzb((int) r4, (java.util.List<java.lang.Float>) r8, (com.google.android.gms.internal.drive.zzns) r2, (boolean) r14)
            goto L_0x0080
        L_0x027f:
            r14 = 1
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zza((int) r4, (java.util.List<java.lang.Double>) r8, (com.google.android.gms.internal.drive.zzns) r2, (boolean) r14)
            goto L_0x0080
        L_0x028f:
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            r14 = 0
            com.google.android.gms.internal.drive.zzmh.zze(r4, r8, r2, r14)
        L_0x029d:
            r15 = r14
            goto L_0x0486
        L_0x02a0:
            r14 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzj(r4, r8, r2, r14)
            goto L_0x029d
        L_0x02af:
            r14 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzg(r4, r8, r2, r14)
            goto L_0x029d
        L_0x02be:
            r14 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzl(r4, r8, r2, r14)
            goto L_0x029d
        L_0x02cd:
            r14 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzm(r4, r8, r2, r14)
            goto L_0x029d
        L_0x02dc:
            r14 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzi(r4, r8, r2, r14)
            goto L_0x029d
        L_0x02eb:
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzb(r4, r8, r2)
            goto L_0x0080
        L_0x02fa:
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmf r12 = r0.zzap(r10)
            com.google.android.gms.internal.drive.zzmh.zza((int) r4, (java.util.List<?>) r8, (com.google.android.gms.internal.drive.zzns) r2, (com.google.android.gms.internal.drive.zzmf) r12)
            goto L_0x0080
        L_0x030d:
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zza((int) r4, (java.util.List<java.lang.String>) r8, (com.google.android.gms.internal.drive.zzns) r2)
            goto L_0x0080
        L_0x031c:
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            r15 = 0
            com.google.android.gms.internal.drive.zzmh.zzn(r4, r8, r2, r15)
            goto L_0x0486
        L_0x032c:
            r15 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzk(r4, r8, r2, r15)
            goto L_0x0486
        L_0x033c:
            r15 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzf(r4, r8, r2, r15)
            goto L_0x0486
        L_0x034c:
            r15 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzh(r4, r8, r2, r15)
            goto L_0x0486
        L_0x035c:
            r15 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzd(r4, r8, r2, r15)
            goto L_0x0486
        L_0x036c:
            r15 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzc(r4, r8, r2, r15)
            goto L_0x0486
        L_0x037c:
            r15 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzb((int) r4, (java.util.List<java.lang.Float>) r8, (com.google.android.gms.internal.drive.zzns) r2, (boolean) r15)
            goto L_0x0486
        L_0x038c:
            r15 = 0
            int[] r4 = r0.zzud
            r4 = r4[r10]
            java.lang.Object r8 = r7.getObject(r1, r12)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zza((int) r4, (java.util.List<java.lang.Double>) r8, (com.google.android.gms.internal.drive.zzns) r2, (boolean) r15)
            goto L_0x0486
        L_0x039c:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            java.lang.Object r4 = r7.getObject(r1, r12)
            com.google.android.gms.internal.drive.zzmf r8 = r0.zzap(r10)
            r2.zzb((int) r14, (java.lang.Object) r4, (com.google.android.gms.internal.drive.zzmf) r8)
            goto L_0x0486
        L_0x03ad:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            long r12 = r7.getLong(r1, r12)
            r2.zzb((int) r14, (long) r12)
            goto L_0x0486
        L_0x03ba:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            int r4 = r7.getInt(r1, r12)
            r2.zze(r14, r4)
            goto L_0x0486
        L_0x03c7:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            long r12 = r7.getLong(r1, r12)
            r2.zzj(r14, r12)
            goto L_0x0486
        L_0x03d4:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            int r4 = r7.getInt(r1, r12)
            r2.zzm(r14, r4)
            goto L_0x0486
        L_0x03e1:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            int r4 = r7.getInt(r1, r12)
            r2.zzn(r14, r4)
            goto L_0x0486
        L_0x03ee:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            int r4 = r7.getInt(r1, r12)
            r2.zzd(r14, r4)
            goto L_0x0486
        L_0x03fb:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            java.lang.Object r4 = r7.getObject(r1, r12)
            com.google.android.gms.internal.drive.zzjc r4 = (com.google.android.gms.internal.drive.zzjc) r4
            r2.zza((int) r14, (com.google.android.gms.internal.drive.zzjc) r4)
            goto L_0x0486
        L_0x040a:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            java.lang.Object r4 = r7.getObject(r1, r12)
            com.google.android.gms.internal.drive.zzmf r8 = r0.zzap(r10)
            r2.zza((int) r14, (java.lang.Object) r4, (com.google.android.gms.internal.drive.zzmf) r8)
            goto L_0x0486
        L_0x041b:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            java.lang.Object r4 = r7.getObject(r1, r12)
            zza((int) r14, (java.lang.Object) r4, (com.google.android.gms.internal.drive.zzns) r2)
            goto L_0x0486
        L_0x0427:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            boolean r4 = com.google.android.gms.internal.drive.zznd.zzl(r1, r12)
            r2.zzb((int) r14, (boolean) r4)
            goto L_0x0486
        L_0x0433:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            int r4 = r7.getInt(r1, r12)
            r2.zzf(r14, r4)
            goto L_0x0486
        L_0x043f:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            long r12 = r7.getLong(r1, r12)
            r2.zzc((int) r14, (long) r12)
            goto L_0x0486
        L_0x044b:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            int r4 = r7.getInt(r1, r12)
            r2.zzc((int) r14, (int) r4)
            goto L_0x0486
        L_0x0457:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            long r12 = r7.getLong(r1, r12)
            r2.zza((int) r14, (long) r12)
            goto L_0x0486
        L_0x0463:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            long r12 = r7.getLong(r1, r12)
            r2.zzi(r14, r12)
            goto L_0x0486
        L_0x046f:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            float r4 = com.google.android.gms.internal.drive.zznd.zzm(r1, r12)
            r2.zza((int) r14, (float) r4)
            goto L_0x0486
        L_0x047b:
            r15 = 0
            r4 = r4 & r11
            if (r4 == 0) goto L_0x0486
            double r12 = com.google.android.gms.internal.drive.zznd.zzn(r1, r12)
            r2.zza((int) r14, (double) r12)
        L_0x0486:
            int r10 = r10 + 3
            goto L_0x002d
        L_0x048a:
            if (r5 == 0) goto L_0x04a1
            com.google.android.gms.internal.drive.zzjy<?> r4 = r0.zzus
            r4.zza(r2, r5)
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x049f
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            r5 = r4
            goto L_0x048a
        L_0x049f:
            r5 = 0
            goto L_0x048a
        L_0x04a1:
            com.google.android.gms.internal.drive.zzmx<?, ?> r3 = r0.zzur
            zza(r3, r1, (com.google.android.gms.internal.drive.zzns) r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zzb(java.lang.Object, com.google.android.gms.internal.drive.zzns):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v12, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final <K, V> int zza(T r8, byte[] r9, int r10, int r11, int r12, long r13, com.google.android.gms.internal.drive.zziz r15) {
        /*
            r7 = this;
            sun.misc.Unsafe r0 = zzuc
            java.lang.Object r12 = r7.zzaq(r12)
            java.lang.Object r1 = r0.getObject(r8, r13)
            com.google.android.gms.internal.drive.zzll r2 = r7.zzut
            boolean r2 = r2.zzj(r1)
            if (r2 == 0) goto L_0x0021
            com.google.android.gms.internal.drive.zzll r2 = r7.zzut
            java.lang.Object r2 = r2.zzl(r12)
            com.google.android.gms.internal.drive.zzll r3 = r7.zzut
            r3.zzb(r2, r1)
            r0.putObject(r8, r13, r2)
            r1 = r2
        L_0x0021:
            com.google.android.gms.internal.drive.zzll r8 = r7.zzut
            com.google.android.gms.internal.drive.zzlj r8 = r8.zzm(r12)
            com.google.android.gms.internal.drive.zzll r12 = r7.zzut
            java.util.Map r12 = r12.zzh(r1)
            int r10 = com.google.android.gms.internal.drive.zziy.zza(r9, r10, r15)
            int r13 = r15.zznk
            if (r13 < 0) goto L_0x0097
            int r14 = r11 - r10
            if (r13 > r14) goto L_0x0097
            int r13 = r13 + r10
            K r14 = r8.zztv
            V r0 = r8.zztx
        L_0x003e:
            if (r10 >= r13) goto L_0x008c
            int r1 = r10 + 1
            byte r10 = r9[r10]
            if (r10 >= 0) goto L_0x004c
            int r1 = com.google.android.gms.internal.drive.zziy.zza((int) r10, (byte[]) r9, (int) r1, (com.google.android.gms.internal.drive.zziz) r15)
            int r10 = r15.zznk
        L_0x004c:
            r2 = r1
            int r1 = r10 >>> 3
            r3 = r10 & 7
            r4 = 1
            if (r1 == r4) goto L_0x0072
            r4 = 2
            if (r1 == r4) goto L_0x0058
            goto L_0x0087
        L_0x0058:
            com.google.android.gms.internal.drive.zznm r1 = r8.zztw
            int r1 = r1.zzfk()
            if (r3 != r1) goto L_0x0087
            com.google.android.gms.internal.drive.zznm r4 = r8.zztw
            V r10 = r8.zztx
            java.lang.Class r5 = r10.getClass()
            r1 = r9
            r3 = r11
            r6 = r15
            int r10 = zza((byte[]) r1, (int) r2, (int) r3, (com.google.android.gms.internal.drive.zznm) r4, (java.lang.Class<?>) r5, (com.google.android.gms.internal.drive.zziz) r6)
            java.lang.Object r0 = r15.zznm
            goto L_0x003e
        L_0x0072:
            com.google.android.gms.internal.drive.zznm r1 = r8.zztu
            int r1 = r1.zzfk()
            if (r3 != r1) goto L_0x0087
            com.google.android.gms.internal.drive.zznm r4 = r8.zztu
            r5 = 0
            r1 = r9
            r3 = r11
            r6 = r15
            int r10 = zza((byte[]) r1, (int) r2, (int) r3, (com.google.android.gms.internal.drive.zznm) r4, (java.lang.Class<?>) r5, (com.google.android.gms.internal.drive.zziz) r6)
            java.lang.Object r14 = r15.zznm
            goto L_0x003e
        L_0x0087:
            int r10 = com.google.android.gms.internal.drive.zziy.zza((int) r10, (byte[]) r9, (int) r2, (int) r11, (com.google.android.gms.internal.drive.zziz) r15)
            goto L_0x003e
        L_0x008c:
            if (r10 != r13) goto L_0x0092
            r12.put(r14, r0)
            return r13
        L_0x0092:
            com.google.android.gms.internal.drive.zzkq r8 = com.google.android.gms.internal.drive.zzkq.zzdm()
            throw r8
        L_0x0097:
            com.google.android.gms.internal.drive.zzkq r8 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zza(java.lang.Object, byte[], int, int, int, long, com.google.android.gms.internal.drive.zziz):int");
    }

    private final void zzb(T t2, T t3, int i2) {
        int zzas = zzas(i2);
        int i3 = this.zzud[i2];
        long j2 = (long) (zzas & 1048575);
        if (zza(t3, i3, i2)) {
            Object zzo = zznd.zzo(t2, j2);
            Object zzo2 = zznd.zzo(t3, j2);
            if (zzo != null && zzo2 != null) {
                zznd.zza((Object) t2, j2, zzkm.zza(zzo, zzo2));
                zzb(t2, i3, i2);
            } else if (zzo2 != null) {
                zznd.zza((Object) t2, j2, zzo2);
                zzb(t2, i3, i2);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v22, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v23, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v25, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v26, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v27, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v23, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v37, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v26, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v42, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v40, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v49, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v42, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v30, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0357, code lost:
        if (r0 == r15) goto L_0x0359;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0364, code lost:
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r1 = r32;
        r13 = r33;
        r11 = r34;
        r9 = r35;
        r7 = r18;
        r3 = r19;
        r6 = r22;
        r10 = r25;
        r2 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x03a9, code lost:
        if (r0 == r15) goto L_0x0359;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00dd, code lost:
        r32 = r7;
        r7 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0108, code lost:
        r3 = r8;
        r2 = r9;
        r1 = r11;
        r9 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x010c, code lost:
        r13 = r33;
        r11 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x012d, code lost:
        r10.putInt(r14, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0130, code lost:
        r6 = r6 | r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01a2, code lost:
        r6 = r6 | r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01a4, code lost:
        r3 = r8;
        r2 = r9;
        r1 = r11;
        r9 = r13;
        r11 = r34;
        r13 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01d2, code lost:
        r10.putObject(r14, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0237, code lost:
        r0 = r7 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0239, code lost:
        r6 = r6 | r22;
        r7 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02b3, code lost:
        r2 = r7;
        r26 = r9;
        r25 = r10;
        r7 = r32;
        r9 = r8;
        r32 = r11;
        r8 = r34;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zza(T r30, byte[] r31, int r32, int r33, int r34, com.google.android.gms.internal.drive.zziz r35) {
        /*
            r29 = this;
            r15 = r29
            r14 = r30
            r12 = r31
            r13 = r33
            r11 = r34
            r9 = r35
            sun.misc.Unsafe r10 = zzuc
            r16 = 0
            r0 = r32
            r2 = r16
            r3 = r2
            r6 = r3
            r1 = -1
            r7 = -1
        L_0x0018:
            r17 = 1048575(0xfffff, float:1.469367E-39)
            if (r0 >= r13) goto L_0x046a
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x002c
            int r0 = com.google.android.gms.internal.drive.zziy.zza((int) r0, (byte[]) r12, (int) r3, (com.google.android.gms.internal.drive.zziz) r9)
            int r3 = r9.zznk
            r4 = r0
            r5 = r3
            goto L_0x002e
        L_0x002c:
            r5 = r0
            r4 = r3
        L_0x002e:
            int r3 = r5 >>> 3
            r0 = r5 & 7
            r8 = 3
            if (r3 <= r1) goto L_0x003d
            int r2 = r2 / r8
            int r1 = r15.zzp(r3, r2)
        L_0x003a:
            r2 = r1
            r1 = -1
            goto L_0x0042
        L_0x003d:
            int r1 = r15.zzau(r3)
            goto L_0x003a
        L_0x0042:
            if (r2 != r1) goto L_0x004f
            r32 = r3
            r2 = r4
            r9 = r5
            r25 = r10
            r8 = r11
            r26 = r16
            goto L_0x03cc
        L_0x004f:
            int[] r1 = r15.zzud
            int r19 = r2 + 1
            r8 = r1[r19]
            r19 = 267386880(0xff00000, float:2.3665827E-29)
            r19 = r8 & r19
            int r11 = r19 >>> 20
            r19 = r5
            r5 = r8 & r17
            long r12 = (long) r5
            r5 = 17
            r20 = r8
            if (r11 > r5) goto L_0x02c1
            int r5 = r2 + 2
            r1 = r1[r5]
            int r5 = r1 >>> 20
            r8 = 1
            int r22 = r8 << r5
            r1 = r1 & r17
            r5 = -1
            if (r1 == r7) goto L_0x0080
            if (r7 == r5) goto L_0x007a
            long r8 = (long) r7
            r10.putInt(r14, r8, r6)
        L_0x007a:
            long r6 = (long) r1
            int r6 = r10.getInt(r14, r6)
            r7 = r1
        L_0x0080:
            r1 = 5
            switch(r11) {
                case 0: goto L_0x029a;
                case 1: goto L_0x0280;
                case 2: goto L_0x0259;
                case 3: goto L_0x0259;
                case 4: goto L_0x023f;
                case 5: goto L_0x0218;
                case 6: goto L_0x01ff;
                case 7: goto L_0x01d6;
                case 8: goto L_0x01b1;
                case 9: goto L_0x0178;
                case 10: goto L_0x0160;
                case 11: goto L_0x023f;
                case 12: goto L_0x0133;
                case 13: goto L_0x01ff;
                case 14: goto L_0x0218;
                case 15: goto L_0x0116;
                case 16: goto L_0x00e2;
                case 17: goto L_0x0093;
                default: goto L_0x0084;
            }
        L_0x0084:
            r12 = r31
            r13 = r35
            r9 = r2
            r11 = r3
            r32 = r7
            r8 = r19
            r7 = r4
            r19 = r5
            goto L_0x02b3
        L_0x0093:
            r1 = 3
            if (r0 != r1) goto L_0x00d3
            int r0 = r3 << 3
            r8 = r0 | 4
            com.google.android.gms.internal.drive.zzmf r0 = r15.zzap(r2)
            r1 = r31
            r9 = r2
            r2 = r4
            r11 = r3
            r3 = r33
            r4 = r8
            r8 = r19
            r19 = r5
            r5 = r35
            int r0 = com.google.android.gms.internal.drive.zziy.zza((com.google.android.gms.internal.drive.zzmf) r0, (byte[]) r1, (int) r2, (int) r3, (int) r4, (com.google.android.gms.internal.drive.zziz) r5)
            r1 = r6 & r22
            if (r1 != 0) goto L_0x00ba
            java.lang.Object r1 = r5.zznm
        L_0x00b6:
            r10.putObject(r14, r12, r1)
            goto L_0x00c5
        L_0x00ba:
            java.lang.Object r1 = r10.getObject(r14, r12)
            java.lang.Object r2 = r5.zznm
            java.lang.Object r1 = com.google.android.gms.internal.drive.zzkm.zza((java.lang.Object) r1, (java.lang.Object) r2)
            goto L_0x00b6
        L_0x00c5:
            r6 = r6 | r22
            r12 = r31
            r13 = r33
            r3 = r8
            r2 = r9
            r1 = r11
            r11 = r34
            r9 = r5
            goto L_0x0018
        L_0x00d3:
            r9 = r2
            r11 = r3
            r8 = r19
            r19 = r5
            r12 = r31
            r13 = r35
        L_0x00dd:
            r32 = r7
            r7 = r4
            goto L_0x02b3
        L_0x00e2:
            r9 = r2
            r11 = r3
            r8 = r19
            r19 = r5
            r5 = r35
            if (r0 != 0) goto L_0x0112
            r2 = r12
            r12 = r31
            int r13 = com.google.android.gms.internal.drive.zziy.zzb(r12, r4, r5)
            long r0 = r5.zznl
            long r17 = com.google.android.gms.internal.drive.zzjo.zzk(r0)
            r0 = r10
            r1 = r30
            r32 = r13
            r13 = r5
            r4 = r17
            r0.putLong(r1, r2, r4)
            r6 = r6 | r22
            r0 = r32
        L_0x0108:
            r3 = r8
            r2 = r9
            r1 = r11
            r9 = r13
        L_0x010c:
            r13 = r33
            r11 = r34
            goto L_0x0018
        L_0x0112:
            r12 = r31
            r13 = r5
            goto L_0x00dd
        L_0x0116:
            r9 = r2
            r11 = r3
            r2 = r12
            r8 = r19
            r12 = r31
            r13 = r35
            r19 = r5
            if (r0 != 0) goto L_0x00dd
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r12, r4, r13)
            int r1 = r13.zznk
            int r1 = com.google.android.gms.internal.drive.zzjo.zzw(r1)
        L_0x012d:
            r10.putInt(r14, r2, r1)
        L_0x0130:
            r6 = r6 | r22
            goto L_0x0108
        L_0x0133:
            r9 = r2
            r11 = r3
            r2 = r12
            r8 = r19
            r12 = r31
            r13 = r35
            r19 = r5
            if (r0 != 0) goto L_0x00dd
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r12, r4, r13)
            int r1 = r13.zznk
            com.google.android.gms.internal.drive.zzko r4 = r15.zzar(r9)
            if (r4 == 0) goto L_0x012d
            boolean r4 = r4.zzan(r1)
            if (r4 == 0) goto L_0x0153
            goto L_0x012d
        L_0x0153:
            com.google.android.gms.internal.drive.zzmy r2 = zzo(r30)
            long r3 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r2.zzb(r8, r1)
            goto L_0x0108
        L_0x0160:
            r9 = r2
            r11 = r3
            r2 = r12
            r8 = r19
            r1 = 2
            r12 = r31
            r13 = r35
            r19 = r5
            if (r0 != r1) goto L_0x00dd
            int r0 = com.google.android.gms.internal.drive.zziy.zze(r12, r4, r13)
            java.lang.Object r1 = r13.zznm
            r10.putObject(r14, r2, r1)
            goto L_0x0130
        L_0x0178:
            r9 = r2
            r11 = r3
            r2 = r12
            r8 = r19
            r1 = 2
            r12 = r31
            r13 = r35
            r19 = r5
            if (r0 != r1) goto L_0x01ad
            com.google.android.gms.internal.drive.zzmf r0 = r15.zzap(r9)
            r5 = r33
            int r0 = com.google.android.gms.internal.drive.zziy.zza((com.google.android.gms.internal.drive.zzmf) r0, (byte[]) r12, (int) r4, (int) r5, (com.google.android.gms.internal.drive.zziz) r13)
            r1 = r6 & r22
            if (r1 != 0) goto L_0x0197
            java.lang.Object r1 = r13.zznm
            goto L_0x01d2
        L_0x0197:
            java.lang.Object r1 = r10.getObject(r14, r2)
            java.lang.Object r4 = r13.zznm
            java.lang.Object r1 = com.google.android.gms.internal.drive.zzkm.zza((java.lang.Object) r1, (java.lang.Object) r4)
            goto L_0x01d2
        L_0x01a2:
            r6 = r6 | r22
        L_0x01a4:
            r3 = r8
            r2 = r9
            r1 = r11
            r9 = r13
            r11 = r34
            r13 = r5
            goto L_0x0018
        L_0x01ad:
            r5 = r33
            goto L_0x00dd
        L_0x01b1:
            r9 = r2
            r11 = r3
            r2 = r12
            r8 = r19
            r1 = 2
            r12 = r31
            r13 = r35
            r19 = r5
            r5 = r33
            if (r0 != r1) goto L_0x00dd
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r20 & r0
            if (r0 != 0) goto L_0x01cc
            int r0 = com.google.android.gms.internal.drive.zziy.zzc(r12, r4, r13)
            goto L_0x01d0
        L_0x01cc:
            int r0 = com.google.android.gms.internal.drive.zziy.zzd(r12, r4, r13)
        L_0x01d0:
            java.lang.Object r1 = r13.zznm
        L_0x01d2:
            r10.putObject(r14, r2, r1)
            goto L_0x01a2
        L_0x01d6:
            r9 = r2
            r11 = r3
            r2 = r12
            r8 = r19
            r12 = r31
            r13 = r35
            r19 = r5
            r5 = r33
            if (r0 != 0) goto L_0x00dd
            int r0 = com.google.android.gms.internal.drive.zziy.zzb(r12, r4, r13)
            r32 = r0
            long r0 = r13.zznl
            r20 = 0
            int r0 = (r0 > r20 ? 1 : (r0 == r20 ? 0 : -1))
            if (r0 == 0) goto L_0x01f5
            r0 = 1
            goto L_0x01f7
        L_0x01f5:
            r0 = r16
        L_0x01f7:
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r14, (long) r2, (boolean) r0)
            r6 = r6 | r22
            r0 = r32
            goto L_0x01a4
        L_0x01ff:
            r9 = r2
            r11 = r3
            r2 = r12
            r8 = r19
            r12 = r31
            r13 = r35
            r19 = r5
            r5 = r33
            if (r0 != r1) goto L_0x00dd
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r12, r4)
            r10.putInt(r14, r2, r0)
            int r0 = r4 + 4
            goto L_0x01a2
        L_0x0218:
            r9 = r2
            r11 = r3
            r2 = r12
            r8 = r19
            r1 = 1
            r12 = r31
            r13 = r35
            r19 = r5
            r5 = r33
            if (r0 != r1) goto L_0x00dd
            long r17 = com.google.android.gms.internal.drive.zziy.zzb(r12, r4)
            r0 = r10
            r1 = r30
            r32 = r7
            r7 = r4
            r4 = r17
            r0.putLong(r1, r2, r4)
        L_0x0237:
            int r0 = r7 + 8
        L_0x0239:
            r6 = r6 | r22
            r7 = r32
            goto L_0x0108
        L_0x023f:
            r9 = r2
            r11 = r3
            r32 = r7
            r2 = r12
            r8 = r19
            r12 = r31
            r13 = r35
            r7 = r4
            r19 = r5
            if (r0 != 0) goto L_0x02b3
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r12, r7, r13)
            int r1 = r13.zznk
            r10.putInt(r14, r2, r1)
            goto L_0x0239
        L_0x0259:
            r9 = r2
            r11 = r3
            r32 = r7
            r2 = r12
            r8 = r19
            r12 = r31
            r13 = r35
            r7 = r4
            r19 = r5
            if (r0 != 0) goto L_0x02b3
            int r7 = com.google.android.gms.internal.drive.zziy.zzb(r12, r7, r13)
            long r4 = r13.zznl
            r0 = r10
            r1 = r30
            r0.putLong(r1, r2, r4)
            r6 = r6 | r22
            r0 = r7
            r3 = r8
            r2 = r9
            r1 = r11
            r9 = r13
            r7 = r32
            goto L_0x010c
        L_0x0280:
            r9 = r2
            r11 = r3
            r32 = r7
            r2 = r12
            r8 = r19
            r12 = r31
            r13 = r35
            r7 = r4
            r19 = r5
            if (r0 != r1) goto L_0x02b3
            float r0 = com.google.android.gms.internal.drive.zziy.zzd(r12, r7)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r14, (long) r2, (float) r0)
            int r0 = r7 + 4
            goto L_0x0239
        L_0x029a:
            r9 = r2
            r11 = r3
            r32 = r7
            r2 = r12
            r8 = r19
            r1 = 1
            r12 = r31
            r13 = r35
            r7 = r4
            r19 = r5
            if (r0 != r1) goto L_0x02b3
            double r0 = com.google.android.gms.internal.drive.zziy.zzc(r12, r7)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r14, (long) r2, (double) r0)
            goto L_0x0237
        L_0x02b3:
            r2 = r7
            r26 = r9
            r25 = r10
            r7 = r32
            r9 = r8
            r32 = r11
            r8 = r34
            goto L_0x03cc
        L_0x02c1:
            r5 = r3
            r18 = r7
            r8 = r19
            r19 = -1
            r7 = r4
            r27 = r12
            r12 = r31
            r13 = r9
            r9 = r2
            r2 = r27
            r1 = 27
            if (r11 != r1) goto L_0x0326
            r1 = 2
            if (r0 != r1) goto L_0x0319
            java.lang.Object r0 = r10.getObject(r14, r2)
            com.google.android.gms.internal.drive.zzkp r0 = (com.google.android.gms.internal.drive.zzkp) r0
            boolean r1 = r0.zzbo()
            if (r1 != 0) goto L_0x02f6
            int r1 = r0.size()
            if (r1 != 0) goto L_0x02ed
            r1 = 10
            goto L_0x02ef
        L_0x02ed:
            int r1 = r1 << 1
        L_0x02ef:
            com.google.android.gms.internal.drive.zzkp r0 = r0.zzr(r1)
            r10.putObject(r14, r2, r0)
        L_0x02f6:
            r11 = r0
            com.google.android.gms.internal.drive.zzmf r0 = r15.zzap(r9)
            r1 = r8
            r2 = r31
            r3 = r7
            r4 = r33
            r7 = r5
            r5 = r11
            r22 = r6
            r6 = r35
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r0, r1, r2, r3, r4, r5, r6)
            r11 = r34
            r1 = r7
            r3 = r8
            r2 = r9
            r9 = r13
            r7 = r18
            r6 = r22
            r13 = r33
            goto L_0x0018
        L_0x0319:
            r22 = r6
            r32 = r5
            r15 = r7
            r19 = r8
            r26 = r9
            r25 = r10
            goto L_0x03ac
        L_0x0326:
            r22 = r6
            r1 = 49
            if (r11 > r1) goto L_0x037e
            r6 = r20
            long r12 = (long) r6
            r6 = r0
            r0 = r29
            r1 = r30
            r23 = r2
            r2 = r31
            r3 = r7
            r4 = r33
            r32 = r5
            r5 = r8
            r20 = r6
            r6 = r32
            r15 = r7
            r7 = r20
            r19 = r8
            r8 = r9
            r26 = r9
            r25 = r10
            r9 = r12
            r12 = r34
            r12 = r23
            r14 = r35
            int r0 = r0.zza(r1, (byte[]) r2, (int) r3, (int) r4, (int) r5, (int) r6, (int) r7, (int) r8, (long) r9, (int) r11, (long) r12, (com.google.android.gms.internal.drive.zziz) r14)
            if (r0 != r15) goto L_0x0364
        L_0x0359:
            r8 = r34
            r2 = r0
        L_0x035c:
            r7 = r18
            r9 = r19
            r6 = r22
            goto L_0x03cc
        L_0x0364:
            r15 = r29
            r14 = r30
            r12 = r31
            r1 = r32
            r13 = r33
            r11 = r34
            r9 = r35
            r7 = r18
            r3 = r19
            r6 = r22
            r10 = r25
            r2 = r26
            goto L_0x0018
        L_0x037e:
            r23 = r2
            r32 = r5
            r15 = r7
            r19 = r8
            r26 = r9
            r25 = r10
            r6 = r20
            r20 = r0
            r0 = 50
            r7 = r20
            if (r11 != r0) goto L_0x03b0
            r0 = 2
            if (r7 != r0) goto L_0x03ac
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r15
            r4 = r33
            r5 = r26
            r6 = r23
            r8 = r35
            int r0 = r0.zza(r1, (byte[]) r2, (int) r3, (int) r4, (int) r5, (long) r6, (com.google.android.gms.internal.drive.zziz) r8)
            if (r0 != r15) goto L_0x0364
            goto L_0x0359
        L_0x03ac:
            r8 = r34
            r2 = r15
            goto L_0x035c
        L_0x03b0:
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r15
            r4 = r33
            r5 = r19
            r8 = r6
            r6 = r32
            r9 = r11
            r10 = r23
            r12 = r26
            r13 = r35
            int r0 = r0.zza(r1, (byte[]) r2, (int) r3, (int) r4, (int) r5, (int) r6, (int) r7, (int) r8, (int) r9, (long) r10, (int) r12, (com.google.android.gms.internal.drive.zziz) r13)
            if (r0 != r15) goto L_0x044e
            goto L_0x0359
        L_0x03cc:
            if (r9 != r8) goto L_0x03d0
            if (r8 != 0) goto L_0x03d3
        L_0x03d0:
            r10 = r29
            goto L_0x03dc
        L_0x03d3:
            r10 = r29
            r13 = r30
            r0 = r7
            r1 = -1
            r7 = r2
            goto L_0x0478
        L_0x03dc:
            boolean r0 = r10.zzui
            if (r0 == 0) goto L_0x042b
            r11 = r35
            com.google.android.gms.internal.drive.zzjx r0 = r11.zznn
            com.google.android.gms.internal.drive.zzjx r1 = com.google.android.gms.internal.drive.zzjx.zzci()
            if (r0 == r1) goto L_0x0426
            com.google.android.gms.internal.drive.zzlq r0 = r10.zzuh
            com.google.android.gms.internal.drive.zzjx r1 = r11.zznn
            r12 = r32
            com.google.android.gms.internal.drive.zzkk$zzd r0 = r1.zza(r0, r12)
            if (r0 != 0) goto L_0x0416
            com.google.android.gms.internal.drive.zzmy r4 = zzo(r30)
            r0 = r9
            r1 = r31
            r3 = r33
            r5 = r35
            int r0 = com.google.android.gms.internal.drive.zziy.zza((int) r0, (byte[]) r1, (int) r2, (int) r3, (com.google.android.gms.internal.drive.zzmy) r4, (com.google.android.gms.internal.drive.zziz) r5)
            r14 = r30
            r13 = r33
            r3 = r9
            r15 = r10
            r9 = r11
            r1 = r12
            r10 = r25
            r2 = r26
            r12 = r31
        L_0x0413:
            r11 = r8
            goto L_0x0018
        L_0x0416:
            r13 = r30
            r0 = r13
            com.google.android.gms.internal.drive.zzkk$zzc r0 = (com.google.android.gms.internal.drive.zzkk.zzc) r0
            r0.zzdg()
            com.google.android.gms.internal.drive.zzkb<java.lang.Object> r0 = r0.zzrw
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L_0x0426:
            r13 = r30
            r12 = r32
            goto L_0x0431
        L_0x042b:
            r13 = r30
            r12 = r32
            r11 = r35
        L_0x0431:
            com.google.android.gms.internal.drive.zzmy r4 = zzo(r30)
            r0 = r9
            r1 = r31
            r3 = r33
            r5 = r35
            int r0 = com.google.android.gms.internal.drive.zziy.zza((int) r0, (byte[]) r1, (int) r2, (int) r3, (com.google.android.gms.internal.drive.zzmy) r4, (com.google.android.gms.internal.drive.zziz) r5)
            r3 = r9
            r15 = r10
            r9 = r11
            r1 = r12
            r14 = r13
            r10 = r25
            r2 = r26
            r12 = r31
            r13 = r33
            goto L_0x0413
        L_0x044e:
            r12 = r32
            r9 = r19
            r15 = r29
            r14 = r30
            r13 = r33
            r11 = r34
            r3 = r9
            r1 = r12
            r7 = r18
            r6 = r22
            r10 = r25
            r2 = r26
            r12 = r31
            r9 = r35
            goto L_0x0018
        L_0x046a:
            r22 = r6
            r18 = r7
            r25 = r10
            r8 = r11
            r13 = r14
            r10 = r15
            r7 = r0
            r9 = r3
            r0 = r18
            r1 = -1
        L_0x0478:
            if (r0 == r1) goto L_0x0480
            long r0 = (long) r0
            r2 = r25
            r2.putInt(r13, r0, r6)
        L_0x0480:
            int r0 = r10.zzun
            r1 = 0
            r11 = r0
            r5 = r1
        L_0x0485:
            int r0 = r10.zzuo
            if (r11 >= r0) goto L_0x04b9
            int[] r0 = r10.zzum
            r1 = r0[r11]
            com.google.android.gms.internal.drive.zzmx<?, ?> r6 = r10.zzur
            int[] r0 = r10.zzud
            r2 = r0[r1]
            int r0 = r10.zzas(r1)
            r0 = r0 & r17
            long r3 = (long) r0
            java.lang.Object r0 = com.google.android.gms.internal.drive.zznd.zzo(r13, r3)
            if (r0 != 0) goto L_0x04a1
            goto L_0x04b4
        L_0x04a1:
            com.google.android.gms.internal.drive.zzko r4 = r10.zzar(r1)
            if (r4 != 0) goto L_0x04a8
            goto L_0x04b4
        L_0x04a8:
            com.google.android.gms.internal.drive.zzll r3 = r10.zzut
            java.util.Map r3 = r3.zzh(r0)
            r0 = r29
            java.lang.Object r5 = r0.zza((int) r1, (int) r2, r3, (com.google.android.gms.internal.drive.zzko) r4, r5, r6)
        L_0x04b4:
            com.google.android.gms.internal.drive.zzmy r5 = (com.google.android.gms.internal.drive.zzmy) r5
            int r11 = r11 + 1
            goto L_0x0485
        L_0x04b9:
            if (r5 == 0) goto L_0x04c0
            com.google.android.gms.internal.drive.zzmx<?, ?> r0 = r10.zzur
            r0.zzf(r13, r5)
        L_0x04c0:
            r0 = r33
            if (r8 != 0) goto L_0x04cc
            if (r7 != r0) goto L_0x04c7
            goto L_0x04d0
        L_0x04c7:
            com.google.android.gms.internal.drive.zzkq r0 = com.google.android.gms.internal.drive.zzkq.zzdm()
            throw r0
        L_0x04cc:
            if (r7 > r0) goto L_0x04d1
            if (r9 != r8) goto L_0x04d1
        L_0x04d0:
            return r7
        L_0x04d1:
            com.google.android.gms.internal.drive.zzkq r0 = com.google.android.gms.internal.drive.zzkq.zzdm()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.drive.zziz):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x005d, code lost:
        r6.zznm = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x006a, code lost:
        r6.zznm = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return r2 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return r2 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
        r2 = java.lang.Long.valueOf(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        r6.zznm = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0035, code lost:
        r2 = java.lang.Integer.valueOf(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int zza(byte[] r1, int r2, int r3, com.google.android.gms.internal.drive.zznm r4, java.lang.Class<?> r5, com.google.android.gms.internal.drive.zziz r6) {
        /*
            int[] r0 = com.google.android.gms.internal.drive.zzlv.zzox
            int r4 = r4.ordinal()
            r4 = r0[r4]
            switch(r4) {
                case 1: goto L_0x0086;
                case 2: goto L_0x0081;
                case 3: goto L_0x0078;
                case 4: goto L_0x006f;
                case 5: goto L_0x006f;
                case 6: goto L_0x0062;
                case 7: goto L_0x0062;
                case 8: goto L_0x0055;
                case 9: goto L_0x004e;
                case 10: goto L_0x004e;
                case 11: goto L_0x004e;
                case 12: goto L_0x0047;
                case 13: goto L_0x0047;
                case 14: goto L_0x003a;
                case 15: goto L_0x002b;
                case 16: goto L_0x0019;
                case 17: goto L_0x0013;
                default: goto L_0x000b;
            }
        L_0x000b:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "unsupported field type."
            r1.<init>(r2)
            throw r1
        L_0x0013:
            int r1 = com.google.android.gms.internal.drive.zziy.zzd(r1, r2, r6)
            goto L_0x009a
        L_0x0019:
            int r1 = com.google.android.gms.internal.drive.zziy.zzb(r1, r2, r6)
            long r2 = r6.zznl
            long r2 = com.google.android.gms.internal.drive.zzjo.zzk(r2)
        L_0x0023:
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L_0x0027:
            r6.zznm = r2
            goto L_0x009a
        L_0x002b:
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r1, r2, r6)
            int r2 = r6.zznk
            int r2 = com.google.android.gms.internal.drive.zzjo.zzw(r2)
        L_0x0035:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x0027
        L_0x003a:
            com.google.android.gms.internal.drive.zzmd r4 = com.google.android.gms.internal.drive.zzmd.zzej()
            com.google.android.gms.internal.drive.zzmf r4 = r4.zzf(r5)
            int r1 = com.google.android.gms.internal.drive.zziy.zza((com.google.android.gms.internal.drive.zzmf) r4, (byte[]) r1, (int) r2, (int) r3, (com.google.android.gms.internal.drive.zziz) r6)
            goto L_0x009a
        L_0x0047:
            int r1 = com.google.android.gms.internal.drive.zziy.zzb(r1, r2, r6)
            long r2 = r6.zznl
            goto L_0x0023
        L_0x004e:
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r1, r2, r6)
            int r2 = r6.zznk
            goto L_0x0035
        L_0x0055:
            float r1 = com.google.android.gms.internal.drive.zziy.zzd(r1, r2)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
        L_0x005d:
            r6.zznm = r1
            int r1 = r2 + 4
            goto L_0x009a
        L_0x0062:
            long r3 = com.google.android.gms.internal.drive.zziy.zzb(r1, r2)
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
        L_0x006a:
            r6.zznm = r1
            int r1 = r2 + 8
            goto L_0x009a
        L_0x006f:
            int r1 = com.google.android.gms.internal.drive.zziy.zza(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x005d
        L_0x0078:
            double r3 = com.google.android.gms.internal.drive.zziy.zzc(r1, r2)
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            goto L_0x006a
        L_0x0081:
            int r1 = com.google.android.gms.internal.drive.zziy.zze(r1, r2, r6)
            goto L_0x009a
        L_0x0086:
            int r1 = com.google.android.gms.internal.drive.zziy.zzb(r1, r2, r6)
            long r2 = r6.zznl
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0094
            r2 = 1
            goto L_0x0095
        L_0x0094:
            r2 = 0
        L_0x0095:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L_0x0027
        L_0x009a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zza(byte[], int, int, com.google.android.gms.internal.drive.zznm, java.lang.Class, com.google.android.gms.internal.drive.zziz):int");
    }

    public static <T> zzlu<T> zza(Class<T> cls, zzlo zzlo, zzly zzly, zzla zzla, zzmx<?, ?> zzmx, zzjy<?> zzjy, zzll zzll) {
        int i2;
        char c3;
        int[] iArr;
        char c4;
        int i3;
        char c5;
        char c6;
        char c7;
        char c8;
        int i4;
        boolean z2;
        int i5;
        zzme zzme;
        int i6;
        Class<?> cls2;
        int i7;
        String str;
        int i8;
        int i9;
        char c9;
        Field zza;
        int i10;
        char charAt;
        int i11;
        Field zza2;
        Field field;
        int i12;
        char charAt2;
        int i13;
        char charAt3;
        int i14;
        char charAt4;
        int i15;
        int i16;
        char charAt5;
        int i17;
        char charAt6;
        int i18;
        char charAt7;
        int i19;
        char charAt8;
        int i20;
        char charAt9;
        int i21;
        char charAt10;
        int i22;
        char charAt11;
        int i23;
        char charAt12;
        int i24;
        char charAt13;
        char charAt14;
        zzlo zzlo2 = zzlo;
        if (zzlo2 instanceof zzme) {
            zzme zzme2 = (zzme) zzlo2;
            char c10 = 0;
            boolean z3 = zzme2.zzec() == zzkk.zze.zzsg;
            String zzek = zzme2.zzek();
            int length = zzek.length();
            char charAt15 = zzek.charAt(0);
            if (charAt15 >= 55296) {
                char c11 = charAt15 & 8191;
                int i25 = 1;
                int i26 = 13;
                while (true) {
                    i2 = i25 + 1;
                    charAt14 = zzek.charAt(i25);
                    if (charAt14 < 55296) {
                        break;
                    }
                    c11 |= (charAt14 & 8191) << i26;
                    i26 += 13;
                    i25 = i2;
                }
                charAt15 = c11 | (charAt14 << i26);
            } else {
                i2 = 1;
            }
            int i27 = i2 + 1;
            char charAt16 = zzek.charAt(i2);
            if (charAt16 >= 55296) {
                char c12 = charAt16 & 8191;
                int i28 = 13;
                while (true) {
                    i24 = i27 + 1;
                    charAt13 = zzek.charAt(i27);
                    if (charAt13 < 55296) {
                        break;
                    }
                    c12 |= (charAt13 & 8191) << i28;
                    i28 += 13;
                    i27 = i24;
                }
                charAt16 = c12 | (charAt13 << i28);
                i27 = i24;
            }
            if (charAt16 == 0) {
                c7 = 0;
                c5 = 0;
                i3 = 0;
                c4 = 0;
                c3 = 0;
                iArr = zzub;
                c6 = 0;
            } else {
                int i29 = i27 + 1;
                char charAt17 = zzek.charAt(i27);
                if (charAt17 >= 55296) {
                    char c13 = charAt17 & 8191;
                    int i30 = 13;
                    while (true) {
                        i23 = i29 + 1;
                        charAt12 = zzek.charAt(i29);
                        if (charAt12 < 55296) {
                            break;
                        }
                        c13 |= (charAt12 & 8191) << i30;
                        i30 += 13;
                        i29 = i23;
                    }
                    charAt17 = c13 | (charAt12 << i30);
                    i29 = i23;
                }
                int i31 = i29 + 1;
                char charAt18 = zzek.charAt(i29);
                if (charAt18 >= 55296) {
                    char c14 = charAt18 & 8191;
                    int i32 = 13;
                    while (true) {
                        i22 = i31 + 1;
                        charAt11 = zzek.charAt(i31);
                        if (charAt11 < 55296) {
                            break;
                        }
                        c14 |= (charAt11 & 8191) << i32;
                        i32 += 13;
                        i31 = i22;
                    }
                    charAt18 = c14 | (charAt11 << i32);
                    i31 = i22;
                }
                int i33 = i31 + 1;
                c5 = zzek.charAt(i31);
                if (c5 >= 55296) {
                    char c15 = c5 & 8191;
                    int i34 = 13;
                    while (true) {
                        i21 = i33 + 1;
                        charAt10 = zzek.charAt(i33);
                        if (charAt10 < 55296) {
                            break;
                        }
                        c15 |= (charAt10 & 8191) << i34;
                        i34 += 13;
                        i33 = i21;
                    }
                    c5 = c15 | (charAt10 << i34);
                    i33 = i21;
                }
                int i35 = i33 + 1;
                char charAt19 = zzek.charAt(i33);
                if (charAt19 >= 55296) {
                    char c16 = charAt19 & 8191;
                    int i36 = 13;
                    while (true) {
                        i20 = i35 + 1;
                        charAt9 = zzek.charAt(i35);
                        if (charAt9 < 55296) {
                            break;
                        }
                        c16 |= (charAt9 & 8191) << i36;
                        i36 += 13;
                        i35 = i20;
                    }
                    charAt19 = c16 | (charAt9 << i36);
                    i35 = i20;
                }
                int i37 = i35 + 1;
                c4 = zzek.charAt(i35);
                if (c4 >= 55296) {
                    char c17 = c4 & 8191;
                    int i38 = 13;
                    while (true) {
                        i19 = i37 + 1;
                        charAt8 = zzek.charAt(i37);
                        if (charAt8 < 55296) {
                            break;
                        }
                        c17 |= (charAt8 & 8191) << i38;
                        i38 += 13;
                        i37 = i19;
                    }
                    c4 = c17 | (charAt8 << i38);
                    i37 = i19;
                }
                int i39 = i37 + 1;
                char charAt20 = zzek.charAt(i37);
                if (charAt20 >= 55296) {
                    char c18 = charAt20 & 8191;
                    int i40 = 13;
                    while (true) {
                        i18 = i39 + 1;
                        charAt7 = zzek.charAt(i39);
                        if (charAt7 < 55296) {
                            break;
                        }
                        c18 |= (charAt7 & 8191) << i40;
                        i40 += 13;
                        i39 = i18;
                    }
                    charAt20 = c18 | (charAt7 << i40);
                    i39 = i18;
                }
                int i41 = i39 + 1;
                char charAt21 = zzek.charAt(i39);
                if (charAt21 >= 55296) {
                    char c19 = charAt21 & 8191;
                    int i42 = i41;
                    int i43 = 13;
                    while (true) {
                        i17 = i42 + 1;
                        charAt6 = zzek.charAt(i42);
                        if (charAt6 < 55296) {
                            break;
                        }
                        c19 |= (charAt6 & 8191) << i43;
                        i43 += 13;
                        i42 = i17;
                    }
                    charAt21 = c19 | (charAt6 << i43);
                    i15 = i17;
                } else {
                    i15 = i41;
                }
                int i44 = i15 + 1;
                char charAt22 = zzek.charAt(i15);
                if (charAt22 >= 55296) {
                    char c20 = charAt22 & 8191;
                    int i45 = i44;
                    int i46 = 13;
                    while (true) {
                        i16 = i45 + 1;
                        charAt5 = zzek.charAt(i45);
                        if (charAt5 < 55296) {
                            break;
                        }
                        c20 |= (charAt5 & 8191) << i46;
                        i46 += 13;
                        i45 = i16;
                    }
                    charAt22 = c20 | (charAt5 << i46);
                    i44 = i16;
                }
                int i47 = (charAt17 << 1) + charAt18;
                c6 = charAt19;
                i3 = i47;
                c3 = charAt22;
                c10 = charAt17;
                i27 = i44;
                char c21 = charAt20;
                iArr = new int[(charAt22 + charAt20 + charAt21)];
                c7 = c21;
            }
            Unsafe unsafe = zzuc;
            Object[] zzel = zzme2.zzel();
            Class<?> cls3 = zzme2.zzee().getClass();
            int i48 = i27;
            int[] iArr2 = new int[(c4 * 3)];
            Object[] objArr = new Object[(c4 << 1)];
            int i49 = c3 + c7;
            char c22 = c3;
            int i50 = i48;
            int i51 = i49;
            int i52 = 0;
            int i53 = 0;
            while (i50 < length) {
                int i54 = i50 + 1;
                int charAt23 = zzek.charAt(i50);
                int i55 = length;
                if (charAt23 >= 55296) {
                    int i56 = charAt23 & 8191;
                    int i57 = i54;
                    int i58 = 13;
                    while (true) {
                        i14 = i57 + 1;
                        charAt4 = zzek.charAt(i57);
                        c8 = c3;
                        if (charAt4 < 55296) {
                            break;
                        }
                        i56 |= (charAt4 & 8191) << i58;
                        i58 += 13;
                        i57 = i14;
                        c3 = c8;
                    }
                    charAt23 = i56 | (charAt4 << i58);
                    i4 = i14;
                } else {
                    c8 = c3;
                    i4 = i54;
                }
                int i59 = i4 + 1;
                char charAt24 = zzek.charAt(i4);
                int i60 = i59;
                if (charAt24 >= 55296) {
                    char c23 = charAt24 & 8191;
                    int i61 = i60;
                    int i62 = 13;
                    while (true) {
                        i13 = i61 + 1;
                        charAt3 = zzek.charAt(i61);
                        z2 = z3;
                        if (charAt3 < 55296) {
                            break;
                        }
                        c23 |= (charAt3 & 8191) << i62;
                        i62 += 13;
                        i61 = i13;
                        z3 = z2;
                    }
                    charAt24 = c23 | (charAt3 << i62);
                    i5 = i13;
                } else {
                    z2 = z3;
                    i5 = i60;
                }
                char c24 = charAt24 & 255;
                char c25 = c6;
                if ((charAt24 & 1024) != 0) {
                    iArr[i52] = i53;
                    i52++;
                }
                char c26 = c5;
                if (c24 >= '3') {
                    int i63 = i5 + 1;
                    char charAt25 = zzek.charAt(i5);
                    char c27 = 55296;
                    if (charAt25 >= 55296) {
                        char c28 = charAt25 & 8191;
                        int i64 = 13;
                        while (true) {
                            i12 = i63 + 1;
                            charAt2 = zzek.charAt(i63);
                            if (charAt2 < c27) {
                                break;
                            }
                            c28 |= (charAt2 & 8191) << i64;
                            i64 += 13;
                            i63 = i12;
                            c27 = 55296;
                        }
                        charAt25 = c28 | (charAt2 << i64);
                        i63 = i12;
                    }
                    int i65 = c24 - '3';
                    int i66 = i63;
                    if (i65 == 9 || i65 == 17) {
                        objArr[((i53 / 3) << 1) + 1] = zzel[i3];
                        i3++;
                    } else if (i65 == 12 && (charAt15 & 1) == 1) {
                        objArr[((i53 / 3) << 1) + 1] = zzel[i3];
                        i3++;
                    }
                    int i67 = charAt25 << 1;
                    Object obj = zzel[i67];
                    if (obj instanceof Field) {
                        zza2 = (Field) obj;
                    } else {
                        zza2 = zza(cls3, (String) obj);
                        zzel[i67] = zza2;
                    }
                    zzme = zzme2;
                    String str2 = zzek;
                    int objectFieldOffset = (int) unsafe.objectFieldOffset(zza2);
                    int i68 = i67 + 1;
                    Object obj2 = zzel[i68];
                    if (obj2 instanceof Field) {
                        field = (Field) obj2;
                    } else {
                        field = zza(cls3, (String) obj2);
                        zzel[i68] = field;
                    }
                    cls2 = cls3;
                    i6 = i3;
                    i5 = i66;
                    str = str2;
                    i7 = 0;
                    i8 = (int) unsafe.objectFieldOffset(field);
                    i9 = objectFieldOffset;
                    c9 = c10;
                } else {
                    zzme = zzme2;
                    String str3 = zzek;
                    int i69 = i3 + 1;
                    Field zza3 = zza(cls3, (String) zzel[i3]);
                    if (c24 == 9 || c24 == 17) {
                        objArr[((i53 / 3) << 1) + 1] = zza3.getType();
                    } else {
                        if (c24 == 27 || c24 == '1') {
                            i11 = i3 + 2;
                            objArr[((i53 / 3) << 1) + 1] = zzel[i69];
                        } else if (c24 == 12 || c24 == 30 || c24 == ',') {
                            if ((charAt15 & 1) == 1) {
                                i11 = i3 + 2;
                                objArr[((i53 / 3) << 1) + 1] = zzel[i69];
                            }
                        } else if (c24 == '2') {
                            int i70 = c22 + 1;
                            iArr[c22] = i53;
                            int i71 = (i53 / 3) << 1;
                            int i72 = i3 + 2;
                            objArr[i71] = zzel[i69];
                            if ((charAt24 & 2048) != 0) {
                                i69 = i3 + 3;
                                objArr[i71 + 1] = zzel[i72];
                                c22 = i70;
                            } else {
                                c22 = i70;
                                i69 = i72;
                            }
                        }
                        i69 = i11;
                    }
                    i9 = (int) unsafe.objectFieldOffset(zza3);
                    if ((charAt15 & 1) != 1) {
                        i6 = i69;
                        c9 = c10;
                        cls2 = cls3;
                        str = str3;
                    } else if (c24 <= 17) {
                        int i73 = i5 + 1;
                        str = str3;
                        char charAt26 = str.charAt(i5);
                        if (charAt26 >= 55296) {
                            char c29 = charAt26 & 8191;
                            int i74 = 13;
                            while (true) {
                                i10 = i73 + 1;
                                charAt = str.charAt(i73);
                                if (charAt < 55296) {
                                    break;
                                }
                                c29 |= (charAt & 8191) << i74;
                                i74 += 13;
                                i73 = i10;
                            }
                            charAt26 = c29 | (charAt << i74);
                            i73 = i10;
                        }
                        int i75 = (charAt26 / ' ') + (c10 << 1);
                        Object obj3 = zzel[i75];
                        i6 = i69;
                        if (obj3 instanceof Field) {
                            zza = (Field) obj3;
                        } else {
                            zza = zza(cls3, (String) obj3);
                            zzel[i75] = zza;
                        }
                        c9 = c10;
                        cls2 = cls3;
                        i7 = charAt26 % ' ';
                        i8 = (int) unsafe.objectFieldOffset(zza);
                        i5 = i73;
                        if (c24 >= 18 && c24 <= '1') {
                            iArr[i51] = i9;
                            i51++;
                        }
                    } else {
                        i6 = i69;
                        c9 = c10;
                        cls2 = cls3;
                        str = str3;
                    }
                    i8 = 0;
                    i7 = 0;
                    iArr[i51] = i9;
                    i51++;
                }
                int i76 = i53 + 1;
                iArr2[i53] = charAt23;
                int i77 = i53 + 2;
                iArr2[i76] = i9 | ((charAt24 & 256) != 0 ? DriveFile.MODE_READ_ONLY : 0) | ((charAt24 & 512) != 0 ? DriveFile.MODE_WRITE_ONLY : 0) | (c24 << 20);
                i53 += 3;
                iArr2[i77] = (i7 << 20) | i8;
                c10 = c9;
                zzek = str;
                i50 = i5;
                c6 = c25;
                length = i55;
                c3 = c8;
                z3 = z2;
                cls3 = cls2;
                c5 = c26;
                i3 = i6;
                zzme2 = zzme;
            }
            char c30 = c6;
            boolean z4 = z3;
            return new zzlu(iArr2, objArr, c5, c6, zzme2.zzee(), z3, false, iArr, c3, i49, zzly, zzla, zzmx, zzjy, zzll);
        }
        ((zzms) zzlo2).zzec();
        throw new NoSuchMethodError();
    }

    private final <K, V, UT, UB> UB zza(int i2, int i3, Map<K, V> map, zzko zzko, UB ub, zzmx<UT, UB> zzmx) {
        zzlj<?, ?> zzm = this.zzut.zzm(zzaq(i2));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry next = it.next();
            if (!zzko.zzan(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmx.zzez();
                }
                zzjk zzu = zzjc.zzu(zzli.zza(zzm, next.getKey(), next.getValue()));
                try {
                    zzli.zza(zzu.zzby(), zzm, next.getKey(), next.getValue());
                    zzmx.zza(ub, i3, zzu.zzbx());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(a.k(name.length() + a.k(40, str), arrays));
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            throw new RuntimeException(com.google.common.math.a.j(sb, " not found. Known fields are ", arrays));
        }
    }

    private static void zza(int i2, Object obj, zzns zzns) {
        if (obj instanceof String) {
            zzns.zza(i2, (String) obj);
        } else {
            zzns.zza(i2, (zzjc) obj);
        }
    }

    private static <UT, UB> void zza(zzmx<UT, UB> zzmx, T t2, zzns zzns) {
        zzmx.zza(zzmx.zzr(t2), zzns);
    }

    private final <K, V> void zza(zzns zzns, int i2, Object obj, int i3) {
        if (obj != null) {
            zzns.zza(i2, this.zzut.zzm(zzaq(i3)), this.zzut.zzi(obj));
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0537, code lost:
        r15.zzb(r10, com.google.android.gms.internal.drive.zznd.zzo(r14, (long) (r9 & 1048575)), zzap(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0552, code lost:
        r15.zzb(r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x0563, code lost:
        r15.zze(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x0574, code lost:
        r15.zzj(r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x0585, code lost:
        r15.zzm(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x0596, code lost:
        r15.zzn(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x05a7, code lost:
        r15.zzd(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x05b2, code lost:
        r15.zza(r10, (com.google.android.gms.internal.drive.zzjc) com.google.android.gms.internal.drive.zznd.zzo(r14, (long) (r9 & 1048575)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0070, code lost:
        r15.zzb(r9, com.google.android.gms.internal.drive.zznd.zzo(r14, (long) (r8 & 1048575)), zzap(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x05c5, code lost:
        r15.zza(r10, com.google.android.gms.internal.drive.zznd.zzo(r14, (long) (r9 & 1048575)), zzap(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x05da, code lost:
        zza(r10, com.google.android.gms.internal.drive.zznd.zzo(r14, (long) (r9 & 1048575)), r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x05f1, code lost:
        r15.zzb(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0602, code lost:
        r15.zzf(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x0613, code lost:
        r15.zzc(r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0624, code lost:
        r15.zzc(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x0635, code lost:
        r15.zza(r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x0646, code lost:
        r15.zzi(r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x0657, code lost:
        r15.zza(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0668, code lost:
        r15.zza(r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008b, code lost:
        r15.zzb(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009c, code lost:
        r15.zze(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ad, code lost:
        r15.zzj(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00be, code lost:
        r15.zzm(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00cf, code lost:
        r15.zzn(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e0, code lost:
        r15.zzd(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00eb, code lost:
        r15.zza(r9, (com.google.android.gms.internal.drive.zzjc) com.google.android.gms.internal.drive.zznd.zzo(r14, (long) (r8 & 1048575)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00fe, code lost:
        r15.zza(r9, com.google.android.gms.internal.drive.zznd.zzo(r14, (long) (r8 & 1048575)), zzap(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0113, code lost:
        zza(r9, com.google.android.gms.internal.drive.zznd.zzo(r14, (long) (r8 & 1048575)), r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x012a, code lost:
        r15.zzb(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x013b, code lost:
        r15.zzf(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x014c, code lost:
        r15.zzc(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x015d, code lost:
        r15.zzc(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x016e, code lost:
        r15.zza(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x017f, code lost:
        r15.zzi(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0190, code lost:
        r15.zza(r9, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01a1, code lost:
        r15.zza(r9, r10);
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x04c3  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0502  */
    /* JADX WARNING: Removed duplicated region for block: B:351:0x098a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza(T r14, com.google.android.gms.internal.drive.zzns r15) {
        /*
            r13 = this;
            int r0 = r15.zzcd()
            int r1 = com.google.android.gms.internal.drive.zzkk.zze.zzsj
            r2 = 267386880(0xff00000, float:2.3665827E-29)
            r3 = 0
            r4 = 1
            r5 = 0
            r6 = 1048575(0xfffff, float:1.469367E-39)
            if (r0 != r1) goto L_0x04d9
            com.google.android.gms.internal.drive.zzmx<?, ?> r0 = r13.zzur
            zza(r0, r14, (com.google.android.gms.internal.drive.zzns) r15)
            boolean r0 = r13.zzui
            if (r0 == 0) goto L_0x0032
            com.google.android.gms.internal.drive.zzjy<?> r0 = r13.zzus
            com.google.android.gms.internal.drive.zzkb r0 = r0.zzb(r14)
            com.google.android.gms.internal.drive.zzmi<FieldDescriptorType, java.lang.Object> r1 = r0.zzos
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0032
            java.util.Iterator r0 = r0.descendingIterator()
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            goto L_0x0034
        L_0x0032:
            r0 = r3
            r1 = r0
        L_0x0034:
            int[] r7 = r13.zzud
            int r7 = r7.length
            int r7 = r7 + -3
        L_0x0039:
            if (r7 < 0) goto L_0x04c1
            int r8 = r13.zzas(r7)
            int[] r9 = r13.zzud
            r9 = r9[r7]
        L_0x0043:
            if (r1 == 0) goto L_0x0061
            com.google.android.gms.internal.drive.zzjy<?> r10 = r13.zzus
            int r10 = r10.zza(r1)
            if (r10 <= r9) goto L_0x0061
            com.google.android.gms.internal.drive.zzjy<?> r10 = r13.zzus
            r10.zza(r15, r1)
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x005f
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            goto L_0x0043
        L_0x005f:
            r1 = r3
            goto L_0x0043
        L_0x0061:
            r10 = r8 & r2
            int r10 = r10 >>> 20
            switch(r10) {
                case 0: goto L_0x04af;
                case 1: goto L_0x04a1;
                case 2: goto L_0x0493;
                case 3: goto L_0x0485;
                case 4: goto L_0x0477;
                case 5: goto L_0x0469;
                case 6: goto L_0x045b;
                case 7: goto L_0x044d;
                case 8: goto L_0x0445;
                case 9: goto L_0x043d;
                case 10: goto L_0x0435;
                case 11: goto L_0x0427;
                case 12: goto L_0x0419;
                case 13: goto L_0x040b;
                case 14: goto L_0x03fd;
                case 15: goto L_0x03ef;
                case 16: goto L_0x03e1;
                case 17: goto L_0x03d9;
                case 18: goto L_0x03c8;
                case 19: goto L_0x03b7;
                case 20: goto L_0x03a6;
                case 21: goto L_0x0395;
                case 22: goto L_0x0384;
                case 23: goto L_0x0373;
                case 24: goto L_0x0362;
                case 25: goto L_0x0351;
                case 26: goto L_0x0340;
                case 27: goto L_0x032b;
                case 28: goto L_0x031a;
                case 29: goto L_0x0309;
                case 30: goto L_0x02f8;
                case 31: goto L_0x02e7;
                case 32: goto L_0x02d6;
                case 33: goto L_0x02c5;
                case 34: goto L_0x02b4;
                case 35: goto L_0x02a3;
                case 36: goto L_0x0292;
                case 37: goto L_0x0281;
                case 38: goto L_0x0270;
                case 39: goto L_0x025f;
                case 40: goto L_0x024e;
                case 41: goto L_0x023d;
                case 42: goto L_0x022c;
                case 43: goto L_0x021b;
                case 44: goto L_0x020a;
                case 45: goto L_0x01f9;
                case 46: goto L_0x01e8;
                case 47: goto L_0x01d7;
                case 48: goto L_0x01c6;
                case 49: goto L_0x01b1;
                case 50: goto L_0x01a6;
                case 51: goto L_0x0195;
                case 52: goto L_0x0184;
                case 53: goto L_0x0173;
                case 54: goto L_0x0162;
                case 55: goto L_0x0151;
                case 56: goto L_0x0140;
                case 57: goto L_0x012f;
                case 58: goto L_0x011e;
                case 59: goto L_0x010d;
                case 60: goto L_0x00f8;
                case 61: goto L_0x00e5;
                case 62: goto L_0x00d4;
                case 63: goto L_0x00c3;
                case 64: goto L_0x00b2;
                case 65: goto L_0x00a1;
                case 66: goto L_0x0090;
                case 67: goto L_0x007f;
                case 68: goto L_0x006a;
                default: goto L_0x0068;
            }
        L_0x0068:
            goto L_0x04bd
        L_0x006a:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
        L_0x0070:
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            com.google.android.gms.internal.drive.zzmf r10 = r13.zzap(r7)
            r15.zzb((int) r9, (java.lang.Object) r8, (com.google.android.gms.internal.drive.zzmf) r10)
            goto L_0x04bd
        L_0x007f:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = zzh(r14, r10)
        L_0x008b:
            r15.zzb((int) r9, (long) r10)
            goto L_0x04bd
        L_0x0090:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = zzg(r14, r10)
        L_0x009c:
            r15.zze(r9, r8)
            goto L_0x04bd
        L_0x00a1:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = zzh(r14, r10)
        L_0x00ad:
            r15.zzj(r9, r10)
            goto L_0x04bd
        L_0x00b2:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = zzg(r14, r10)
        L_0x00be:
            r15.zzm(r9, r8)
            goto L_0x04bd
        L_0x00c3:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = zzg(r14, r10)
        L_0x00cf:
            r15.zzn(r9, r8)
            goto L_0x04bd
        L_0x00d4:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = zzg(r14, r10)
        L_0x00e0:
            r15.zzd(r9, r8)
            goto L_0x04bd
        L_0x00e5:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
        L_0x00eb:
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            com.google.android.gms.internal.drive.zzjc r8 = (com.google.android.gms.internal.drive.zzjc) r8
            r15.zza((int) r9, (com.google.android.gms.internal.drive.zzjc) r8)
            goto L_0x04bd
        L_0x00f8:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
        L_0x00fe:
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            com.google.android.gms.internal.drive.zzmf r10 = r13.zzap(r7)
            r15.zza((int) r9, (java.lang.Object) r8, (com.google.android.gms.internal.drive.zzmf) r10)
            goto L_0x04bd
        L_0x010d:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
        L_0x0113:
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            zza((int) r9, (java.lang.Object) r8, (com.google.android.gms.internal.drive.zzns) r15)
            goto L_0x04bd
        L_0x011e:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            boolean r8 = zzi(r14, r10)
        L_0x012a:
            r15.zzb((int) r9, (boolean) r8)
            goto L_0x04bd
        L_0x012f:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = zzg(r14, r10)
        L_0x013b:
            r15.zzf(r9, r8)
            goto L_0x04bd
        L_0x0140:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = zzh(r14, r10)
        L_0x014c:
            r15.zzc((int) r9, (long) r10)
            goto L_0x04bd
        L_0x0151:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = zzg(r14, r10)
        L_0x015d:
            r15.zzc((int) r9, (int) r8)
            goto L_0x04bd
        L_0x0162:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = zzh(r14, r10)
        L_0x016e:
            r15.zza((int) r9, (long) r10)
            goto L_0x04bd
        L_0x0173:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = zzh(r14, r10)
        L_0x017f:
            r15.zzi(r9, r10)
            goto L_0x04bd
        L_0x0184:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            float r8 = zzf(r14, r10)
        L_0x0190:
            r15.zza((int) r9, (float) r8)
            goto L_0x04bd
        L_0x0195:
            boolean r10 = r13.zza(r14, (int) r9, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            double r10 = zze(r14, r10)
        L_0x01a1:
            r15.zza((int) r9, (double) r10)
            goto L_0x04bd
        L_0x01a6:
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            r13.zza((com.google.android.gms.internal.drive.zzns) r15, (int) r9, (java.lang.Object) r8, (int) r7)
            goto L_0x04bd
        L_0x01b1:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmf r10 = r13.zzap(r7)
            com.google.android.gms.internal.drive.zzmh.zzb((int) r9, (java.util.List<?>) r8, (com.google.android.gms.internal.drive.zzns) r15, (com.google.android.gms.internal.drive.zzmf) r10)
            goto L_0x04bd
        L_0x01c6:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zze(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x01d7:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzj(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x01e8:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzg(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x01f9:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzl(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x020a:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzm(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x021b:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzi(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x022c:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzn(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x023d:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzk(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x024e:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzf(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x025f:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzh(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x0270:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzd(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x0281:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzc(r9, r8, r15, r4)
            goto L_0x04bd
        L_0x0292:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzb((int) r9, (java.util.List<java.lang.Float>) r8, (com.google.android.gms.internal.drive.zzns) r15, (boolean) r4)
            goto L_0x04bd
        L_0x02a3:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zza((int) r9, (java.util.List<java.lang.Double>) r8, (com.google.android.gms.internal.drive.zzns) r15, (boolean) r4)
            goto L_0x04bd
        L_0x02b4:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zze(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x02c5:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzj(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x02d6:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzg(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x02e7:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzl(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x02f8:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzm(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x0309:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzi(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x031a:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzb(r9, r8, r15)
            goto L_0x04bd
        L_0x032b:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmf r10 = r13.zzap(r7)
            com.google.android.gms.internal.drive.zzmh.zza((int) r9, (java.util.List<?>) r8, (com.google.android.gms.internal.drive.zzns) r15, (com.google.android.gms.internal.drive.zzmf) r10)
            goto L_0x04bd
        L_0x0340:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zza((int) r9, (java.util.List<java.lang.String>) r8, (com.google.android.gms.internal.drive.zzns) r15)
            goto L_0x04bd
        L_0x0351:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzn(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x0362:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzk(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x0373:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzf(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x0384:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzh(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x0395:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzd(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x03a6:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzc(r9, r8, r15, r5)
            goto L_0x04bd
        L_0x03b7:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zzb((int) r9, (java.util.List<java.lang.Float>) r8, (com.google.android.gms.internal.drive.zzns) r15, (boolean) r5)
            goto L_0x04bd
        L_0x03c8:
            int[] r9 = r13.zzud
            r9 = r9[r7]
            r8 = r8 & r6
            long r10 = (long) r8
            java.lang.Object r8 = com.google.android.gms.internal.drive.zznd.zzo(r14, r10)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.drive.zzmh.zza((int) r9, (java.util.List<java.lang.Double>) r8, (com.google.android.gms.internal.drive.zzns) r15, (boolean) r5)
            goto L_0x04bd
        L_0x03d9:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            goto L_0x0070
        L_0x03e1:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.drive.zznd.zzk(r14, r10)
            goto L_0x008b
        L_0x03ef:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.drive.zznd.zzj(r14, r10)
            goto L_0x009c
        L_0x03fd:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.drive.zznd.zzk(r14, r10)
            goto L_0x00ad
        L_0x040b:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.drive.zznd.zzj(r14, r10)
            goto L_0x00be
        L_0x0419:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.drive.zznd.zzj(r14, r10)
            goto L_0x00cf
        L_0x0427:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.drive.zznd.zzj(r14, r10)
            goto L_0x00e0
        L_0x0435:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            goto L_0x00eb
        L_0x043d:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            goto L_0x00fe
        L_0x0445:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            goto L_0x0113
        L_0x044d:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            boolean r8 = com.google.android.gms.internal.drive.zznd.zzl(r14, r10)
            goto L_0x012a
        L_0x045b:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.drive.zznd.zzj(r14, r10)
            goto L_0x013b
        L_0x0469:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.drive.zznd.zzk(r14, r10)
            goto L_0x014c
        L_0x0477:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            int r8 = com.google.android.gms.internal.drive.zznd.zzj(r14, r10)
            goto L_0x015d
        L_0x0485:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.drive.zznd.zzk(r14, r10)
            goto L_0x016e
        L_0x0493:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            long r10 = com.google.android.gms.internal.drive.zznd.zzk(r14, r10)
            goto L_0x017f
        L_0x04a1:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            float r8 = com.google.android.gms.internal.drive.zznd.zzm(r14, r10)
            goto L_0x0190
        L_0x04af:
            boolean r10 = r13.zza(r14, (int) r7)
            if (r10 == 0) goto L_0x04bd
            r8 = r8 & r6
            long r10 = (long) r8
            double r10 = com.google.android.gms.internal.drive.zznd.zzn(r14, r10)
            goto L_0x01a1
        L_0x04bd:
            int r7 = r7 + -3
            goto L_0x0039
        L_0x04c1:
            if (r1 == 0) goto L_0x04d8
            com.google.android.gms.internal.drive.zzjy<?> r14 = r13.zzus
            r14.zza(r15, r1)
            boolean r14 = r0.hasNext()
            if (r14 == 0) goto L_0x04d6
            java.lang.Object r14 = r0.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            r1 = r14
            goto L_0x04c1
        L_0x04d6:
            r1 = r3
            goto L_0x04c1
        L_0x04d8:
            return
        L_0x04d9:
            boolean r0 = r13.zzuk
            if (r0 == 0) goto L_0x09a4
            boolean r0 = r13.zzui
            if (r0 == 0) goto L_0x04fa
            com.google.android.gms.internal.drive.zzjy<?> r0 = r13.zzus
            com.google.android.gms.internal.drive.zzkb r0 = r0.zzb(r14)
            com.google.android.gms.internal.drive.zzmi<FieldDescriptorType, java.lang.Object> r1 = r0.zzos
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x04fa
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            goto L_0x04fc
        L_0x04fa:
            r0 = r3
            r1 = r0
        L_0x04fc:
            int[] r7 = r13.zzud
            int r7 = r7.length
            r8 = r5
        L_0x0500:
            if (r8 >= r7) goto L_0x0988
            int r9 = r13.zzas(r8)
            int[] r10 = r13.zzud
            r10 = r10[r8]
        L_0x050a:
            if (r1 == 0) goto L_0x0528
            com.google.android.gms.internal.drive.zzjy<?> r11 = r13.zzus
            int r11 = r11.zza(r1)
            if (r11 > r10) goto L_0x0528
            com.google.android.gms.internal.drive.zzjy<?> r11 = r13.zzus
            r11.zza(r15, r1)
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0526
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            goto L_0x050a
        L_0x0526:
            r1 = r3
            goto L_0x050a
        L_0x0528:
            r11 = r9 & r2
            int r11 = r11 >>> 20
            switch(r11) {
                case 0: goto L_0x0976;
                case 1: goto L_0x0968;
                case 2: goto L_0x095a;
                case 3: goto L_0x094c;
                case 4: goto L_0x093e;
                case 5: goto L_0x0930;
                case 6: goto L_0x0922;
                case 7: goto L_0x0914;
                case 8: goto L_0x090c;
                case 9: goto L_0x0904;
                case 10: goto L_0x08fc;
                case 11: goto L_0x08ee;
                case 12: goto L_0x08e0;
                case 13: goto L_0x08d2;
                case 14: goto L_0x08c4;
                case 15: goto L_0x08b6;
                case 16: goto L_0x08a8;
                case 17: goto L_0x08a0;
                case 18: goto L_0x088f;
                case 19: goto L_0x087e;
                case 20: goto L_0x086d;
                case 21: goto L_0x085c;
                case 22: goto L_0x084b;
                case 23: goto L_0x083a;
                case 24: goto L_0x0829;
                case 25: goto L_0x0818;
                case 26: goto L_0x0807;
                case 27: goto L_0x07f2;
                case 28: goto L_0x07e1;
                case 29: goto L_0x07d0;
                case 30: goto L_0x07bf;
                case 31: goto L_0x07ae;
                case 32: goto L_0x079d;
                case 33: goto L_0x078c;
                case 34: goto L_0x077b;
                case 35: goto L_0x076a;
                case 36: goto L_0x0759;
                case 37: goto L_0x0748;
                case 38: goto L_0x0737;
                case 39: goto L_0x0726;
                case 40: goto L_0x0715;
                case 41: goto L_0x0704;
                case 42: goto L_0x06f3;
                case 43: goto L_0x06e2;
                case 44: goto L_0x06d1;
                case 45: goto L_0x06c0;
                case 46: goto L_0x06af;
                case 47: goto L_0x069e;
                case 48: goto L_0x068d;
                case 49: goto L_0x0678;
                case 50: goto L_0x066d;
                case 51: goto L_0x065c;
                case 52: goto L_0x064b;
                case 53: goto L_0x063a;
                case 54: goto L_0x0629;
                case 55: goto L_0x0618;
                case 56: goto L_0x0607;
                case 57: goto L_0x05f6;
                case 58: goto L_0x05e5;
                case 59: goto L_0x05d4;
                case 60: goto L_0x05bf;
                case 61: goto L_0x05ac;
                case 62: goto L_0x059b;
                case 63: goto L_0x058a;
                case 64: goto L_0x0579;
                case 65: goto L_0x0568;
                case 66: goto L_0x0557;
                case 67: goto L_0x0546;
                case 68: goto L_0x0531;
                default: goto L_0x052f;
            }
        L_0x052f:
            goto L_0x0984
        L_0x0531:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
        L_0x0537:
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            com.google.android.gms.internal.drive.zzmf r11 = r13.zzap(r8)
            r15.zzb((int) r10, (java.lang.Object) r9, (com.google.android.gms.internal.drive.zzmf) r11)
            goto L_0x0984
        L_0x0546:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = zzh(r14, r11)
        L_0x0552:
            r15.zzb((int) r10, (long) r11)
            goto L_0x0984
        L_0x0557:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = zzg(r14, r11)
        L_0x0563:
            r15.zze(r10, r9)
            goto L_0x0984
        L_0x0568:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = zzh(r14, r11)
        L_0x0574:
            r15.zzj(r10, r11)
            goto L_0x0984
        L_0x0579:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = zzg(r14, r11)
        L_0x0585:
            r15.zzm(r10, r9)
            goto L_0x0984
        L_0x058a:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = zzg(r14, r11)
        L_0x0596:
            r15.zzn(r10, r9)
            goto L_0x0984
        L_0x059b:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = zzg(r14, r11)
        L_0x05a7:
            r15.zzd(r10, r9)
            goto L_0x0984
        L_0x05ac:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
        L_0x05b2:
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            com.google.android.gms.internal.drive.zzjc r9 = (com.google.android.gms.internal.drive.zzjc) r9
            r15.zza((int) r10, (com.google.android.gms.internal.drive.zzjc) r9)
            goto L_0x0984
        L_0x05bf:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
        L_0x05c5:
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            com.google.android.gms.internal.drive.zzmf r11 = r13.zzap(r8)
            r15.zza((int) r10, (java.lang.Object) r9, (com.google.android.gms.internal.drive.zzmf) r11)
            goto L_0x0984
        L_0x05d4:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
        L_0x05da:
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            zza((int) r10, (java.lang.Object) r9, (com.google.android.gms.internal.drive.zzns) r15)
            goto L_0x0984
        L_0x05e5:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            boolean r9 = zzi(r14, r11)
        L_0x05f1:
            r15.zzb((int) r10, (boolean) r9)
            goto L_0x0984
        L_0x05f6:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = zzg(r14, r11)
        L_0x0602:
            r15.zzf(r10, r9)
            goto L_0x0984
        L_0x0607:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = zzh(r14, r11)
        L_0x0613:
            r15.zzc((int) r10, (long) r11)
            goto L_0x0984
        L_0x0618:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = zzg(r14, r11)
        L_0x0624:
            r15.zzc((int) r10, (int) r9)
            goto L_0x0984
        L_0x0629:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = zzh(r14, r11)
        L_0x0635:
            r15.zza((int) r10, (long) r11)
            goto L_0x0984
        L_0x063a:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = zzh(r14, r11)
        L_0x0646:
            r15.zzi(r10, r11)
            goto L_0x0984
        L_0x064b:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            float r9 = zzf(r14, r11)
        L_0x0657:
            r15.zza((int) r10, (float) r9)
            goto L_0x0984
        L_0x065c:
            boolean r11 = r13.zza(r14, (int) r10, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            double r11 = zze(r14, r11)
        L_0x0668:
            r15.zza((int) r10, (double) r11)
            goto L_0x0984
        L_0x066d:
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            r13.zza((com.google.android.gms.internal.drive.zzns) r15, (int) r10, (java.lang.Object) r9, (int) r8)
            goto L_0x0984
        L_0x0678:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmf r11 = r13.zzap(r8)
            com.google.android.gms.internal.drive.zzmh.zzb((int) r10, (java.util.List<?>) r9, (com.google.android.gms.internal.drive.zzns) r15, (com.google.android.gms.internal.drive.zzmf) r11)
            goto L_0x0984
        L_0x068d:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zze(r10, r9, r15, r4)
            goto L_0x0984
        L_0x069e:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzj(r10, r9, r15, r4)
            goto L_0x0984
        L_0x06af:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzg(r10, r9, r15, r4)
            goto L_0x0984
        L_0x06c0:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzl(r10, r9, r15, r4)
            goto L_0x0984
        L_0x06d1:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzm(r10, r9, r15, r4)
            goto L_0x0984
        L_0x06e2:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzi(r10, r9, r15, r4)
            goto L_0x0984
        L_0x06f3:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzn(r10, r9, r15, r4)
            goto L_0x0984
        L_0x0704:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzk(r10, r9, r15, r4)
            goto L_0x0984
        L_0x0715:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzf(r10, r9, r15, r4)
            goto L_0x0984
        L_0x0726:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzh(r10, r9, r15, r4)
            goto L_0x0984
        L_0x0737:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzd(r10, r9, r15, r4)
            goto L_0x0984
        L_0x0748:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzc(r10, r9, r15, r4)
            goto L_0x0984
        L_0x0759:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzb((int) r10, (java.util.List<java.lang.Float>) r9, (com.google.android.gms.internal.drive.zzns) r15, (boolean) r4)
            goto L_0x0984
        L_0x076a:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zza((int) r10, (java.util.List<java.lang.Double>) r9, (com.google.android.gms.internal.drive.zzns) r15, (boolean) r4)
            goto L_0x0984
        L_0x077b:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zze(r10, r9, r15, r5)
            goto L_0x0984
        L_0x078c:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzj(r10, r9, r15, r5)
            goto L_0x0984
        L_0x079d:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzg(r10, r9, r15, r5)
            goto L_0x0984
        L_0x07ae:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzl(r10, r9, r15, r5)
            goto L_0x0984
        L_0x07bf:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzm(r10, r9, r15, r5)
            goto L_0x0984
        L_0x07d0:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzi(r10, r9, r15, r5)
            goto L_0x0984
        L_0x07e1:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzb(r10, r9, r15)
            goto L_0x0984
        L_0x07f2:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmf r11 = r13.zzap(r8)
            com.google.android.gms.internal.drive.zzmh.zza((int) r10, (java.util.List<?>) r9, (com.google.android.gms.internal.drive.zzns) r15, (com.google.android.gms.internal.drive.zzmf) r11)
            goto L_0x0984
        L_0x0807:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zza((int) r10, (java.util.List<java.lang.String>) r9, (com.google.android.gms.internal.drive.zzns) r15)
            goto L_0x0984
        L_0x0818:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzn(r10, r9, r15, r5)
            goto L_0x0984
        L_0x0829:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzk(r10, r9, r15, r5)
            goto L_0x0984
        L_0x083a:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzf(r10, r9, r15, r5)
            goto L_0x0984
        L_0x084b:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzh(r10, r9, r15, r5)
            goto L_0x0984
        L_0x085c:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzd(r10, r9, r15, r5)
            goto L_0x0984
        L_0x086d:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzc(r10, r9, r15, r5)
            goto L_0x0984
        L_0x087e:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zzb((int) r10, (java.util.List<java.lang.Float>) r9, (com.google.android.gms.internal.drive.zzns) r15, (boolean) r5)
            goto L_0x0984
        L_0x088f:
            int[] r10 = r13.zzud
            r10 = r10[r8]
            r9 = r9 & r6
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.drive.zznd.zzo(r14, r11)
            java.util.List r9 = (java.util.List) r9
            com.google.android.gms.internal.drive.zzmh.zza((int) r10, (java.util.List<java.lang.Double>) r9, (com.google.android.gms.internal.drive.zzns) r15, (boolean) r5)
            goto L_0x0984
        L_0x08a0:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            goto L_0x0537
        L_0x08a8:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = com.google.android.gms.internal.drive.zznd.zzk(r14, r11)
            goto L_0x0552
        L_0x08b6:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = com.google.android.gms.internal.drive.zznd.zzj(r14, r11)
            goto L_0x0563
        L_0x08c4:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = com.google.android.gms.internal.drive.zznd.zzk(r14, r11)
            goto L_0x0574
        L_0x08d2:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = com.google.android.gms.internal.drive.zznd.zzj(r14, r11)
            goto L_0x0585
        L_0x08e0:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = com.google.android.gms.internal.drive.zznd.zzj(r14, r11)
            goto L_0x0596
        L_0x08ee:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = com.google.android.gms.internal.drive.zznd.zzj(r14, r11)
            goto L_0x05a7
        L_0x08fc:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            goto L_0x05b2
        L_0x0904:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            goto L_0x05c5
        L_0x090c:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            goto L_0x05da
        L_0x0914:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            boolean r9 = com.google.android.gms.internal.drive.zznd.zzl(r14, r11)
            goto L_0x05f1
        L_0x0922:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = com.google.android.gms.internal.drive.zznd.zzj(r14, r11)
            goto L_0x0602
        L_0x0930:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = com.google.android.gms.internal.drive.zznd.zzk(r14, r11)
            goto L_0x0613
        L_0x093e:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            int r9 = com.google.android.gms.internal.drive.zznd.zzj(r14, r11)
            goto L_0x0624
        L_0x094c:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = com.google.android.gms.internal.drive.zznd.zzk(r14, r11)
            goto L_0x0635
        L_0x095a:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            long r11 = com.google.android.gms.internal.drive.zznd.zzk(r14, r11)
            goto L_0x0646
        L_0x0968:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            float r9 = com.google.android.gms.internal.drive.zznd.zzm(r14, r11)
            goto L_0x0657
        L_0x0976:
            boolean r11 = r13.zza(r14, (int) r8)
            if (r11 == 0) goto L_0x0984
            r9 = r9 & r6
            long r11 = (long) r9
            double r11 = com.google.android.gms.internal.drive.zznd.zzn(r14, r11)
            goto L_0x0668
        L_0x0984:
            int r8 = r8 + 3
            goto L_0x0500
        L_0x0988:
            if (r1 == 0) goto L_0x099e
            com.google.android.gms.internal.drive.zzjy<?> r2 = r13.zzus
            r2.zza(r15, r1)
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x099c
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            goto L_0x0988
        L_0x099c:
            r1 = r3
            goto L_0x0988
        L_0x099e:
            com.google.android.gms.internal.drive.zzmx<?, ?> r0 = r13.zzur
            zza(r0, r14, (com.google.android.gms.internal.drive.zzns) r15)
            return
        L_0x09a4:
            r13.zzb(r14, (com.google.android.gms.internal.drive.zzns) r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zza(java.lang.Object, com.google.android.gms.internal.drive.zzns):void");
    }

    private final void zza(T t2, T t3, int i2) {
        long zzas = (long) (zzas(i2) & 1048575);
        if (zza(t3, i2)) {
            Object zzo = zznd.zzo(t2, zzas);
            Object zzo2 = zznd.zzo(t3, zzas);
            if (zzo != null && zzo2 != null) {
                zznd.zza((Object) t2, zzas, zzkm.zza(zzo, zzo2));
                zzb(t2, i2);
            } else if (zzo2 != null) {
                zznd.zza((Object) t2, zzas, zzo2);
                zzb(t2, i2);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0228, code lost:
        if (r0 == r15) goto L_0x01ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0087, code lost:
        r0.putLong(r1, r2, r4);
        r0 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008b, code lost:
        r1 = r7;
        r2 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009d, code lost:
        r9.putInt(r14, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a1, code lost:
        r24 = r7;
        r15 = r8;
        r18 = r9;
        r19 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ab, code lost:
        if (r6 == 0) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ad, code lost:
        r0 = com.google.android.gms.internal.drive.zziy.zza(r12, r8, r11);
        r1 = r11.zznk;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00bb, code lost:
        r1 = r11.zznm;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00bd, code lost:
        r9.putObject(r14, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00c0, code lost:
        r2 = r4;
        r1 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0124, code lost:
        r0 = r8 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x012a, code lost:
        if (r6 == 0) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01c8, code lost:
        if (r0 == r15) goto L_0x01ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x020b, code lost:
        if (r0 == r15) goto L_0x01ca;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zza(T r28, byte[] r29, int r30, int r31, com.google.android.gms.internal.drive.zziz r32) {
        /*
            r27 = this;
            r15 = r27
            r14 = r28
            r12 = r29
            r13 = r31
            r11 = r32
            boolean r0 = r15.zzuk
            if (r0 == 0) goto L_0x0245
            sun.misc.Unsafe r9 = zzuc
            r10 = -1
            r16 = 0
            r0 = r30
            r1 = r10
            r2 = r16
        L_0x0018:
            if (r0 >= r13) goto L_0x023c
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x002a
            int r0 = com.google.android.gms.internal.drive.zziy.zza((int) r0, (byte[]) r12, (int) r3, (com.google.android.gms.internal.drive.zziz) r11)
            int r3 = r11.zznk
            r8 = r0
            r17 = r3
            goto L_0x002d
        L_0x002a:
            r17 = r0
            r8 = r3
        L_0x002d:
            int r7 = r17 >>> 3
            r6 = r17 & 7
            if (r7 <= r1) goto L_0x003b
            int r2 = r2 / 3
            int r0 = r15.zzp(r7, r2)
        L_0x0039:
            r4 = r0
            goto L_0x0040
        L_0x003b:
            int r0 = r15.zzau(r7)
            goto L_0x0039
        L_0x0040:
            if (r4 != r10) goto L_0x004d
            r24 = r7
            r2 = r8
            r18 = r9
            r25 = r10
            r19 = r16
            goto L_0x022b
        L_0x004d:
            int[] r0 = r15.zzud
            int r1 = r4 + 1
            r5 = r0[r1]
            r0 = 267386880(0xff00000, float:2.3665827E-29)
            r0 = r0 & r5
            int r3 = r0 >>> 20
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r5
            long r1 = (long) r0
            r0 = 17
            r10 = 2
            if (r3 > r0) goto L_0x0158
            r0 = 1
            switch(r3) {
                case 0: goto L_0x014c;
                case 1: goto L_0x013c;
                case 2: goto L_0x012d;
                case 3: goto L_0x012d;
                case 4: goto L_0x0128;
                case 5: goto L_0x0115;
                case 6: goto L_0x0107;
                case 7: goto L_0x00f0;
                case 8: goto L_0x00de;
                case 9: goto L_0x00c3;
                case 10: goto L_0x00b4;
                case 11: goto L_0x0128;
                case 12: goto L_0x00a9;
                case 13: goto L_0x0107;
                case 14: goto L_0x0115;
                case 15: goto L_0x008f;
                case 16: goto L_0x0071;
                default: goto L_0x0066;
            }
        L_0x0066:
            r19 = r4
            r24 = r7
            r15 = r8
            r18 = r9
        L_0x006d:
            r25 = -1
            goto L_0x020e
        L_0x0071:
            if (r6 != 0) goto L_0x0066
            int r6 = com.google.android.gms.internal.drive.zziy.zzb(r12, r8, r11)
            r19 = r1
            long r0 = r11.zznl
            long r21 = com.google.android.gms.internal.drive.zzjo.zzk(r0)
            r0 = r9
            r2 = r19
            r1 = r28
            r10 = r4
            r4 = r21
        L_0x0087:
            r0.putLong(r1, r2, r4)
            r0 = r6
        L_0x008b:
            r1 = r7
            r2 = r10
        L_0x008d:
            r10 = -1
            goto L_0x0018
        L_0x008f:
            r2 = r1
            r10 = r4
            if (r6 != 0) goto L_0x00a1
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r12, r8, r11)
            int r1 = r11.zznk
            int r1 = com.google.android.gms.internal.drive.zzjo.zzw(r1)
        L_0x009d:
            r9.putInt(r14, r2, r1)
            goto L_0x008b
        L_0x00a1:
            r24 = r7
            r15 = r8
            r18 = r9
            r19 = r10
            goto L_0x006d
        L_0x00a9:
            r2 = r1
            r10 = r4
            if (r6 != 0) goto L_0x00a1
        L_0x00ad:
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r12, r8, r11)
            int r1 = r11.zznk
            goto L_0x009d
        L_0x00b4:
            r2 = r1
            if (r6 != r10) goto L_0x0066
            int r0 = com.google.android.gms.internal.drive.zziy.zze(r12, r8, r11)
        L_0x00bb:
            java.lang.Object r1 = r11.zznm
        L_0x00bd:
            r9.putObject(r14, r2, r1)
        L_0x00c0:
            r2 = r4
            r1 = r7
            goto L_0x008d
        L_0x00c3:
            r2 = r1
            if (r6 != r10) goto L_0x0066
            com.google.android.gms.internal.drive.zzmf r0 = r15.zzap(r4)
            int r0 = com.google.android.gms.internal.drive.zziy.zza((com.google.android.gms.internal.drive.zzmf) r0, (byte[]) r12, (int) r8, (int) r13, (com.google.android.gms.internal.drive.zziz) r11)
            java.lang.Object r1 = r9.getObject(r14, r2)
            if (r1 != 0) goto L_0x00d7
            java.lang.Object r1 = r11.zznm
            goto L_0x00bd
        L_0x00d7:
            java.lang.Object r5 = r11.zznm
            java.lang.Object r1 = com.google.android.gms.internal.drive.zzkm.zza((java.lang.Object) r1, (java.lang.Object) r5)
            goto L_0x00bd
        L_0x00de:
            r2 = r1
            if (r6 != r10) goto L_0x0066
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r5
            if (r0 != 0) goto L_0x00eb
            int r0 = com.google.android.gms.internal.drive.zziy.zzc(r12, r8, r11)
            goto L_0x00bb
        L_0x00eb:
            int r0 = com.google.android.gms.internal.drive.zziy.zzd(r12, r8, r11)
            goto L_0x00bb
        L_0x00f0:
            r2 = r1
            if (r6 != 0) goto L_0x0066
            int r1 = com.google.android.gms.internal.drive.zziy.zzb(r12, r8, r11)
            long r5 = r11.zznl
            r19 = 0
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto L_0x0100
            goto L_0x0102
        L_0x0100:
            r0 = r16
        L_0x0102:
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r14, (long) r2, (boolean) r0)
            r0 = r1
            goto L_0x00c0
        L_0x0107:
            r2 = r1
            r0 = 5
            if (r6 != r0) goto L_0x0066
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r12, r8)
            r9.putInt(r14, r2, r0)
            int r0 = r8 + 4
            goto L_0x00c0
        L_0x0115:
            r2 = r1
            if (r6 != r0) goto L_0x0066
            long r5 = com.google.android.gms.internal.drive.zziy.zzb(r12, r8)
            r0 = r9
            r1 = r28
            r10 = r4
            r4 = r5
            r0.putLong(r1, r2, r4)
        L_0x0124:
            int r0 = r8 + 8
            goto L_0x008b
        L_0x0128:
            r2 = r1
            r10 = r4
            if (r6 != 0) goto L_0x00a1
            goto L_0x00ad
        L_0x012d:
            r2 = r1
            r10 = r4
            if (r6 != 0) goto L_0x00a1
            int r6 = com.google.android.gms.internal.drive.zziy.zzb(r12, r8, r11)
            long r4 = r11.zznl
            r0 = r9
            r1 = r28
            goto L_0x0087
        L_0x013c:
            r2 = r1
            r10 = r4
            r0 = 5
            if (r6 != r0) goto L_0x00a1
            float r0 = com.google.android.gms.internal.drive.zziy.zzd(r12, r8)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r14, (long) r2, (float) r0)
            int r0 = r8 + 4
            goto L_0x008b
        L_0x014c:
            r2 = r1
            r10 = r4
            if (r6 != r0) goto L_0x00a1
            double r0 = com.google.android.gms.internal.drive.zziy.zzc(r12, r8)
            com.google.android.gms.internal.drive.zznd.zza((java.lang.Object) r14, (long) r2, (double) r0)
            goto L_0x0124
        L_0x0158:
            r0 = 27
            if (r3 != r0) goto L_0x0195
            if (r6 != r10) goto L_0x0066
            java.lang.Object r0 = r9.getObject(r14, r1)
            com.google.android.gms.internal.drive.zzkp r0 = (com.google.android.gms.internal.drive.zzkp) r0
            boolean r3 = r0.zzbo()
            if (r3 != 0) goto L_0x017c
            int r3 = r0.size()
            if (r3 != 0) goto L_0x0173
            r3 = 10
            goto L_0x0175
        L_0x0173:
            int r3 = r3 << 1
        L_0x0175:
            com.google.android.gms.internal.drive.zzkp r0 = r0.zzr(r3)
            r9.putObject(r14, r1, r0)
        L_0x017c:
            r5 = r0
            com.google.android.gms.internal.drive.zzmf r0 = r15.zzap(r4)
            r1 = r17
            r2 = r29
            r3 = r8
            r19 = r4
            r4 = r31
            r6 = r32
            int r0 = com.google.android.gms.internal.drive.zziy.zza(r0, r1, r2, r3, r4, r5, r6)
            r1 = r7
            r2 = r19
            goto L_0x008d
        L_0x0195:
            r19 = r4
            r0 = 49
            if (r3 > r0) goto L_0x01e1
            long r4 = (long) r5
            r0 = r27
            r20 = r1
            r1 = r28
            r2 = r29
            r10 = r3
            r3 = r8
            r22 = r4
            r4 = r31
            r5 = r17
            r30 = r6
            r6 = r7
            r24 = r7
            r7 = r30
            r15 = r8
            r8 = r19
            r18 = r9
            r26 = r10
            r25 = -1
            r9 = r22
            r11 = r26
            r12 = r20
            r14 = r32
            int r0 = r0.zza(r1, (byte[]) r2, (int) r3, (int) r4, (int) r5, (int) r6, (int) r7, (int) r8, (long) r9, (int) r11, (long) r12, (com.google.android.gms.internal.drive.zziz) r14)
            if (r0 != r15) goto L_0x01cd
        L_0x01ca:
            r2 = r0
            goto L_0x022b
        L_0x01cd:
            r15 = r27
            r14 = r28
            r12 = r29
            r13 = r31
            r11 = r32
            r9 = r18
            r2 = r19
            r1 = r24
            r10 = r25
            goto L_0x0018
        L_0x01e1:
            r20 = r1
            r26 = r3
            r30 = r6
            r24 = r7
            r15 = r8
            r18 = r9
            r25 = -1
            r0 = 50
            r9 = r26
            r7 = r30
            if (r9 != r0) goto L_0x0210
            if (r7 != r10) goto L_0x020e
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r15
            r4 = r31
            r5 = r19
            r6 = r20
            r8 = r32
            int r0 = r0.zza(r1, (byte[]) r2, (int) r3, (int) r4, (int) r5, (long) r6, (com.google.android.gms.internal.drive.zziz) r8)
            if (r0 != r15) goto L_0x01cd
            goto L_0x01ca
        L_0x020e:
            r2 = r15
            goto L_0x022b
        L_0x0210:
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r15
            r4 = r31
            r8 = r5
            r5 = r17
            r6 = r24
            r10 = r20
            r12 = r19
            r13 = r32
            int r0 = r0.zza(r1, (byte[]) r2, (int) r3, (int) r4, (int) r5, (int) r6, (int) r7, (int) r8, (int) r9, (long) r10, (int) r12, (com.google.android.gms.internal.drive.zziz) r13)
            if (r0 != r15) goto L_0x01cd
            goto L_0x01ca
        L_0x022b:
            com.google.android.gms.internal.drive.zzmy r4 = zzo(r28)
            r0 = r17
            r1 = r29
            r3 = r31
            r5 = r32
            int r0 = com.google.android.gms.internal.drive.zziy.zza((int) r0, (byte[]) r1, (int) r2, (int) r3, (com.google.android.gms.internal.drive.zzmy) r4, (com.google.android.gms.internal.drive.zziz) r5)
            goto L_0x01cd
        L_0x023c:
            r4 = r13
            if (r0 != r4) goto L_0x0240
            return
        L_0x0240:
            com.google.android.gms.internal.drive.zzkq r0 = com.google.android.gms.internal.drive.zzkq.zzdm()
            throw r0
        L_0x0245:
            r4 = r13
            r5 = 0
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r6 = r32
            r0.zza(r1, (byte[]) r2, (int) r3, (int) r4, (int) r5, (com.google.android.gms.internal.drive.zziz) r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzlu.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.drive.zziz):void");
    }

    private final boolean zza(T t2, int i2) {
        if (this.zzuk) {
            int zzas = zzas(i2);
            long j2 = (long) (zzas & 1048575);
            switch ((zzas & 267386880) >>> 20) {
                case 0:
                    return zznd.zzn(t2, j2) != 0.0d;
                case 1:
                    return zznd.zzm(t2, j2) != 0.0f;
                case 2:
                    return zznd.zzk(t2, j2) != 0;
                case 3:
                    return zznd.zzk(t2, j2) != 0;
                case 4:
                    return zznd.zzj(t2, j2) != 0;
                case 5:
                    return zznd.zzk(t2, j2) != 0;
                case 6:
                    return zznd.zzj(t2, j2) != 0;
                case 7:
                    return zznd.zzl(t2, j2);
                case 8:
                    Object zzo = zznd.zzo(t2, j2);
                    if (zzo instanceof String) {
                        return !((String) zzo).isEmpty();
                    }
                    if (zzo instanceof zzjc) {
                        return !zzjc.zznq.equals(zzo);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return zznd.zzo(t2, j2) != null;
                case 10:
                    return !zzjc.zznq.equals(zznd.zzo(t2, j2));
                case 11:
                    return zznd.zzj(t2, j2) != 0;
                case 12:
                    return zznd.zzj(t2, j2) != 0;
                case 13:
                    return zznd.zzj(t2, j2) != 0;
                case 14:
                    return zznd.zzk(t2, j2) != 0;
                case 15:
                    return zznd.zzj(t2, j2) != 0;
                case 16:
                    return zznd.zzk(t2, j2) != 0;
                case 17:
                    return zznd.zzo(t2, j2) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            int zzat = zzat(i2);
            return (zznd.zzj(t2, (long) (zzat & 1048575)) & (1 << (zzat >>> 20))) != 0;
        }
    }

    private final boolean zza(T t2, int i2, int i3) {
        return zznd.zzj(t2, (long) (zzat(i3) & 1048575)) == i2;
    }

    private final boolean zza(T t2, int i2, int i3, int i4) {
        if (this.zzuk) {
            return zza(t2, i2);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zza(Object obj, int i2, zzmf zzmf) {
        return zzmf.zzp(zznd.zzo(obj, (long) (i2 & 1048575)));
    }
}
