package com.google.android.gms.internal.drive;

import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;

public abstract class zzjc implements Serializable, Iterable<Byte> {
    public static final zzjc zznq = new zzjm(zzkm.zzsn);
    private static final zzji zznr = (zzix.zzbr() ? new zzjn((zzjd) null) : new zzjg((zzjd) null));
    private static final Comparator<zzjc> zznt = new zzje();
    private int zzns = 0;

    /* access modifiers changed from: private */
    public static int zza(byte b3) {
        return b3 & UnsignedBytes.MAX_VALUE;
    }

    public static zzjc zzk(String str) {
        return new zzjm(str.getBytes(zzkm.UTF_8));
    }

    public static zzjk zzu(int i2) {
        return new zzjk(i2, (zzjd) null);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i2 = this.zzns;
        if (i2 == 0) {
            int size = size();
            i2 = zza(size, 0, size);
            if (i2 == 0) {
                i2 = 1;
            }
            this.zzns = i2;
        }
        return i2;
    }

    public /* synthetic */ Iterator iterator() {
        return new zzjd(this);
    }

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size())});
    }

    public abstract int zza(int i2, int i3, int i4);

    public abstract zzjc zza(int i2, int i3);

    public abstract String zza(Charset charset);

    public abstract void zza(zzjb zzjb);

    public final String zzbt() {
        return size() == 0 ? "" : zza(zzkm.UTF_8);
    }

    public abstract boolean zzbu();

    public final int zzbv() {
        return this.zzns;
    }

    public abstract byte zzs(int i2);

    public abstract byte zzt(int i2);

    public static int zzb(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i2);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        } else if (i3 < i2) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(i3);
            throw new IndexOutOfBoundsException(sb2.toString());
        } else {
            StringBuilder sb3 = new StringBuilder(37);
            sb3.append("End index: ");
            sb3.append(i3);
            sb3.append(" >= ");
            sb3.append(i4);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    public static zzjc zzb(byte[] bArr, int i2, int i3) {
        zzb(i2, i2 + i3, bArr.length);
        return new zzjm(zznr.zzc(bArr, i2, i3));
    }
}
