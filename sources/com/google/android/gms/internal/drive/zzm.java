package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import com.google.android.gms.drive.zzn;

@SafeParcelable.Class(creator = "CloseContentsAndUpdateMetadataRequestCreator")
@SafeParcelable.Reserved({1})
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new zzn();
    @SafeParcelable.Field(id = 6)
    private final String zzan;
    @SafeParcelable.Field(id = 5)
    private final boolean zzao;
    @SafeParcelable.Field(defaultValue = "true", id = 10)
    private final boolean zzat;
    @SafeParcelable.Field(id = 2)
    private final DriveId zzdd;
    @SafeParcelable.Field(id = 3)
    private final MetadataBundle zzde;
    @SafeParcelable.Field(id = 4)
    private final Contents zzdf;
    @SafeParcelable.Field(id = 7)
    private final int zzdg;
    @SafeParcelable.Field(id = 8)
    private final int zzdh;
    @SafeParcelable.Field(id = 9)
    private final boolean zzdi;

    @VisibleForTesting
    public zzm(DriveId driveId, MetadataBundle metadataBundle, int i2, boolean z2, zzn zzn) {
        this(driveId, metadataBundle, (Contents) null, zzn.zzm(), zzn.zzl(), zzn.zzn(), i2, z2, zzn.zzp());
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzdd, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzde, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzdf, i2, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzao);
        SafeParcelWriter.writeString(parcel, 6, this.zzan, false);
        SafeParcelWriter.writeInt(parcel, 7, this.zzdg);
        SafeParcelWriter.writeInt(parcel, 8, this.zzdh);
        SafeParcelWriter.writeBoolean(parcel, 9, this.zzdi);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzat);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzm(@SafeParcelable.Param(id = 2) DriveId driveId, @SafeParcelable.Param(id = 3) MetadataBundle metadataBundle, @SafeParcelable.Param(id = 4) Contents contents, @SafeParcelable.Param(id = 5) boolean z2, @SafeParcelable.Param(id = 6) String str, @SafeParcelable.Param(id = 7) int i2, @SafeParcelable.Param(id = 8) int i3, @SafeParcelable.Param(id = 9) boolean z3, @SafeParcelable.Param(id = 10) boolean z4) {
        this.zzdd = driveId;
        this.zzde = metadataBundle;
        this.zzdf = contents;
        this.zzao = z2;
        this.zzan = str;
        this.zzdg = i2;
        this.zzdh = i3;
        this.zzdi = z3;
        this.zzat = z4;
    }
}
