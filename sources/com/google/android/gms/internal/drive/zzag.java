package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.drive.query.Query;

final class zzag extends zzar {
    private final /* synthetic */ Query zzdu;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzag(zzaf zzaf, GoogleApiClient googleApiClient, Query query) {
        super(googleApiClient);
        this.zzdu = query;
    }

    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzeo) ((zzaw) anyClient).getService()).zza(new zzgq(this.zzdu), (zzeq) new zzas(this));
    }
}
