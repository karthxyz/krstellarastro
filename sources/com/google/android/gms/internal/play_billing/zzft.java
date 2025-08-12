package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

final class zzft implements Iterator {
    private final Iterator zza;

    public zzft(Iterator it) {
        this.zza = it;
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        return entry.getValue() instanceof zzfv ? new zzfs(entry, (zzfu) null) : entry;
    }

    public final void remove() {
        this.zza.remove();
    }
}
