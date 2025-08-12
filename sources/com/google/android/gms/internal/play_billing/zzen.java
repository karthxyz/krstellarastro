package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;

public final class zzen extends IOException {
    public zzen() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzen(long j2, long j3, int i2, Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat("Pos: " + j2 + ", limit: " + j3 + ", len: " + i2), th);
        Locale locale = Locale.US;
    }

    public zzen(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
