package com.google.android.gms.internal.drive;

final class zzjh extends zzjm {
    private final int zznv;
    private final int zznw;

    public zzjh(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzjc.zzb(i2, i2 + i3, bArr.length);
        this.zznv = i2;
        this.zznw = i3;
    }

    public final int size() {
        return this.zznw;
    }

    public final int zzbw() {
        return this.zznv;
    }

    public final byte zzs(int i2) {
        int size = size();
        if (((size - (i2 + 1)) | i2) >= 0) {
            return this.zzny[this.zznv + i2];
        }
        if (i2 < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i2);
        sb2.append(", ");
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    public final byte zzt(int i2) {
        return this.zzny[this.zznv + i2];
    }
}
