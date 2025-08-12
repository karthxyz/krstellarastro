package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

@KeepForSdk
public class HashAccumulator {
    private int zaa = 1;

    @KeepForSdk
    @CanIgnoreReturnValue
    public HashAccumulator addObject(Object obj) {
        this.zaa = (this.zaa * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    @KeepForSdk
    public int hash() {
        return this.zaa;
    }

    @CanIgnoreReturnValue
    public final HashAccumulator zaa(boolean z2) {
        this.zaa = (this.zaa * 31) + (z2 ? 1 : 0);
        return this;
    }
}
