package com.google.android.gms.internal.auth;

import android.net.Uri;
import p.C0384k;

public final class zzci {
    private final C0384k zza;

    public zzci(C0384k kVar) {
        this.zza = kVar;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        C0384k kVar;
        if (uri != null) {
            kVar = (C0384k) this.zza.get(uri.toString());
        } else {
            kVar = null;
        }
        if (kVar == null) {
            return null;
        }
        return (String) kVar.get("".concat(str3));
    }
}
