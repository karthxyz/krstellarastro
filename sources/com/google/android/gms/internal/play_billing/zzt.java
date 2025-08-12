package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

final class zzt implements zzcz {
    final WeakReference zza;
    private final zzo zzb = new zzs(this);

    public zzt(zzp zzp) {
        this.zza = new WeakReference(zzp);
    }

    public final boolean cancel(boolean z2) {
        zzp zzp = (zzp) this.zza.get();
        boolean cancel = this.zzb.cancel(z2);
        if (!cancel || zzp == null) {
            return cancel;
        }
        zzp.zza();
        return true;
    }

    public final Object get() {
        return this.zzb.get();
    }

    public final boolean isCancelled() {
        return this.zzb.zzc instanceof zze;
    }

    public final boolean isDone() {
        return this.zzb.isDone();
    }

    public final String toString() {
        return this.zzb.toString();
    }

    public final boolean zza(Object obj) {
        return this.zzb.zzd(obj);
    }

    public final void zzb(Runnable runnable, Executor executor) {
        this.zzb.zzb(runnable, executor);
    }

    public final boolean zzc(Throwable th) {
        zzg zzg = new zzg(th);
        zzd zzd = zzo.zzb;
        zzo zzo = this.zzb;
        if (!zzd.zzd(zzo, (Object) null, zzg)) {
            return false;
        }
        zzo.zzc(zzo);
        return true;
    }

    public final Object get(long j2, TimeUnit timeUnit) {
        return this.zzb.get(j2, timeUnit);
    }
}
