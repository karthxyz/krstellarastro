package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

final class zzay extends zzav {
    private final /* synthetic */ zzee zzel;
    private final /* synthetic */ zzgs zzem;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzay(zzaw zzaw, GoogleApiClient googleApiClient, zzgs zzgs, zzee zzee) {
        super(googleApiClient);
        this.zzem = zzgs;
        this.zzel = zzee;
    }

    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzeo) ((zzaw) anyClient).getService()).zza(this.zzem, (zzes) this.zzel, (String) null, (zzeq) new zzgy(this));
    }
}
