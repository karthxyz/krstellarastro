package com.google.android.gms.internal.play_billing;

import android.os.Parcel;

public abstract class zzav extends zzaq implements zzaw {
    public zzav() {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
    }

    public final boolean zzb(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 != 1) {
            return false;
        }
        int readInt = parcel.readInt();
        zzar.zzb(parcel);
        zza(readInt);
        return true;
    }
}
