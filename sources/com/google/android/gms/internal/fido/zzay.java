package com.google.android.gms.internal.fido;

import A.a;
import java.util.Iterator;

final class zzay extends zzau {
    final transient Object zza;

    public zzay(Object obj) {
        obj.getClass();
        this.zza = obj;
    }

    public final boolean contains(Object obj) {
        return this.zza.equals(obj);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final /* synthetic */ Iterator iterator() {
        return new zzav(this.zza);
    }

    public final int size() {
        return 1;
    }

    public final String toString() {
        return a.s("[", this.zza.toString(), "]");
    }

    public final int zza(Object[] objArr, int i2) {
        objArr[0] = this.zza;
        return 1;
    }

    public final zzaz zzd() {
        return new zzav(this.zza);
    }
}
