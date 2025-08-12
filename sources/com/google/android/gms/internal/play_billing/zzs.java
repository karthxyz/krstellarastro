package com.google.android.gms.internal.play_billing;

import A.a;
import java.util.Objects;

final class zzs extends zzo {
    final /* synthetic */ zzt zzg;

    public zzs(zzt zzt) {
        Objects.requireNonNull(zzt);
        this.zzg = zzt;
    }

    public final String zza() {
        zzp zzp = (zzp) this.zzg.zza.get();
        if (zzp == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return a.s("tag=[", String.valueOf(zzp.zza), "]");
    }
}
