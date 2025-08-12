package com.google.android.gms.internal.drive;

import android.os.Parcel;

public abstract class zzet extends zzb implements zzes {
    public zzet() {
        super("com.google.android.gms.drive.internal.IEventCallback");
    }

    public final boolean dispatchTransaction(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 != 1) {
            return false;
        }
        zzc((zzfp) zzc.zza(parcel, zzfp.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
