package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Set;
import p.C0376c;
import p.C0379f;
import p.C0384k;

public final class zal {
    private final C0379f zaa = new C0384k();
    private final C0379f zab = new C0384k();
    private final TaskCompletionSource zac = new TaskCompletionSource();
    private int zad;
    private boolean zae = false;

    /* JADX WARNING: type inference failed for: r0v0, types: [p.f, p.k] */
    /* JADX WARNING: type inference failed for: r0v3, types: [p.f, p.k] */
    public zal(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zaa.put(((HasApiKey) it.next()).getApiKey(), (Object) null);
        }
        this.zad = ((C0376c) this.zaa.keySet()).f5265c.f5282f;
    }

    public final Task zaa() {
        return this.zac.getTask();
    }

    public final Set zab() {
        return this.zaa.keySet();
    }

    public final void zac(ApiKey apiKey, ConnectionResult connectionResult, String str) {
        this.zaa.put(apiKey, connectionResult);
        this.zab.put(apiKey, str);
        this.zad--;
        if (!connectionResult.isSuccess()) {
            this.zae = true;
        }
        if (this.zad != 0) {
            return;
        }
        if (this.zae) {
            this.zac.setException(new AvailabilityException(this.zaa));
            return;
        }
        this.zac.setResult(this.zab);
    }
}
