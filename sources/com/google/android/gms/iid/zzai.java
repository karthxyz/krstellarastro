package com.google.android.gms.iid;

public abstract class zzai {
    private static zzai zzdd;

    public static synchronized zzai zzy() {
        zzai zzai;
        synchronized (zzai.class) {
            try {
                if (zzdd == null) {
                    zzdd = new zzac();
                }
                zzai = zzdd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzai;
    }

    public abstract zzaj<Boolean> zzd(String str, boolean z2);
}
