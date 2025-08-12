package com.google.android.gms.internal.play_billing;

import A.a;

public final class zzbz {
    public static Object[] zza(Object[] objArr, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            if (objArr[i3] != null) {
                i3++;
            } else {
                throw new NullPointerException(a.n(i3, "at index "));
            }
        }
        return objArr;
    }
}
