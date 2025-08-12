package com.google.android.gms.internal.play_billing;

import A.a;
import com.google.android.gms.internal.play_billing.zzcj;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

final class zzde extends zzcq {
    /* access modifiers changed from: private */
    public zzcz zzd;
    /* access modifiers changed from: private */
    public ScheduledFuture zze;

    private zzde(zzcz zzcz) {
        this.zzd = zzcz;
    }

    public static zzcz zzs(zzcz zzcz, long j2, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzde zzde = new zzde(zzcz);
        zzdb zzdb = new zzdb(zzde);
        zzde.zze = scheduledExecutorService.schedule(zzdb, 28500, timeUnit);
        zzcz.zzb(zzdb, zzcp.INSTANCE);
        return zzde;
    }

    public final String zzd() {
        zzcz zzcz = this.zzd;
        ScheduledFuture scheduledFuture = this.zze;
        if (zzcz == null) {
            return null;
        }
        String s2 = a.s("inputFuture=[", zzcz.toString(), "]");
        if (scheduledFuture == null) {
            return s2;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return s2;
        }
        return s2 + ", remaining delay=[" + delay + " ms]";
    }

    public final void zzg() {
        zzcz zzcz = this.zzd;
        boolean z2 = true;
        if ((this.valueField instanceof zzcj.zza) && (zzcz != null)) {
            Object obj = this.valueField;
            if (!(obj instanceof zzcj.zza) || !((zzcj.zza) obj).zzc) {
                z2 = false;
            }
            zzcz.cancel(z2);
        }
        ScheduledFuture scheduledFuture = this.zze;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zzd = null;
        this.zze = null;
    }
}
