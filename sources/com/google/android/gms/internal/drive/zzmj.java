package com.google.android.gms.internal.drive;

import java.util.Collections;
import java.util.List;
import java.util.Map;

final class zzmj extends zzmi {
    public zzmj(int i2) {
        super(i2, (zzmj) null);
    }

    public final void zzbp() {
        if (!isImmutable()) {
            for (int i2 = 0; i2 < zzer(); i2++) {
                Map.Entry zzaw = zzaw(i2);
                if (((zzkd) zzaw.getKey()).zzcs()) {
                    zzaw.setValue(Collections.unmodifiableList((List) zzaw.getValue()));
                }
            }
            for (Map.Entry entry : zzes()) {
                if (((zzkd) entry.getKey()).zzcs()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zzbp();
    }
}
