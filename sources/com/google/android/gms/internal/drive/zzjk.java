package com.google.android.gms.internal.drive;

final class zzjk {
    private final byte[] buffer;
    private final zzjr zznx;

    private zzjk(int i2) {
        byte[] bArr = new byte[i2];
        this.buffer = bArr;
        this.zznx = zzjr.zzb(bArr);
    }

    public final zzjc zzbx() {
        this.zznx.zzcb();
        return new zzjm(this.buffer);
    }

    public final zzjr zzby() {
        return this.zznx;
    }

    public /* synthetic */ zzjk(int i2, zzjd zzjd) {
        this(i2);
    }
}
