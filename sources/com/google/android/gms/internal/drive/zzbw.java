package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.drive.DriveFolder;

final class zzbw extends zzl {
    private final BaseImplementation.ResultHolder<DriveFolder.DriveFolderResult> zzdx;

    public zzbw(BaseImplementation.ResultHolder<DriveFolder.DriveFolderResult> resultHolder) {
        this.zzdx = resultHolder;
    }

    public final void zza(Status status) {
        this.zzdx.setResult(new zzbz(status, (DriveFolder) null));
    }

    public final void zza(zzfn zzfn) {
        this.zzdx.setResult(new zzbz(Status.RESULT_SUCCESS, new zzbs(zzfn.zzdd)));
    }
}
