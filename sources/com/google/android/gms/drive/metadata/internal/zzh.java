package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.gms.drive.metadata.zza;

public final class zzh extends zza<Integer> {
    public zzh(String str, int i2) {
        super(str, GmsVersion.VERSION_JARLSBERG);
    }

    public final /* synthetic */ void zza(Bundle bundle, Object obj) {
        bundle.putInt(getName(), ((Integer) obj).intValue());
    }

    public final /* synthetic */ Object zzb(Bundle bundle) {
        return Integer.valueOf(bundle.getInt(getName()));
    }

    public final /* synthetic */ Object zzc(DataHolder dataHolder, int i2, int i3) {
        return Integer.valueOf(dataHolder.getInteger(getName(), i2, i3));
    }
}
