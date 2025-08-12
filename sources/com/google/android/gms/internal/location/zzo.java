package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

final class zzo extends zzx {
    final /* synthetic */ boolean zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzo(zzz zzz, GoogleApiClient googleApiClient, boolean z2) {
        super(googleApiClient);
        this.zza = z2;
    }

    public final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzI(this.zza);
        setResult(Status.RESULT_SUCCESS);
    }
}
