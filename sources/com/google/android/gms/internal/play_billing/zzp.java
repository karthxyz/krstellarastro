package com.google.android.gms.internal.play_billing;

public final class zzp {
    Object zza;
    zzt zzb;
    private zzv zzc = zzv.zze();
    private boolean zzd;

    public final void finalize() {
        zzv zzv;
        zzt zzt = this.zzb;
        if (zzt != null && !zzt.isDone()) {
            zzt.zzc(new zzq("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.zza))));
        }
        if (!this.zzd && (zzv = this.zzc) != null) {
            zzv.zzd((Object) null);
        }
    }

    public final void zza() {
        this.zza = null;
        this.zzb = null;
        this.zzc.zzd((Object) null);
    }

    public final boolean zzb(Object obj) {
        boolean z2 = true;
        this.zzd = true;
        zzt zzt = this.zzb;
        if (zzt == null || !zzt.zza(obj)) {
            z2 = false;
        }
        if (z2) {
            this.zza = null;
            this.zzb = null;
            this.zzc = null;
        }
        return z2;
    }
}
