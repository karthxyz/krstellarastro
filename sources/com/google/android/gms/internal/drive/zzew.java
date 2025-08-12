package com.google.android.gms.internal.drive;

import android.os.IBinder;
import android.os.Parcel;

public final class zzew extends zza implements zzeu {
    public zzew(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.drive.internal.IEventReleaseCallback");
    }

    public final void zza(boolean z2) {
        Parcel zza = zza();
        zzc.writeBoolean(zza, z2);
        zzc(1, zza);
    }
}
