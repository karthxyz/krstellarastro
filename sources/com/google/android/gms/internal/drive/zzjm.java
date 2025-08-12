package com.google.android.gms.internal.drive;

import java.nio.charset.Charset;

class zzjm extends zzjl {
    protected final byte[] zzny;

    public zzjm(byte[] bArr) {
        bArr.getClass();
        this.zzny = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjc) || size() != ((zzjc) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof zzjm)) {
            return obj.equals(this);
        }
        zzjm zzjm = (zzjm) obj;
        int zzbv = zzbv();
        int zzbv2 = zzjm.zzbv();
        if (zzbv == 0 || zzbv2 == 0 || zzbv == zzbv2) {
            return zza((zzjc) zzjm, 0, size());
        }
        return false;
    }

    public int size() {
        return this.zzny.length;
    }

    public final int zza(int i2, int i3, int i4) {
        return zzkm.zza(i2, this.zzny, zzbw(), i4);
    }

    public final boolean zzbu() {
        int zzbw = zzbw();
        return zznf.zze(this.zzny, zzbw, size() + zzbw);
    }

    public int zzbw() {
        return 0;
    }

    public byte zzs(int i2) {
        return this.zzny[i2];
    }

    public byte zzt(int i2) {
        return this.zzny[i2];
    }

    public final zzjc zza(int i2, int i3) {
        int zzb = zzjc.zzb(0, i3, size());
        return zzb == 0 ? zzjc.zznq : new zzjh(this.zzny, zzbw(), zzb);
    }

    public final String zza(Charset charset) {
        return new String(this.zzny, zzbw(), size(), charset);
    }

    public final void zza(zzjb zzjb) {
        zzjb.zza(this.zzny, zzbw(), size());
    }

    public final boolean zza(zzjc zzjc, int i2, int i3) {
        if (i3 > zzjc.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i3);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        } else if (i3 > zzjc.size()) {
            int size2 = zzjc.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        } else if (!(zzjc instanceof zzjm)) {
            return zzjc.zza(0, i3).equals(zza(0, i3));
        } else {
            zzjm zzjm = (zzjm) zzjc;
            byte[] bArr = this.zzny;
            byte[] bArr2 = zzjm.zzny;
            int zzbw = zzbw() + i3;
            int zzbw2 = zzbw();
            int zzbw3 = zzjm.zzbw();
            while (zzbw2 < zzbw) {
                if (bArr[zzbw2] != bArr2[zzbw3]) {
                    return false;
                }
                zzbw2++;
                zzbw3++;
            }
            return true;
        }
    }
}
