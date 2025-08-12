package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

final class zzct implements Runnable {
    final Future zza;
    final zzcs zzb;

    public zzct(Future future, zzcs zzcs) {
        this.zza = future;
        this.zzb = zzcs;
    }

    public final void run() {
        Object obj;
        Throwable zza2;
        boolean z2 = false;
        Future future = this.zza;
        if (!(future instanceof zzdf) || (zza2 = zzdg.zza((zzdf) future)) == null) {
            try {
                if (future.isDone()) {
                    while (true) {
                        obj = future.get();
                        break;
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    this.zzb.zzb(obj);
                    return;
                }
                throw new IllegalStateException(zzbj.zza("Future was expected to be done: %s", future));
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (ExecutionException e2) {
                this.zzb.zza(e2.getCause());
            } catch (Throwable th) {
                this.zzb.zza(th);
            }
        } else {
            this.zzb.zza(zza2);
        }
    }

    public final String toString() {
        zzbc zza2 = zzbe.zza(this);
        zza2.zza(this.zzb);
        return zza2.toString();
    }
}
