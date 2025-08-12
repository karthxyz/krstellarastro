package com.google.android.gms.internal.drive;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public final class zzky extends zziw<String> implements zzkz, RandomAccess {
    private static final zzky zztk;
    private static final zzkz zztl;
    private final List<Object> zziu;

    static {
        zzky zzky = new zzky();
        zztk = zzky;
        zzky.zzbp();
        zztl = zzky;
    }

    public zzky() {
        this(10);
    }

    private static String zzf(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof zzjc ? ((zzjc) obj).zzbt() : zzkm.zze((byte[]) obj);
    }

    public final /* synthetic */ void add(int i2, Object obj) {
        zzbq();
        this.zziu.add(i2, (String) obj);
        this.modCount++;
    }

    public final boolean addAll(int i2, Collection<? extends String> collection) {
        zzbq();
        if (collection instanceof zzkz) {
            collection = ((zzkz) collection).zzdr();
        }
        boolean addAll = this.zziu.addAll(i2, collection);
        this.modCount++;
        return addAll;
    }

    public final void clear() {
        zzbq();
        this.zziu.clear();
        this.modCount++;
    }

    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final /* synthetic */ Object get(int i2) {
        Object obj = this.zziu.get(i2);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzjc) {
            zzjc zzjc = (zzjc) obj;
            String zzbt = zzjc.zzbt();
            if (zzjc.zzbu()) {
                this.zziu.set(i2, zzbt);
            }
            return zzbt;
        }
        byte[] bArr = (byte[]) obj;
        String zze = zzkm.zze(bArr);
        if (zzkm.zzd(bArr)) {
            this.zziu.set(i2, zze);
        }
        return zze;
    }

    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public final /* synthetic */ Object remove(int i2) {
        zzbq();
        Object remove = this.zziu.remove(i2);
        this.modCount++;
        return zzf(remove);
    }

    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    public final /* synthetic */ Object set(int i2, Object obj) {
        zzbq();
        return zzf(this.zziu.set(i2, (String) obj));
    }

    public final int size() {
        return this.zziu.size();
    }

    public final Object zzao(int i2) {
        return this.zziu.get(i2);
    }

    public final /* bridge */ /* synthetic */ boolean zzbo() {
        return super.zzbo();
    }

    public final List<?> zzdr() {
        return Collections.unmodifiableList(this.zziu);
    }

    public final zzkz zzds() {
        return zzbo() ? new zzna(this) : this;
    }

    public final /* synthetic */ zzkp zzr(int i2) {
        if (i2 >= size()) {
            ArrayList arrayList = new ArrayList(i2);
            arrayList.addAll(this.zziu);
            return new zzky((ArrayList<Object>) arrayList);
        }
        throw new IllegalArgumentException();
    }

    public zzky(int i2) {
        this((ArrayList<Object>) new ArrayList(i2));
    }

    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    private zzky(ArrayList<Object> arrayList) {
        this.zziu = arrayList;
    }
}
