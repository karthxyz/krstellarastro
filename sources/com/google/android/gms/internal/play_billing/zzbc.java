package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

public final class zzbc {
    private final String zza;
    private final zzbb zzb;
    private zzbb zzc;

    public /* synthetic */ zzbc(String str, zzbd zzbd) {
        zzbb zzbb = new zzbb();
        this.zzb = zzbb;
        this.zzc = zzbb;
        str.getClass();
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzbb zzbb = this.zzb.zzb;
        String str = "";
        while (zzbb != null) {
            Object obj = zzbb.zza;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String deepToString = Arrays.deepToString(new Object[]{obj});
                sb.append(deepToString, 1, deepToString.length() - 1);
            }
            zzbb = zzbb.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzbc zza(Object obj) {
        zzbb zzbb = new zzbb();
        this.zzc.zzb = zzbb;
        this.zzc = zzbb;
        zzbb.zza = obj;
        return this;
    }
}
