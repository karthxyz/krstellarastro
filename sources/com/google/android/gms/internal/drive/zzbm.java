package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

final class zzbm extends zzav {
    private final /* synthetic */ zzbi zzev;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzbm(zzbi zzbi, GoogleApiClient googleApiClient) {
        super(googleApiClient);
        this.zzev = zzbi;
    }

    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzeo) ((zzaw) anyClient).getService()).zza(new zzo(this.zzev.zzes.getRequestId(), false), (zzeq) new zzgy(this));
    }
}
