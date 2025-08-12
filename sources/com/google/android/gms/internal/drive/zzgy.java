package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;

public final class zzgy extends zzl {
    private final BaseImplementation.ResultHolder<Status> zzdx;

    public zzgy(BaseImplementation.ResultHolder<Status> resultHolder) {
        this.zzdx = resultHolder;
    }

    public final void onSuccess() {
        this.zzdx.setResult(Status.RESULT_SUCCESS);
    }

    public final void zza(Status status) {
        this.zzdx.setResult(status);
    }
}
