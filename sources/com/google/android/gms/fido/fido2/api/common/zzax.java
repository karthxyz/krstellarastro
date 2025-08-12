package com.google.android.gms.fido.fido2.api.common;

import A.a;

public final class zzax extends Exception {
    public zzax(String str) {
        super(a.s("User verification requirement ", str, " not supported"));
    }
}
