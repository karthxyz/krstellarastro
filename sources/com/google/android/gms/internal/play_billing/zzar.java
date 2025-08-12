package com.google.android.gms.internal.play_billing;

import A.a;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

public final class zzar {
    public static final /* synthetic */ int zza = 0;

    static {
        zzar.class.getClassLoader();
    }

    private zzar() {
    }

    public static Parcelable zza(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static void zzb(Parcel parcel) {
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(a.n(dataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    public static void zzc(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }
}
