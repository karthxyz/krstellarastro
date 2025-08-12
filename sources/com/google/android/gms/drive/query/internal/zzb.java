package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.SearchableMetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

@SafeParcelable.Class(creator = "ComparisonFilterCreator")
@SafeParcelable.Reserved({1000})
public final class zzb<T> extends zza {
    public static final zzc CREATOR = new zzc();
    @SafeParcelable.Field(id = 1)
    private final zzx zzlz;
    @SafeParcelable.Field(id = 2)
    private final MetadataBundle zzma;
    private final MetadataField<T> zzmb;

    public zzb(zzx zzx, SearchableMetadataField<T> searchableMetadataField, T t2) {
        this(zzx, MetadataBundle.zza(searchableMetadataField, t2));
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zzlz, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzma, i2, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final <F> F zza(zzj<F> zzj) {
        zzx zzx = this.zzlz;
        MetadataField<T> metadataField = this.zzmb;
        return zzj.zza(zzx, metadataField, this.zzma.zza(metadataField));
    }

    @SafeParcelable.Constructor
    public zzb(@SafeParcelable.Param(id = 1) zzx zzx, @SafeParcelable.Param(id = 2) MetadataBundle metadataBundle) {
        this.zzlz = zzx;
        this.zzma = metadataBundle;
        this.zzmb = zzi.zza(metadataBundle);
    }
}
