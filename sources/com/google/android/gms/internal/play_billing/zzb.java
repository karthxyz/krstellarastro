package com.google.android.gms.internal.play_billing;

enum zzb {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);
    
    private static final zzbw zzp = null;
    private final int zzr;

    static {
        zzbv zzbv = new zzbv();
        for (zzb zzb : values()) {
            zzbv.zza(Integer.valueOf(zzb.zzr), zzb);
        }
        zzp = zzbv.zzb();
    }

    private zzb(int i2) {
        this.zzr = i2;
    }

    public static zzb zza(int i2) {
        zzbw zzbw = zzp;
        Integer valueOf = Integer.valueOf(i2);
        return !zzbw.containsKey(valueOf) ? RESPONSE_CODE_UNSPECIFIED : (zzb) zzbw.get(valueOf);
    }
}
