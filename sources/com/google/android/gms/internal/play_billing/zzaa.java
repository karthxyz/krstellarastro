package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;

public abstract class zzaa extends zzaq implements zzab {
    public zzaa() {
        super("com.android.vending.billing.IInAppBillingGetAlternativeBillingOnlyDialogIntentCallback");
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
