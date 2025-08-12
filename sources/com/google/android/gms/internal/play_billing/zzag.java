package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;

public abstract class zzag extends zzaq implements zzah {
    public zzag() {
        super("com.android.vending.billing.IInAppBillingIsAlternativeBillingOnlyAvailableCallback");
    }

    public final boolean zzb(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 != 1) {
            return false;
        }
        zzar.zzb(parcel);
        zza((Bundle) zzar.zza(parcel, Bundle.CREATOR));
        return true;
    }
}
