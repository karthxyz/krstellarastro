package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.drive.DriveFile;

final class zzbq implements ListenerHolder.Notifier<DriveFile.DownloadProgressListener> {
    private final /* synthetic */ long zzfb;
    private final /* synthetic */ long zzfc;

    public zzbq(zzbp zzbp, long j2, long j3) {
        this.zzfb = j2;
        this.zzfc = j3;
    }

    public final /* synthetic */ void notifyListener(Object obj) {
        ((DriveFile.DownloadProgressListener) obj).onProgress(this.zzfb, this.zzfc);
    }

    public final void onNotifyListenerFailed() {
    }
}
