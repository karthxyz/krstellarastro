package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.metadata.zza;

public class zzt extends zza<String> {
    public zzt(String str, int i2) {
        super(str, i2);
    }

    public final /* synthetic */ void zza(Bundle bundle, Object obj) {
        bundle.putString(getName(), (String) obj);
    }

    public final /* synthetic */ Object zzb(Bundle bundle) {
        return bundle.getString(getName());
    }

    public final /* synthetic */ Object zzc(DataHolder dataHolder, int i2, int i3) {
        return dataHolder.getString(getName(), i2, i3);
    }
}
