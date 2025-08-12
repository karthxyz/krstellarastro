package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

final class zzj extends zzd {
    final AtomicReferenceFieldUpdater zza;
    final AtomicReferenceFieldUpdater zzb;
    final AtomicReferenceFieldUpdater zzc;
    final AtomicReferenceFieldUpdater zzd;
    final AtomicReferenceFieldUpdater zze;

    public zzj(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super((zzn) null);
        this.zza = atomicReferenceFieldUpdater;
        this.zzb = atomicReferenceFieldUpdater2;
        this.zzc = atomicReferenceFieldUpdater3;
        this.zzd = atomicReferenceFieldUpdater4;
        this.zze = atomicReferenceFieldUpdater5;
    }

    public final void zza(zzm zzm, zzm zzm2) {
        this.zzb.lazySet(zzm, zzm2);
    }

    public final void zzb(zzm zzm, Thread thread) {
        this.zza.lazySet(zzm, thread);
    }

    public final boolean zzc(zzo zzo, zzh zzh, zzh zzh2) {
        return zzi.zza(this.zzd, zzo, zzh, zzh2);
    }

    public final boolean zzd(zzo zzo, Object obj, Object obj2) {
        return zzi.zza(this.zze, zzo, obj, obj2);
    }

    public final boolean zze(zzo zzo, zzm zzm, zzm zzm2) {
        return zzi.zza(this.zzc, zzo, zzm, zzm2);
    }
}
