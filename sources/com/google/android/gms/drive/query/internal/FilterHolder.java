package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.query.Filter;

@SafeParcelable.Class(creator = "FilterHolderCreator")
@SafeParcelable.Reserved({1000})
public class FilterHolder extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FilterHolder> CREATOR = new zzh();
    private final Filter zzbc;
    @SafeParcelable.Field(id = 1)
    private final zzb<?> zzmd;
    @SafeParcelable.Field(id = 2)
    private final zzd zzme;
    @SafeParcelable.Field(id = 3)
    private final zzr zzmf;
    @SafeParcelable.Field(id = 4)
    private final zzv zzmg;
    @SafeParcelable.Field(id = 5)
    private final zzp<?> zzmh;
    @SafeParcelable.Field(id = 6)
    private final zzt zzmi;
    @SafeParcelable.Field(id = 7)
    private final zzn zzmj;
    @SafeParcelable.Field(id = 8)
    private final zzl zzmk;
    @SafeParcelable.Field(id = 9)
    private final zzz zzml;

    public FilterHolder(Filter filter) {
        Preconditions.checkNotNull(filter, "Null filter.");
        zzz zzz = null;
        zzb<?> zzb = filter instanceof zzb ? (zzb) filter : null;
        this.zzmd = zzb;
        zzd zzd = filter instanceof zzd ? (zzd) filter : null;
        this.zzme = zzd;
        zzr zzr = filter instanceof zzr ? (zzr) filter : null;
        this.zzmf = zzr;
        zzv zzv = filter instanceof zzv ? (zzv) filter : null;
        this.zzmg = zzv;
        zzp<?> zzp = filter instanceof zzp ? (zzp) filter : null;
        this.zzmh = zzp;
        zzt zzt = filter instanceof zzt ? (zzt) filter : null;
        this.zzmi = zzt;
        zzn zzn = filter instanceof zzn ? (zzn) filter : null;
        this.zzmj = zzn;
        zzl zzl = filter instanceof zzl ? (zzl) filter : null;
        this.zzmk = zzl;
        zzz = filter instanceof zzz ? (zzz) filter : zzz;
        this.zzml = zzz;
        if (zzb == null && zzd == null && zzr == null && zzv == null && zzp == null && zzt == null && zzn == null && zzl == null && zzz == null) {
            throw new IllegalArgumentException("Invalid filter type.");
        }
        this.zzbc = filter;
    }

    public final Filter getFilter() {
        return this.zzbc;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zzmd, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzme, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzmf, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzmg, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zzmh, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzmi, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zzmj, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzmk, i2, false);
        SafeParcelWriter.writeParcelable(parcel, 9, this.zzml, i2, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    @SafeParcelable.Constructor
    public FilterHolder(@SafeParcelable.Param(id = 1) zzb<?> zzb, @SafeParcelable.Param(id = 2) zzd zzd, @SafeParcelable.Param(id = 3) zzr zzr, @SafeParcelable.Param(id = 4) zzv zzv, @SafeParcelable.Param(id = 5) zzp<?> zzp, @SafeParcelable.Param(id = 6) zzt zzt, @SafeParcelable.Param(id = 7) zzn<?> zzn, @SafeParcelable.Param(id = 8) zzl zzl, @SafeParcelable.Param(id = 9) zzz zzz) {
        this.zzmd = zzb;
        this.zzme = zzd;
        this.zzmf = zzr;
        this.zzmg = zzv;
        this.zzmh = zzp;
        this.zzmi = zzt;
        this.zzmj = zzn;
        this.zzmk = zzl;
        this.zzml = zzz;
        if (zzb != null) {
            this.zzbc = zzb;
        } else if (zzd != null) {
            this.zzbc = zzd;
        } else if (zzr != null) {
            this.zzbc = zzr;
        } else if (zzv != null) {
            this.zzbc = zzv;
        } else if (zzp != null) {
            this.zzbc = zzp;
        } else if (zzt != null) {
            this.zzbc = zzt;
        } else if (zzn != null) {
            this.zzbc = zzn;
        } else if (zzl != null) {
            this.zzbc = zzl;
        } else if (zzz != null) {
            this.zzbc = zzz;
        } else {
            throw new IllegalArgumentException("At least one filter must be set.");
        }
    }
}
