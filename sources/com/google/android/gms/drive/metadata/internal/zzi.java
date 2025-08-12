package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.gms.drive.metadata.zza;

public class zzi extends zza<Long> {
    public zzi(String str, int i2) {
        super(str, GmsVersion.VERSION_JARLSBERG);
    }

    public final /* synthetic */ void zza(Bundle bundle, Object obj) {
        bundle.putLong(getName(), ((Long) obj).longValue());
    }

    public final /* synthetic */ Object zzb(Bundle bundle) {
        return Long.valueOf(bundle.getLong(getName()));
    }

    public final /* synthetic */ Object zzc(DataHolder dataHolder, int i2, int i3) {
        return Long.valueOf(dataHolder.getLong(getName(), i2, i3));
    }
}
