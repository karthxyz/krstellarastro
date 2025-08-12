package com.google.android.gms.drive;

import com.google.android.gms.common.internal.ShowFirstParty;

@ShowFirstParty
@Deprecated
public final class zzn extends ExecutionOptions {
    private boolean zzat;

    private zzn(String str, boolean z2, int i2, boolean z3) {
        super(str, z2, i2);
        this.zzat = z3;
    }

    public static zzn zza(ExecutionOptions executionOptions) {
        zzp zzp = new zzp();
        if (executionOptions != null) {
            zzp.setConflictStrategy(executionOptions.zzn());
            zzp.setNotifyOnCompletion(executionOptions.zzm());
            String zzl = executionOptions.zzl();
            if (zzl != null) {
                zzp.setTrackingTag(zzl);
            }
        }
        return (zzn) zzp.build();
    }

    public final boolean zzp() {
        return this.zzat;
    }
}
