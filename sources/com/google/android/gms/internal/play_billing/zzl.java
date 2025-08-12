package com.google.android.gms.internal.play_billing;

final class zzl extends zzd {
    public zzl() {
        super((zzn) null);
    }

    public final void zza(zzm zzm, zzm zzm2) {
        zzm.zzc = zzm2;
    }

    public final void zzb(zzm zzm, Thread thread) {
        zzm.zzb = thread;
    }

    public final boolean zzc(zzo zzo, zzh zzh, zzh zzh2) {
        synchronized (zzo) {
            try {
                if (zzo.zzd != zzh) {
                    return false;
                }
                zzo.zzd = zzh2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzd(zzo zzo, Object obj, Object obj2) {
        synchronized (zzo) {
            try {
                if (zzo.zzc != obj) {
                    return false;
                }
                zzo.zzc = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zze(zzo zzo, zzm zzm, zzm zzm2) {
        synchronized (zzo) {
            try {
                if (zzo.zze != zzm) {
                    return false;
                }
                zzo.zze = zzm2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
