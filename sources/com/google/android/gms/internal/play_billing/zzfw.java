package com.google.android.gms.internal.play_billing;

public class zzfw {
    protected volatile zzgl zza;
    private volatile zzei zzb;
    private volatile boolean zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfw)) {
            return false;
        }
        zzfw zzfw = (zzfw) obj;
        zzgl zzgl = this.zza;
        zzgl zzgl2 = zzfw.zza;
        if (zzgl == null && zzgl2 == null) {
            return zzb().equals(zzfw.zzb());
        }
        if (zzgl != null && zzgl2 != null) {
            return zzgl.equals(zzgl2);
        }
        if (zzgl != null) {
            zzfw.zzd(zzgl.zzh());
            return zzgl.equals(zzfw.zza);
        }
        zzd(zzgl2.zzh());
        return this.zza.equals(zzgl2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb != null) {
            return ((zzeg) this.zzb).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzj();
        }
        return 0;
    }

    public final zzei zzb() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    zzei zzei = this.zzb;
                    return zzei;
                }
                this.zzb = this.zza == null ? zzei.zzb : this.zza.zzf();
                zzei zzei2 = this.zzb;
                return zzei2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzgl zzc(zzgl zzgl) {
        zzgl zzgl2 = this.zza;
        this.zzb = null;
        this.zza = zzgl;
        return zzgl2;
    }

    public final void zzd(zzgl zzgl) {
        if (this.zza == null) {
            synchronized (this) {
                if (this.zza == null) {
                    try {
                        this.zza = zzgl;
                        this.zzb = zzei.zzb;
                    } catch (zzfq unused) {
                        this.zzc = true;
                        this.zza = zzgl;
                        this.zzb = zzei.zzb;
                    }
                }
            }
        }
    }
}
