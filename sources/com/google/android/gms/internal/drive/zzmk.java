package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class zzmk implements Iterator {
    private int pos;
    private Iterator zzvj;
    private final /* synthetic */ zzmi zzvk;

    private zzmk(zzmi zzmi) {
        this.zzvk = zzmi;
        this.pos = zzmi.zzve.size();
    }

    private final Iterator zzew() {
        if (this.zzvj == null) {
            this.zzvj = this.zzvk.zzvh.entrySet().iterator();
        }
        return this.zzvj;
    }

    public final boolean hasNext() {
        int i2 = this.pos;
        return (i2 > 0 && i2 <= this.zzvk.zzve.size()) || zzew().hasNext();
    }

    public final /* synthetic */ Object next() {
        Object obj;
        if (zzew().hasNext()) {
            obj = zzew().next();
        } else {
            List zzb = this.zzvk.zzve;
            int i2 = this.pos - 1;
            this.pos = i2;
            obj = zzb.get(i2);
        }
        return (Map.Entry) obj;
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ zzmk(zzmi zzmi, zzmj zzmj) {
        this(zzmi);
    }
}
