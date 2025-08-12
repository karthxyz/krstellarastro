package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.drive.events.ListenerToken;
import com.google.android.gms.drive.events.OpenFileCallback;

final class zzdk extends zzl {
    private final /* synthetic */ zzch zzfw;
    private final ListenerToken zzgj;
    private final ListenerHolder<OpenFileCallback> zzgk;

    public zzdk(zzch zzch, ListenerToken listenerToken, ListenerHolder<OpenFileCallback> listenerHolder) {
        this.zzfw = zzch;
        this.zzgj = listenerToken;
        this.zzgk = listenerHolder;
    }

    public final void zza(Status status) {
        zza((zzdg<OpenFileCallback>) new zzdl(this, status));
    }

    public final /* synthetic */ void zza(Status status, OpenFileCallback openFileCallback) {
        openFileCallback.onError(ApiExceptionUtil.fromStatus(status));
        this.zzfw.cancelOpenFileCallback(this.zzgj);
    }

    private final void zza(zzdg<OpenFileCallback> zzdg) {
        this.zzgk.notifyListener(new zzdo(this, zzdg));
    }

    public final void zza(zzfh zzfh) {
        zza((zzdg<OpenFileCallback>) new zzdn(this, zzfh));
    }

    public final /* synthetic */ void zza(zzfh zzfh, OpenFileCallback openFileCallback) {
        openFileCallback.onContents(new zzbi(zzfh.zzes));
        this.zzfw.cancelOpenFileCallback(this.zzgj);
    }

    public final void zza(zzfl zzfl) {
        zza((zzdg<OpenFileCallback>) new zzdm(zzfl));
    }
}
