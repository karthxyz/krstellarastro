package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.Map;

final class zzmq implements Iterator {
    private int pos;
    private Iterator zzvj;
    private final /* synthetic */ zzmi zzvk;
    private boolean zzvo;

    private zzmq(zzmi zzmi) {
        this.zzvk = zzmi;
        this.pos = -1;
    }

    private final Iterator zzew() {
        if (this.zzvj == null) {
            this.zzvj = this.zzvk.zzvf.entrySet().iterator();
        }
        return this.zzvj;
    }

    public final boolean hasNext() {
        return this.pos + 1 < this.zzvk.zzve.size() || (!this.zzvk.zzvf.isEmpty() && zzew().hasNext());
    }

    public final /* synthetic */ Object next() {
        this.zzvo = true;
        int i2 = this.pos + 1;
        this.pos = i2;
        return (Map.Entry) (i2 < this.zzvk.zzve.size() ? this.zzvk.zzve.get(this.pos) : zzew().next());
    }

    public final void remove() {
        if (this.zzvo) {
            this.zzvo = false;
            this.zzvk.zzeu();
            if (this.pos < this.zzvk.zzve.size()) {
                zzmi zzmi = this.zzvk;
                int i2 = this.pos;
                this.pos = i2 - 1;
                Object unused = zzmi.zzax(i2);
                return;
            }
            zzew().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }

    public /* synthetic */ zzmq(zzmi zzmi, zzmj zzmj) {
        this(zzmi);
    }
}
