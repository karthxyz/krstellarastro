package com.google.android.gms.internal.fido;

import com.google.common.primitives.UnsignedBytes;
import java.math.RoundingMode;

class zzbe extends zzbf {
    final zzbb zzb;
    final Character zzc;

    public zzbe(zzbb zzbb, Character ch) {
        this.zzb = zzbb;
        if (ch == null || !zzbb.zzb('=')) {
            this.zzc = ch;
        } else {
            throw new IllegalArgumentException(zzan.zza("Padding character %s was already in alphabet", ch));
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbe) {
            zzbe zzbe = (zzbe) obj;
            if (this.zzb.equals(zzbe.zzb)) {
                Character ch = this.zzc;
                Character ch2 = zzbe.zzc;
                if (ch != ch2) {
                    return ch != null && ch.equals(ch2);
                }
                return true;
            }
        }
    }

    public final int hashCode() {
        int hashCode = this.zzb.hashCode();
        Character ch = this.zzc;
        return hashCode ^ (ch == null ? 0 : ch.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.zzb);
        if (8 % this.zzb.zzb != 0) {
            if (this.zzc == null) {
                str = ".omitPadding()";
            } else {
                sb.append(".withPadChar('");
                sb.append(this.zzc);
                str = "')";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public void zza(Appendable appendable, byte[] bArr, int i2, int i3) {
        int i4 = 0;
        zzam.zze(0, i3, bArr.length);
        while (i4 < i3) {
            zzc(appendable, bArr, i4, Math.min(this.zzb.zzd, i3 - i4));
            i4 += this.zzb.zzd;
        }
    }

    public final int zzb(int i2) {
        zzbb zzbb = this.zzb;
        return zzbh.zza(i2, zzbb.zzd, RoundingMode.CEILING) * zzbb.zzc;
    }

    public final void zzc(Appendable appendable, byte[] bArr, int i2, int i3) {
        zzam.zze(i2, i2 + i3, bArr.length);
        int i4 = 0;
        zzam.zzc(i3 <= this.zzb.zzd);
        long j2 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            j2 = (j2 | ((long) (bArr[i2 + i5] & UnsignedBytes.MAX_VALUE))) << 8;
        }
        int i6 = ((i3 + 1) * 8) - this.zzb.zzb;
        while (i4 < i3 * 8) {
            zzbb zzbb = this.zzb;
            appendable.append(zzbb.zza(zzbb.zza & ((int) (j2 >>> (i6 - i4)))));
            i4 += this.zzb.zzb;
        }
        if (this.zzc != null) {
            while (i4 < this.zzb.zzd * 8) {
                this.zzc.getClass();
                appendable.append('=');
                i4 += this.zzb.zzb;
            }
        }
    }

    public zzbe(String str, String str2, Character ch) {
        this(new zzbb(str, str2.toCharArray()), ch);
    }
}
