package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.gms.drive.metadata.internal.zzm;
import java.util.Collection;

final class zzhu extends zzm<BitmapTeleporter> {
    public zzhu(String str, Collection collection, Collection collection2, int i2) {
        super(str, collection, collection2, GmsVersion.VERSION_KENAFA);
    }

    public final /* synthetic */ Object zzc(DataHolder dataHolder, int i2, int i3) {
        throw new IllegalStateException("Thumbnail field is write only");
    }
}
