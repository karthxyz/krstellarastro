package com.google.android.gms.internal.auth;

import A.a;
import java.io.Serializable;
import java.util.Arrays;

final class zzdn implements Serializable, zzdj {
    final Object zza;

    public zzdn(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzdn)) {
            return false;
        }
        Object obj2 = this.zza;
        Object obj3 = ((zzdn) obj).zza;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza});
    }

    public final String toString() {
        return a.s("Suppliers.ofInstance(", this.zza.toString(), ")");
    }

    public final Object zza() {
        return this.zza;
    }
}
