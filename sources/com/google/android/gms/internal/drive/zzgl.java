package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveContents;
import com.google.android.gms.drive.DriveFile;

final class zzgl extends zzl {
    private final BaseImplementation.ResultHolder<DriveApi.DriveContentsResult> zzdx;
    private final DriveFile.DownloadProgressListener zziq;

    public zzgl(BaseImplementation.ResultHolder<DriveApi.DriveContentsResult> resultHolder, DriveFile.DownloadProgressListener downloadProgressListener) {
        this.zzdx = resultHolder;
        this.zziq = downloadProgressListener;
    }

    public final void zza(Status status) {
        this.zzdx.setResult(new zzal(status, (DriveContents) null));
    }

    public final void zza(zzfh zzfh) {
        this.zzdx.setResult(new zzal(zzfh.zzhv ? new Status(-1) : Status.RESULT_SUCCESS, new zzbi(zzfh.zzes)));
    }

    public final void zza(zzfl zzfl) {
        DriveFile.DownloadProgressListener downloadProgressListener = this.zziq;
        if (downloadProgressListener != null) {
            downloadProgressListener.onProgress(zzfl.zzhy, zzfl.zzhz);
        }
    }
}
