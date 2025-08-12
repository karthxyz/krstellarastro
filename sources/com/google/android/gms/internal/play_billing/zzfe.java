package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzfe;
import com.google.android.gms.internal.play_billing.zzfi;

public class zzfe<MessageType extends zzfi<MessageType, BuilderType>, BuilderType extends zzfe<MessageType, BuilderType>> extends zzdr<MessageType, BuilderType> {
    protected zzfi zza;
    private final zzfi zzb;

    public zzfe(MessageType messagetype) {
        this.zzb = messagetype;
        if (!messagetype.zzz()) {
            this.zza = messagetype.zzo();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zza(Object obj, Object obj2) {
        zzgs.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    /* renamed from: zzc */
    public final zzfe zzb() {
        zzfe zzfe = (zzfe) this.zzb.zzb(5, (Object) null, (Object) null);
        zzfe.zza = zzg();
        return zzfe;
    }

    public final zzfe zzd(zzfi zzfi) {
        if (!this.zzb.equals(zzfi)) {
            if (!this.zza.zzz()) {
                zzj();
            }
            zza(this.zza, zzfi);
        }
        return this;
    }

    public final MessageType zze() {
        MessageType zzf = zzg();
        if (zzf.zzk()) {
            return zzf;
        }
        throw new zzhg(zzf);
    }

    /* renamed from: zzf */
    public MessageType zzg() {
        if (!this.zza.zzz()) {
            return this.zza;
        }
        this.zza.zzu();
        return this.zza;
    }

    public final /* bridge */ /* synthetic */ zzgl zzh() {
        throw null;
    }

    public final void zzi() {
        if (!this.zza.zzz()) {
            zzj();
        }
    }

    public void zzj() {
        zzfi zzo = this.zzb.zzo();
        zza(zzo, this.zza);
        this.zza = zzo;
    }

    public final boolean zzk() {
        return zzfi.zzA(this.zza, false);
    }
}
