package com.google.android.gms.drive.metadata.internal;

import A.a;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.gms.drive.UserMetadata;
import java.util.Arrays;
import java.util.Collections;

public final class zzu extends zzm<UserMetadata> {
    public zzu(String str, int i2) {
        super(str, Arrays.asList(new String[]{zza(str, "permissionId"), zza(str, "displayName"), zza(str, "picture"), zza(str, "isAuthenticatedUser"), zza(str, "emailAddress")}), Collections.emptyList(), GmsVersion.VERSION_MANCHEGO);
    }

    private static String zza(String str, String str2) {
        StringBuilder sb = new StringBuilder(a.k(a.k(1, str), str2));
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        return sb.toString();
    }

    private final String zzh(String str) {
        return zza(getName(), str);
    }

    public final boolean zzb(DataHolder dataHolder, int i2, int i3) {
        return dataHolder.hasColumn(zzh("permissionId")) && !dataHolder.hasNull(zzh("permissionId"), i2, i3);
    }

    public final /* synthetic */ Object zzc(DataHolder dataHolder, int i2, int i3) {
        String string = dataHolder.getString(zzh("permissionId"), i2, i3);
        if (string != null) {
            return new UserMetadata(string, dataHolder.getString(zzh("displayName"), i2, i3), dataHolder.getString(zzh("picture"), i2, i3), dataHolder.getBoolean(zzh("isAuthenticatedUser"), i2, i3), dataHolder.getString(zzh("emailAddress"), i2, i3));
        }
        return null;
    }
}
