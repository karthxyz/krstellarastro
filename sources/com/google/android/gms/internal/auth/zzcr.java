package com.google.android.gms.internal.auth;

import android.net.Uri;
import p.C0379f;
import p.C0384k;

public final class zzcr {
    private static final C0379f zza = new C0384k();

    public static synchronized Uri zza(String str) {
        synchronized (zzcr.class) {
            C0379f fVar = zza;
            Uri uri = (Uri) fVar.get("com.google.android.gms.auth_account");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
            fVar.put("com.google.android.gms.auth_account", parse);
            return parse;
        }
    }
}
