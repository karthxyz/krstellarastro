package com.google.android.gms.internal.auth;

import A.a;
import android.util.Log;

final class zzcv extends zzdc {
    public zzcv(zzcz zzcz, String str, Long l2, boolean z2) {
        super(zzcz, str, l2, true, (zzdb) null);
    }

    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder t2 = a.t("Invalid long value for ", this.zzc, ": ");
            t2.append((String) obj);
            Log.e("PhenotypeFlag", t2.toString());
            return null;
        }
    }
}
