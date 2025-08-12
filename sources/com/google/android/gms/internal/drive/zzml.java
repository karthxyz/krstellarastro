package com.google.android.gms.internal.drive;

import java.util.Iterator;

final class zzml extends zzmr {
    private final /* synthetic */ zzmi zzvk;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private zzml(zzmi zzmi) {
        super(zzmi, (zzmj) null);
        this.zzvk = zzmi;
    }

    public final Iterator iterator() {
        return new zzmk(this.zzvk, (zzmj) null);
    }

    public /* synthetic */ zzml(zzmi zzmi, zzmj zzmj) {
        this(zzmi);
    }
}
