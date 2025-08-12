package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.util.GmsVersion;
import com.google.android.gms.drive.DriveFolder;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.zzm;
import java.util.Arrays;

public final class zzim extends zzm<DriveId> {
    public static final zzim zzlj = new zzim();

    private zzim() {
        super("driveId", Arrays.asList(new String[]{"sqlId", "resourceId", "mimeType"}), Arrays.asList(new String[]{"dbInstanceId"}), GmsVersion.VERSION_HALLOUMI);
    }

    public final boolean zzb(DataHolder dataHolder, int i2, int i3) {
        for (String hasColumn : zzaz()) {
            if (!dataHolder.hasColumn(hasColumn)) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ Object zzc(DataHolder dataHolder, int i2, int i3) {
        long j2 = dataHolder.getMetadata().getLong("dbInstanceId");
        boolean equals = DriveFolder.MIME_TYPE.equals(dataHolder.getString(zzhs.zzki.getName(), i2, i3));
        String string = dataHolder.getString("resourceId", i2, i3);
        return new DriveId("generated-android-null".equals(string) ? null : string, dataHolder.getLong("sqlId", i2, i3), j2, equals ? 1 : 0);
    }
}
