package com.google.api.client.util.escape;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

final class Platform {
    private static final ThreadLocal<char[]> DEST_TL = new ThreadLocal<char[]>() {
        public char[] initialValue() {
            return new char[UserVerificationMethods.USER_VERIFY_ALL];
        }
    };

    private Platform() {
    }

    public static char[] charBufferFromThreadLocal() {
        return DEST_TL.get();
    }
}
