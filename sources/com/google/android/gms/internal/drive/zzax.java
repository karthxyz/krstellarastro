package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

final class zzax extends zzav {
    private final /* synthetic */ zzj zzek;
    private final /* synthetic */ zzee zzel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzax(zzaw zzaw, GoogleApiClient googleApiClient, zzj zzj, zzee zzee) {
        super(googleApiClient);
        this.zzek = zzj;
        this.zzel = zzee;
    }

    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzeo) ((zzaw) anyClient).getService()).zza(this.zzek, (zzes) this.zzel, (String) null, (zzeq) new zzgy(this));
    }
}
