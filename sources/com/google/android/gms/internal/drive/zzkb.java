package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.zzkd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class zzkb<FieldDescriptorType extends zzkd<FieldDescriptorType>> {
    private static final zzkb zzov = new zzkb(true);
    final zzmi<FieldDescriptorType, Object> zzos = zzmi.zzav(16);
    private boolean zzot;
    private boolean zzou = false;

    private zzkb() {
    }

    public static int zza(zznm zznm, int i2, Object obj) {
        int zzab = zzjr.zzab(i2);
        if (zznm == zznm.GROUP) {
            zzkm.zzf((zzlq) obj);
            zzab <<= 1;
        }
        return zzab + zzb(zznm, obj);
    }

    public static int zzb(zzkd<?> zzkd, Object obj) {
        zznm zzcq = zzkd.zzcq();
        int zzcp = zzkd.zzcp();
        if (!zzkd.zzcs()) {
            return zza(zzcq, zzcp, obj);
        }
        int i2 = 0;
        List<Object> list = (List) obj;
        if (zzkd.zzct()) {
            for (Object zzb : list) {
                i2 += zzb(zzcq, zzb);
            }
            return zzjr.zzaj(i2) + zzjr.zzab(zzcp) + i2;
        }
        for (Object zza : list) {
            i2 += zza(zzcq, zzcp, zza);
        }
        return i2;
    }

    private final void zzc(Map.Entry<FieldDescriptorType, Object> entry) {
        zzkd zzkd = (zzkd) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzkt) {
            value = zzkt.zzdp();
        }
        if (zzkd.zzcs()) {
            Object zza = zza(zzkd);
            if (zza == null) {
                zza = new ArrayList();
            }
            for (Object zze : (List) value) {
                ((List) zza).add(zze(zze));
            }
            this.zzos.put(zzkd, zza);
        } else if (zzkd.zzcr() == zznr.MESSAGE) {
            Object zza2 = zza(zzkd);
            if (zza2 == null) {
                this.zzos.put(zzkd, zze(value));
            } else {
                this.zzos.put(zzkd, zza2 instanceof zzlx ? zzkd.zza((zzlx) zza2, (zzlx) value) : zzkd.zza(((zzlq) zza2).zzcy(), (zzlq) value).zzdf());
            }
        } else {
            this.zzos.put(zzkd, zze(value));
        }
    }

    public static <T extends zzkd<T>> zzkb<T> zzcn() {
        return zzov;
    }

    private static int zzd(Map.Entry<FieldDescriptorType, Object> entry) {
        zzkd zzkd = (zzkd) entry.getKey();
        Object value = entry.getValue();
        if (zzkd.zzcr() != zznr.MESSAGE || zzkd.zzcs() || zzkd.zzct()) {
            return zzb((zzkd<?>) zzkd, value);
        }
        boolean z2 = value instanceof zzkt;
        int zzcp = ((zzkd) entry.getKey()).zzcp();
        return z2 ? zzjr.zzb(zzcp, (zzkx) (zzkt) value) : zzjr.zzb(zzcp, (zzlq) value);
    }

    private static Object zze(Object obj) {
        if (obj instanceof zzlx) {
            return ((zzlx) obj).zzef();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public final /* synthetic */ Object clone() {
        zzkb zzkb = new zzkb();
        for (int i2 = 0; i2 < this.zzos.zzer(); i2++) {
            Map.Entry<FieldDescriptorType, Object> zzaw = this.zzos.zzaw(i2);
            zzkb.zza((zzkd) zzaw.getKey(), zzaw.getValue());
        }
        for (Map.Entry next : this.zzos.zzes()) {
            zzkb.zza((zzkd) next.getKey(), next.getValue());
        }
        zzkb.zzou = this.zzou;
        return zzkb;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> descendingIterator() {
        return this.zzou ? new zzkw(this.zzos.zzet().iterator()) : this.zzos.zzet().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzkb)) {
            return false;
        }
        return this.zzos.equals(((zzkb) obj).zzos);
    }

    public final int hashCode() {
        return this.zzos.hashCode();
    }

    public final boolean isImmutable() {
        return this.zzot;
    }

    public final boolean isInitialized() {
        for (int i2 = 0; i2 < this.zzos.zzer(); i2++) {
            if (!zzb(this.zzos.zzaw(i2))) {
                return false;
            }
        }
        for (Map.Entry<FieldDescriptorType, Object> zzb : this.zzos.zzes()) {
            if (!zzb(zzb)) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> iterator() {
        return this.zzou ? new zzkw(this.zzos.entrySet().iterator()) : this.zzos.entrySet().iterator();
    }

    public final void zzbp() {
        if (!this.zzot) {
            this.zzos.zzbp();
            this.zzot = true;
        }
    }

    public final int zzco() {
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzos.zzer(); i3++) {
            i2 += zzd(this.zzos.zzaw(i3));
        }
        for (Map.Entry<FieldDescriptorType, Object> zzd : this.zzos.zzes()) {
            i2 += zzd(zzd);
        }
        return i2;
    }

    private zzkb(boolean z2) {
        zzbp();
    }

    private final Object zza(FieldDescriptorType fielddescriptortype) {
        Object obj = this.zzos.get(fielddescriptortype);
        return obj instanceof zzkt ? zzkt.zzdp() : obj;
    }

    private static int zzb(zznm zznm, Object obj) {
        switch (zzkc.zzox[zznm.ordinal()]) {
            case 1:
                return zzjr.zzb(((Double) obj).doubleValue());
            case 2:
                return zzjr.zzb(((Float) obj).floatValue());
            case 3:
                return zzjr.zzo(((Long) obj).longValue());
            case 4:
                return zzjr.zzp(((Long) obj).longValue());
            case 5:
                return zzjr.zzac(((Integer) obj).intValue());
            case 6:
                return zzjr.zzr(((Long) obj).longValue());
            case 7:
                return zzjr.zzaf(((Integer) obj).intValue());
            case 8:
                return zzjr.zzd(((Boolean) obj).booleanValue());
            case 9:
                return zzjr.zzd((zzlq) obj);
            case 10:
                return obj instanceof zzkt ? zzjr.zza((zzkx) (zzkt) obj) : zzjr.zzc((zzlq) obj);
            case 11:
                return obj instanceof zzjc ? zzjr.zzb((zzjc) obj) : zzjr.zzm((String) obj);
            case 12:
                return obj instanceof zzjc ? zzjr.zzb((zzjc) obj) : zzjr.zzc((byte[]) obj);
            case 13:
                return zzjr.zzad(((Integer) obj).intValue());
            case 14:
                return zzjr.zzag(((Integer) obj).intValue());
            case 15:
                return zzjr.zzs(((Long) obj).longValue());
            case 16:
                return zzjr.zzae(((Integer) obj).intValue());
            case 17:
                return zzjr.zzq(((Long) obj).longValue());
            case 18:
                return obj instanceof zzkn ? zzjr.zzah(((zzkn) obj).zzcp()) : zzjr.zzah(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static void zza(zzjr zzjr, zznm zznm, int i2, Object obj) {
        if (zznm == zznm.GROUP) {
            zzlq zzlq = (zzlq) obj;
            zzkm.zzf(zzlq);
            zzjr.zzb(i2, 3);
            zzlq.zzb(zzjr);
            zzjr.zzb(i2, 4);
            return;
        }
        zzjr.zzb(i2, zznm.zzfk());
        switch (zzkc.zzox[zznm.ordinal()]) {
            case 1:
                zzjr.zza(((Double) obj).doubleValue());
                return;
            case 2:
                zzjr.zza(((Float) obj).floatValue());
                return;
            case 3:
                zzjr.zzl(((Long) obj).longValue());
                return;
            case 4:
                zzjr.zzl(((Long) obj).longValue());
                return;
            case 5:
                zzjr.zzx(((Integer) obj).intValue());
                return;
            case 6:
                zzjr.zzn(((Long) obj).longValue());
                return;
            case 7:
                zzjr.zzaa(((Integer) obj).intValue());
                return;
            case 8:
                zzjr.zzc(((Boolean) obj).booleanValue());
                return;
            case 9:
                ((zzlq) obj).zzb(zzjr);
                return;
            case 10:
                zzjr.zzb((zzlq) obj);
                return;
            case 11:
                if (obj instanceof zzjc) {
                    zzjr.zza((zzjc) obj);
                    return;
                } else {
                    zzjr.zzl((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof zzjc) {
                    zzjr.zza((zzjc) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                zzjr.zzd(bArr, 0, bArr.length);
                return;
            case 13:
                zzjr.zzy(((Integer) obj).intValue());
                return;
            case 14:
                zzjr.zzaa(((Integer) obj).intValue());
                return;
            case 15:
                zzjr.zzn(((Long) obj).longValue());
                return;
            case 16:
                zzjr.zzz(((Integer) obj).intValue());
                return;
            case 17:
                zzjr.zzm(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof zzkn) {
                    zzjr.zzx(((zzkn) obj).zzcp());
                    return;
                } else {
                    zzjr.zzx(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    private static boolean zzb(Map.Entry<FieldDescriptorType, Object> entry) {
        zzkd zzkd = (zzkd) entry.getKey();
        if (zzkd.zzcr() == zznr.MESSAGE) {
            boolean zzcs = zzkd.zzcs();
            Object value = entry.getValue();
            if (zzcs) {
                for (zzlq isInitialized : (List) value) {
                    if (!isInitialized.isInitialized()) {
                        return false;
                    }
                }
            } else if (value instanceof zzlq) {
                if (!((zzlq) value).isInitialized()) {
                    return false;
                }
            } else if (value instanceof zzkt) {
                return true;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }
        return true;
    }

    public final void zza(zzkb<FieldDescriptorType> zzkb) {
        for (int i2 = 0; i2 < zzkb.zzos.zzer(); i2++) {
            zzc(zzkb.zzos.zzaw(i2));
        }
        for (Map.Entry<FieldDescriptorType, Object> zzc : zzkb.zzos.zzes()) {
            zzc(zzc);
        }
    }

    private final void zza(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zzcs()) {
            zza(fielddescriptortype.zzcq(), obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                zza(fielddescriptortype.zzcq(), obj2);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof zzkt) {
            this.zzou = true;
        }
        this.zzos.put(fielddescriptortype, obj);
    }

    private static void zza(zznm zznm, Object obj) {
        boolean z2;
        zzkm.checkNotNull(obj);
        switch (zzkc.zzow[zznm.zzfj().ordinal()]) {
            case 1:
                z2 = obj instanceof Integer;
                break;
            case 2:
                z2 = obj instanceof Long;
                break;
            case 3:
                z2 = obj instanceof Float;
                break;
            case 4:
                z2 = obj instanceof Double;
                break;
            case 5:
                z2 = obj instanceof Boolean;
                break;
            case 6:
                z2 = obj instanceof String;
                break;
            case 7:
                if ((obj instanceof zzjc) || (obj instanceof byte[])) {
                    return;
                }
            case 8:
                if ((obj instanceof Integer) || (obj instanceof zzkn)) {
                    return;
                }
            case 9:
                if ((obj instanceof zzlq) || (obj instanceof zzkt)) {
                    return;
                }
        }
        if (z2) {
            return;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }
}
