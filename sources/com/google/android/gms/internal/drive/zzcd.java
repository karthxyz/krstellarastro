package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

final class zzcd extends zzav {
    private final /* synthetic */ zzei zzfl;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzcd(zzcb zzcb, GoogleApiClient googleApiClient, zzei zzei) {
        super(googleApiClient);
        this.zzfl = zzei;
    }

    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzeo) ((zzaw) anyClient).getService()).zza(new zzgu(this.zzfl), (zzeq) new zzgy(this));
    }
}
