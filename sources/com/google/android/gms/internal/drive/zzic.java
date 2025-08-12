package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.gms.drive.metadata.SearchableMetadataField;
import com.google.android.gms.drive.metadata.internal.zzb;

public final class zzic extends zzb implements SearchableMetadataField<Boolean> {
    public zzic(String str, int i2) {
        super(str, GmsVersion.VERSION_HALLOUMI);
    }

    /* renamed from: zze */
    public final Boolean zzc(DataHolder dataHolder, int i2, int i3) {
        return Boolean.valueOf(dataHolder.getInteger(getName(), i2, i3) != 0);
    }
}
