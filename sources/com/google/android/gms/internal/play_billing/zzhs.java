package com.google.android.gms.internal.play_billing;

public enum zzhs {
    DOUBLE(zzht.DOUBLE, 1),
    FLOAT(zzht.FLOAT, 5),
    INT64(r5, 0),
    UINT64(r5, 0),
    INT32(r11, 0),
    FIXED64(r5, 1),
    FIXED32(r11, 5),
    BOOL(zzht.BOOLEAN, 0),
    STRING(zzht.STRING, 2),
    GROUP(r6, 3),
    MESSAGE(r6, 2),
    BYTES(zzht.BYTE_STRING, 2),
    UINT32(r11, 0),
    ENUM(zzht.ENUM, 0),
    SFIXED32(r11, 5),
    SFIXED64(r5, 1),
    SINT32(r11, 0),
    SINT64(r5, 0);
    
    private final zzht zzt;
    private final int zzu;

    private zzhs(zzht zzht, int i2) {
        this.zzt = zzht;
        this.zzu = i2;
    }

    public final zzht zza() {
        return this.zzt;
    }
}
