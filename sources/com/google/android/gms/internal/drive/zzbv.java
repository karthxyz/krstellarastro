package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.DriveFolder;

final class zzbv extends zzl {
    private final BaseImplementation.ResultHolder<DriveFolder.DriveFileResult> zzdx;

    public zzbv(BaseImplementation.ResultHolder<DriveFolder.DriveFileResult> resultHolder) {
        this.zzdx = resultHolder;
    }

    public final void zza(Status status) {
        this.zzdx.setResult(new zzbx(status, (DriveFile) null));
    }

    public final void zza(zzfn zzfn) {
        this.zzdx.setResult(new zzbx(Status.RESULT_SUCCESS, new zzbn(zzfn.zzdd)));
    }
}
