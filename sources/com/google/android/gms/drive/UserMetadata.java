package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.common.math.a;

@ShowFirstParty
@SafeParcelable.Class(creator = "UserMetadataCreator")
@SafeParcelable.Reserved({1})
public class UserMetadata extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserMetadata> CREATOR = new zzt();
    @SafeParcelable.Field(id = 2)
    private final String zzbo;
    @SafeParcelable.Field(id = 3)
    private final String zzbp;
    @SafeParcelable.Field(id = 4)
    private final String zzbq;
    @SafeParcelable.Field(id = 5)
    private final boolean zzbr;
    @SafeParcelable.Field(id = 6)
    private final String zzbs;

    @SafeParcelable.Constructor
    public UserMetadata(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) String str3, @SafeParcelable.Param(id = 5) boolean z2, @SafeParcelable.Param(id = 6) String str4) {
        this.zzbo = str;
        this.zzbp = str2;
        this.zzbq = str3;
        this.zzbr = z2;
        this.zzbs = str4;
    }

    public String toString() {
        String str = this.zzbo;
        String str2 = this.zzbp;
        String str3 = this.zzbq;
        boolean z2 = this.zzbr;
        String str4 = this.zzbs;
        StringBuilder sb = new StringBuilder("Permission ID: '");
        sb.append(str);
        sb.append("', Display Name: '");
        sb.append(str2);
        sb.append("', Picture URL: '");
        sb.append(str3);
        sb.append("', Authenticated User: ");
        sb.append(z2);
        sb.append(", Email: '");
        return a.j(sb, str4, "'");
    }

    public void writeToParcel(Parcel parcel, int i2) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zzbo, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzbp, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzbq, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzbr);
        SafeParcelWriter.writeString(parcel, 6, this.zzbs, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
