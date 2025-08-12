package com.google.android.gms.stats;

final class zzb implements Runnable {
    private final /* synthetic */ WakeLock zzp;

    public zzb(WakeLock wakeLock) {
        this.zzp = wakeLock;
    }

    public final void run() {
        this.zzp.zza(0);
    }
}
