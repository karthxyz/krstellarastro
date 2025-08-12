package com.google.android.gms.internal.common;

import A.a;

final class zzl extends zzk {
    private final char zza;

    public zzl(char c3) {
        this.zza = c3;
    }

    public final String toString() {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        int i2 = this.zza;
        for (int i3 = 0; i3 < 4; i3++) {
            cArr[5 - i3] = "0123456789ABCDEF".charAt(i2 & 15);
            i2 >>= 4;
        }
        return a.s("CharMatcher.is('", String.copyValueOf(cArr), "')");
    }

    public final boolean zza(char c3) {
        return c3 == this.zza;
    }
}
