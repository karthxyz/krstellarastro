package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.events.zze;
import com.google.android.gms.drive.events.zzt;
import com.google.android.gms.drive.events.zzx;

@SafeParcelable.Class(creator = "AddEventListenerRequestCreator")
@SafeParcelable.Reserved({1})
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();
    @SafeParcelable.Field(id = 4)
    private final zze zzbv;
    @SafeParcelable.Field(id = 3)
    final int zzda;
    @SafeParcelable.Field(id = 5)
    private final zzx zzdb;
    @SafeParcelable.Field(id = 6)
    private final zzt zzdc;
    @SafeParcelable.Field(id = 2)
    final DriveId zzk;

    public zzj(int i2, DriveId driveId) {
        this((DriveId) Preconditions.checkNotNull(driveId), 1, (zze) null, (zzx) null, (zzt) null);
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzk, i2, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzda);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzbv, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zzdb, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzdc, i2, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzj(@SafeParcelable.Param(id = 2) DriveId driveId, @SafeParcelable.Param(id = 3) int i2, @SafeParcelable.Param(id = 4) zze zze, @SafeParcelable.Param(id = 5) zzx zzx, @SafeParcelable.Param(id = 6) zzt zzt) {
        this.zzk = driveId;
        this.zzda = i2;
        this.zzbv = zze;
        this.zzdb = zzx;
        this.zzdc = zzt;
    }
}
