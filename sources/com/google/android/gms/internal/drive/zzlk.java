package com.google.android.gms.internal.drive;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class zzlk<K, V> extends LinkedHashMap<K, V> {
    private static final zzlk zzty;
    private boolean zznh = true;

    static {
        zzlk zzlk = new zzlk();
        zzty = zzlk;
        zzlk.zznh = false;
    }

    private zzlk() {
    }

    public static <K, V> zzlk<K, V> zzdw() {
        return zzty;
    }

    private final void zzdy() {
        if (!this.zznh) {
            throw new UnsupportedOperationException();
        }
    }

    private static int zzg(Object obj) {
        if (obj instanceof byte[]) {
            return zzkm.hashCode((byte[]) obj);
        }
        if (!(obj instanceof zzkn)) {
            return obj.hashCode();
        }
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        zzdy();
        super.clear();
    }

    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    public final boolean equals(Object obj) {
        boolean z2;
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(value instanceof byte[]) || !(obj2 instanceof byte[])) {
                z2 = value.equals(obj2);
                continue;
            } else {
                z2 = Arrays.equals((byte[]) value, (byte[]) obj2);
                continue;
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i2 = 0;
        for (Map.Entry entry : entrySet()) {
            i2 += zzg(entry.getValue()) ^ zzg(entry.getKey());
        }
        return i2;
    }

    public final boolean isMutable() {
        return this.zznh;
    }

    public final V put(K k2, V v2) {
        zzdy();
        zzkm.checkNotNull(k2);
        zzkm.checkNotNull(v2);
        return super.put(k2, v2);
    }

    public final void putAll(Map<? extends K, ? extends V> map) {
        zzdy();
        for (Object next : map.keySet()) {
            zzkm.checkNotNull(next);
            zzkm.checkNotNull(map.get(next));
        }
        super.putAll(map);
    }

    public final V remove(Object obj) {
        zzdy();
        return super.remove(obj);
    }

    public final void zza(zzlk<K, V> zzlk) {
        zzdy();
        if (!zzlk.isEmpty()) {
            putAll(zzlk);
        }
    }

    public final void zzbp() {
        this.zznh = false;
    }

    public final zzlk<K, V> zzdx() {
        return isEmpty() ? new zzlk<>() : new zzlk<>(this);
    }

    private zzlk(Map<K, V> map) {
        super(map);
    }
}
