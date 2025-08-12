package com.google.android.gms.internal.auth;

import A.a;
import android.util.Log;

final class zzcx extends zzdc {
    public zzcx(zzcz zzcz, String str, Double d2, boolean z2) {
        super(zzcz, str, d2, true, (zzdb) null);
    }

    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder t2 = a.t("Invalid double value for ", this.zzc, ": ");
            t2.append((String) obj);
            Log.e("PhenotypeFlag", t2.toString());
            return null;
        }
    }
}
