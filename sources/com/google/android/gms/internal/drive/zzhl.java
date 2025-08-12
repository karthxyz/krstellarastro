package com.google.android.gms.internal.drive;

import com.google.android.gms.drive.DriveId;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zzhl extends zzhh<DriveId> {
    public zzhl(TaskCompletionSource<DriveId> taskCompletionSource) {
        super(taskCompletionSource);
    }

    public final void zza(zzfn zzfn) {
        zzay().setResult(zzfn.getDriveId());
    }

    public final void zza(zzfy zzfy) {
        zzay().setResult(new zzaa(zzfy.zzaw()).getDriveId());
    }
}
