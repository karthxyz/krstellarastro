package com.google.android.gms.internal.play_billing;

import A.a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

public abstract class zzei implements Iterable, Serializable {
    public static final zzei zzb = new zzeg(zzfo.zzb);
    private int zza = 0;

    static {
        int i2 = zzdv.zza;
    }

    public static int zzh(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(a.p("Beginning index: ", i2, " < 0"));
        } else if (i3 < i2) {
            throw new IndexOutOfBoundsException(com.google.common.math.a.f("Beginning index larger than ending index: ", i2, i3, ", "));
        } else {
            throw new IndexOutOfBoundsException(com.google.common.math.a.f("End index: ", i3, i4, " >= "));
        }
    }

    public static zzei zzj(byte[] bArr, int i2, int i3) {
        zzh(i2, i2 + i3, bArr.length);
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return new zzeg(bArr2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i2 = this.zza;
        if (i2 == 0) {
            int zzd = zzd();
            i2 = zze(zzd, 0, zzd);
            if (i2 == 0) {
                i2 = 1;
            }
            this.zza = i2;
        }
        return i2;
    }

    public final /* synthetic */ Iterator iterator() {
        return new zzea(this);
    }

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int zzd = zzd();
        if (zzd() <= 50) {
            str = zzhf.zza(this);
        } else {
            str = zzhf.zza(zzf(0, 47)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(zzd);
        sb.append(" contents=\"");
        return com.google.common.math.a.j(sb, str, "\">");
    }

    public abstract byte zza(int i2);

    public abstract byte zzb(int i2);

    public abstract int zzd();

    public abstract int zze(int i2, int i3, int i4);

    public abstract zzei zzf(int i2, int i3);

    public abstract void zzg(zzdz zzdz);

    public final int zzi() {
        return this.zza;
    }
}
