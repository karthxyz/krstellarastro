package com.google.android.gms.internal.play_billing;

import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class zzep extends zzdz {
    public static final /* synthetic */ int zzb = 0;
    private static final Logger zzc = Logger.getLogger(zzep.class.getName());
    /* access modifiers changed from: private */
    public static final boolean zzd = zzho.zzx();
    zzeq zza;

    private zzep() {
        throw null;
    }

    public static int zzA(zzgl zzgl, zzgv zzgv) {
        int zze = ((zzds) zzgl).zze(zzgv);
        return zzC(zze) + zze;
    }

    public static int zzB(String str) {
        int i2;
        try {
            i2 = zzhr.zzc(str);
        } catch (zzhq unused) {
            i2 = str.getBytes(zzfo.zza).length;
        }
        return zzC(i2) + i2;
    }

    public static int zzC(int i2) {
        return (352 - (Integer.numberOfLeadingZeros(i2) * 9)) >>> 6;
    }

    public static int zzD(long j2) {
        return (640 - (Long.numberOfLeadingZeros(j2) * 9)) >>> 6;
    }

    @Deprecated
    public static int zzy(int i2, zzgl zzgl, zzgv zzgv) {
        int zzC = zzC(i2 << 3);
        return ((zzds) zzgl).zze(zzgv) + zzC + zzC;
    }

    public static int zzz(zzgl zzgl) {
        int zzj = zzgl.zzj();
        return zzC(zzj) + zzj;
    }

    public final void zzE() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzF(String str, zzhq zzhq) {
        zzc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", zzhq);
        byte[] bytes = str.getBytes(zzfo.zza);
        try {
            int length = bytes.length;
            zzv(length);
            zzm(bytes, 0, length);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen(e2);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b3);

    public abstract void zzd(int i2, boolean z2);

    public abstract void zze(int i2, zzei zzei);

    public abstract void zzg(int i2, int i3);

    public abstract void zzh(int i2);

    public abstract void zzi(int i2, long j2);

    public abstract void zzj(long j2);

    public abstract void zzk(int i2, int i3);

    public abstract void zzl(int i2);

    public abstract void zzm(byte[] bArr, int i2, int i3);

    public abstract void zzn(int i2, zzgl zzgl, zzgv zzgv);

    public abstract void zzp(int i2, zzgl zzgl);

    public abstract void zzq(int i2, zzei zzei);

    public abstract void zzr(int i2, String str);

    public abstract void zzt(int i2, int i3);

    public abstract void zzu(int i2, int i3);

    public abstract void zzv(int i2);

    public abstract void zzw(int i2, long j2);

    public abstract void zzx(long j2);

    public /* synthetic */ zzep(zzeo zzeo) {
    }
}
