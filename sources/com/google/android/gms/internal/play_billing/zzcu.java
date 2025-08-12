package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzcu extends zzcw {
    public static zzcz zza(Object obj) {
        return new zzcx(obj);
    }

    public static zzcz zzb(zzcz zzcz, long j2, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return zzcz.isDone() ? zzcz : zzde.zzs(zzcz, 28500, timeUnit, scheduledExecutorService);
    }

    public static void zzc(zzcz zzcz, zzcs zzcs, Executor executor) {
        zzcz.zzb(new zzct(zzcz, zzcs), executor);
    }
}
