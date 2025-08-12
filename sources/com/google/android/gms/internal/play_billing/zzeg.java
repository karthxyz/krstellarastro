package com.google.android.gms.internal.play_billing;

import com.google.common.math.a;

class zzeg extends zzef {
    protected final byte[] zza;

    public zzeg(byte[] bArr) {
        super((zzeh) null);
        bArr.getClass();
        this.zza = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzei) || zzd() != ((zzei) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzeg)) {
            return obj.equals(this);
        }
        zzeg zzeg = (zzeg) obj;
        int zzi = zzi();
        int zzi2 = zzeg.zzi();
        if (zzi != 0 && zzi2 != 0 && zzi != zzi2) {
            return false;
        }
        int zzd = zzd();
        if (zzd > zzeg.zzd()) {
            throw new IllegalArgumentException("Length too large: " + zzd + zzd());
        } else if (zzd <= zzeg.zzd()) {
            byte[] bArr = this.zza;
            byte[] bArr2 = zzeg.zza;
            zzeg.zzc();
            int i2 = 0;
            int i3 = 0;
            while (i2 < zzd) {
                if (bArr[i2] != bArr2[i3]) {
                    return false;
                }
                i2++;
                i3++;
            }
            return true;
        } else {
            throw new IllegalArgumentException(a.f("Ran off end of other: 0, ", zzd, zzeg.zzd(), ", "));
        }
    }

    public byte zza(int i2) {
        return this.zza[i2];
    }

    public byte zzb(int i2) {
        return this.zza[i2];
    }

    public int zzc() {
        return 0;
    }

    public int zzd() {
        return this.zza.length;
    }

    public final int zze(int i2, int i3, int i4) {
        return zzfo.zzb(i2, this.zza, 0, i4);
    }

    public final zzei zzf(int i2, int i3) {
        int zzh = zzei.zzh(0, i3, zzd());
        return zzh == 0 ? zzei.zzb : new zzec(this.zza, 0, zzh);
    }

    public final void zzg(zzdz zzdz) {
        ((zzem) zzdz).zzc(this.zza, 0, zzd());
    }
}
