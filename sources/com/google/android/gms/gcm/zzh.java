package com.google.android.gms.gcm;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.gcm.zzd;

public final class zzh extends zzd implements zzg {
    public zzh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gcm.INetworkTaskCallback");
    }

    public final void zzf(int i2) {
        Parcel zzd = zzd();
        zzd.writeInt(i2);
        zzd(2, zzd);
    }
}
