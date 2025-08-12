package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.drive.DriveFile;

final class zzah extends zzam {
    private final /* synthetic */ int zzdv = DriveFile.MODE_WRITE_ONLY;

    public zzah(zzaf zzaf, GoogleApiClient googleApiClient, int i2) {
        super(googleApiClient);
    }

    public final /* synthetic */ void doExecute(Api.AnyClient anyClient) {
        ((zzeo) ((zzaw) anyClient).getService()).zza(new zzr(this.zzdv), (zzeq) new zzak(this));
    }
}
