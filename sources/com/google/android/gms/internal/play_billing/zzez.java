package com.google.android.gms.internal.play_billing;

import A.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class zzez {
    private static final zzez zzb = new zzez(true);
    final zzhd zza = new zzgy();
    private boolean zzc;
    private boolean zzd;

    private zzez() {
    }

    public static int zza(zzhs zzhs, int i2, Object obj) {
        int zzC = zzep.zzC(i2 << 3);
        if (zzhs == zzhs.GROUP) {
            zzfo.zzd((zzgl) obj);
            zzC += zzC;
        }
        return zzC + zzb(zzhs, obj);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003e, code lost:
        return 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0041, code lost:
        r4.getClass();
        r3 = com.google.android.gms.internal.play_billing.zzep.zzb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0046, code lost:
        return 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0072, code lost:
        r3 = com.google.android.gms.internal.play_billing.zzep.zzb;
        r3 = ((com.google.android.gms.internal.play_billing.zzei) r4).zzd();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007f, code lost:
        return com.google.android.gms.internal.play_billing.zzep.zzC(r3) + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0039, code lost:
        r4.getClass();
        r3 = com.google.android.gms.internal.play_billing.zzep.zzb;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int zzb(com.google.android.gms.internal.play_billing.zzhs r3, java.lang.Object r4) {
        /*
            com.google.android.gms.internal.play_billing.zzhs r0 = com.google.android.gms.internal.play_billing.zzhs.DOUBLE
            com.google.android.gms.internal.play_billing.zzht r0 = com.google.android.gms.internal.play_billing.zzht.INT
            int r3 = r3.ordinal()
            r0 = 4
            r1 = 8
            switch(r3) {
                case 0: goto L_0x00dc;
                case 1: goto L_0x00d8;
                case 2: goto L_0x00cd;
                case 3: goto L_0x00c2;
                case 4: goto L_0x00b6;
                case 5: goto L_0x0037;
                case 6: goto L_0x003f;
                case 7: goto L_0x00ad;
                case 8: goto L_0x00a1;
                case 9: goto L_0x009a;
                case 10: goto L_0x0086;
                case 11: goto L_0x006e;
                case 12: goto L_0x0063;
                case 13: goto L_0x0047;
                case 14: goto L_0x003f;
                case 15: goto L_0x0037;
                case 16: goto L_0x0027;
                case 17: goto L_0x0016;
                default: goto L_0x000e;
            }
        L_0x000e:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "There is no way to get here, but the compiler thinks otherwise."
            r3.<init>(r4)
            throw r3
        L_0x0016:
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            long r0 = r3 + r3
            r2 = 63
            long r3 = r3 >> r2
            long r3 = r3 ^ r0
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzD(r3)
            return r3
        L_0x0027:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            int r4 = r3 + r3
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzC(r3)
            return r3
        L_0x0037:
            java.lang.Long r4 = (java.lang.Long) r4
        L_0x0039:
            r4.getClass()
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzb
            return r1
        L_0x003f:
            java.lang.Integer r4 = (java.lang.Integer) r4
        L_0x0041:
            r4.getClass()
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzb
            return r0
        L_0x0047:
            boolean r3 = r4 instanceof com.google.android.gms.internal.play_billing.zzfk
            if (r3 == 0) goto L_0x0057
            com.google.android.gms.internal.play_billing.zzfk r4 = (com.google.android.gms.internal.play_billing.zzfk) r4
            int r3 = r4.zza()
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzD(r3)
            return r3
        L_0x0057:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzD(r3)
            return r3
        L_0x0063:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzC(r3)
            return r3
        L_0x006e:
            boolean r3 = r4 instanceof com.google.android.gms.internal.play_billing.zzei
            if (r3 == 0) goto L_0x0080
        L_0x0072:
            com.google.android.gms.internal.play_billing.zzei r4 = (com.google.android.gms.internal.play_billing.zzei) r4
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzb
            int r3 = r4.zzd()
        L_0x007a:
            int r4 = com.google.android.gms.internal.play_billing.zzep.zzC(r3)
            int r4 = r4 + r3
            return r4
        L_0x0080:
            byte[] r4 = (byte[]) r4
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzb
            int r3 = r4.length
            goto L_0x007a
        L_0x0086:
            boolean r3 = r4 instanceof com.google.android.gms.internal.play_billing.zzfv
            if (r3 == 0) goto L_0x0093
            com.google.android.gms.internal.play_billing.zzfv r4 = (com.google.android.gms.internal.play_billing.zzfv) r4
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzb
            int r3 = r4.zza()
            goto L_0x007a
        L_0x0093:
            com.google.android.gms.internal.play_billing.zzgl r4 = (com.google.android.gms.internal.play_billing.zzgl) r4
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzz(r4)
            return r3
        L_0x009a:
            com.google.android.gms.internal.play_billing.zzgl r4 = (com.google.android.gms.internal.play_billing.zzgl) r4
            int r3 = r4.zzj()
            return r3
        L_0x00a1:
            boolean r3 = r4 instanceof com.google.android.gms.internal.play_billing.zzei
            if (r3 == 0) goto L_0x00a6
            goto L_0x0072
        L_0x00a6:
            java.lang.String r4 = (java.lang.String) r4
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzB(r4)
            return r3
        L_0x00ad:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzb
            r3 = 1
            return r3
        L_0x00b6:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            long r3 = (long) r3
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzD(r3)
            return r3
        L_0x00c2:
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzD(r3)
            return r3
        L_0x00cd:
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            int r3 = com.google.android.gms.internal.play_billing.zzep.zzD(r3)
            return r3
        L_0x00d8:
            java.lang.Float r4 = (java.lang.Float) r4
            goto L_0x0041
        L_0x00dc:
            java.lang.Double r4 = (java.lang.Double) r4
            goto L_0x0039
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzez.zzb(com.google.android.gms.internal.play_billing.zzhs, java.lang.Object):int");
    }

    public static int zzc(zzey zzey, Object obj) {
        zzhs zzb2 = zzey.zzb();
        int zza2 = zzey.zza();
        if (!zzey.zze()) {
            return zza(zzb2, zza2, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i2 = 0;
        if (!zzey.zzd()) {
            int i3 = 0;
            while (i2 < size) {
                i3 += zza(zzb2, zza2, list.get(i2));
                i2++;
            }
            return i3;
        } else if (list.isEmpty()) {
            return 0;
        } else {
            int i4 = 0;
            while (i2 < size) {
                i4 += zzb(zzb2, list.get(i2));
                i2++;
            }
            return zzep.zzC(i4) + zzep.zzC(zza2 << 3) + i4;
        }
    }

    public static zzez zze() {
        return zzb;
    }

    private static boolean zzj(Map.Entry entry) {
        zzey zzey = (zzey) entry.getKey();
        if (zzey.zzc() != zzht.MESSAGE) {
            return true;
        }
        boolean zze = zzey.zze();
        Object value = entry.getValue();
        if (!zze) {
            return zzk(value);
        }
        List list = (List) value;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!zzk(list.get(i2))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzk(Object obj) {
        if (obj instanceof zzgm) {
            return ((zzgm) obj).zzk();
        }
        if (obj instanceof zzfv) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzl(Map.Entry entry) {
        int i2;
        int zzC;
        int zzz;
        zzey zzey = (zzey) entry.getKey();
        Object value = entry.getValue();
        if (zzey.zzc() != zzht.MESSAGE || zzey.zze() || zzey.zzd()) {
            return zzc(zzey, value);
        }
        if (value instanceof zzfv) {
            int zza2 = ((zzey) entry.getKey()).zza();
            int zzC2 = zzep.zzC(8);
            i2 = zzC2 + zzC2;
            zzC = zzep.zzC(zza2) + zzep.zzC(16);
            int zzC3 = zzep.zzC(24);
            int zza3 = ((zzfv) value).zza();
            zzz = a.h(zza3, zza3, zzC3);
        } else {
            int zza4 = ((zzey) entry.getKey()).zza();
            int zzC4 = zzep.zzC(8);
            i2 = zzC4 + zzC4;
            zzC = zzep.zzC(zza4) + zzep.zzC(16);
            zzz = zzep.zzz((zzgl) value) + zzep.zzC(24);
        }
        return i2 + zzC + zzz;
    }

    private static final void zzm(zzey zzey, Object obj) {
        boolean z2;
        zzhs zzb2 = zzey.zzb();
        byte[] bArr = zzfo.zzb;
        obj.getClass();
        zzhs zzhs = zzhs.DOUBLE;
        zzht zzht = zzht.INT;
        switch (zzb2.zza().ordinal()) {
            case 0:
                z2 = obj instanceof Integer;
                break;
            case 1:
                z2 = obj instanceof Long;
                break;
            case 2:
                z2 = obj instanceof Float;
                break;
            case 3:
                z2 = obj instanceof Double;
                break;
            case 4:
                z2 = obj instanceof Boolean;
                break;
            case 5:
                z2 = obj instanceof String;
                break;
            case 6:
                if ((obj instanceof zzei) || (obj instanceof byte[])) {
                    return;
                }
            case 7:
                if ((obj instanceof Integer) || (obj instanceof zzfk)) {
                    return;
                }
            case 8:
                if ((obj instanceof zzgl) || (obj instanceof zzfv)) {
                    return;
                }
        }
        if (z2) {
            return;
        }
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzey.zza()), zzey.zzb().zza(), obj.getClass().getName()}));
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        zzez zzez = new zzez();
        zzhd zzhd = this.zza;
        int zzc2 = zzhd.zzc();
        for (int i2 = 0; i2 < zzc2; i2++) {
            Map.Entry zzg = zzhd.zzg(i2);
            zzez.zzh((zzey) ((zzgz) zzg).zza(), zzg.getValue());
        }
        for (Map.Entry entry : zzhd.zzd()) {
            zzez.zzh((zzey) entry.getKey(), entry.getValue());
        }
        zzez.zzd = this.zzd;
        return zzez;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzez)) {
            return false;
        }
        return this.zza.equals(((zzez) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzhd zzhd = this.zza;
        int zzc2 = zzhd.zzc();
        int i2 = 0;
        for (int i3 = 0; i3 < zzc2; i3++) {
            i2 += zzl(zzhd.zzg(i3));
        }
        for (Map.Entry zzl : zzhd.zzd()) {
            i2 += zzl(zzl);
        }
        return i2;
    }

    public final Iterator zzf() {
        zzhd zzhd = this.zza;
        return zzhd.isEmpty() ? Collections.emptyIterator() : this.zzd ? new zzft(zzhd.entrySet().iterator()) : zzhd.entrySet().iterator();
    }

    public final void zzg() {
        if (!this.zzc) {
            zzhd zzhd = this.zza;
            int zzc2 = zzhd.zzc();
            for (int i2 = 0; i2 < zzc2; i2++) {
                Object value = zzhd.zzg(i2).getValue();
                if (value instanceof zzfi) {
                    ((zzfi) value).zzu();
                }
            }
            for (Map.Entry value2 : zzhd.zzd()) {
                Object value3 = value2.getValue();
                if (value3 instanceof zzfi) {
                    ((zzfi) value3).zzu();
                }
            }
            zzhd.zza();
            this.zzc = true;
        }
    }

    public final void zzh(zzey zzey, Object obj) {
        if (!zzey.zze()) {
            zzm(zzey, obj);
        } else if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                Object obj2 = list.get(i2);
                zzm(zzey, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof zzfv) {
            this.zzd = true;
        }
        this.zza.put(zzey, obj);
    }

    public final boolean zzi() {
        zzhd zzhd = this.zza;
        int zzc2 = zzhd.zzc();
        for (int i2 = 0; i2 < zzc2; i2++) {
            if (!zzj(zzhd.zzg(i2))) {
                return false;
            }
        }
        for (Map.Entry zzj : zzhd.zzd()) {
            if (!zzj(zzj)) {
                return false;
            }
        }
        return true;
    }

    private zzez(boolean z2) {
        zzg();
        zzg();
    }
}
