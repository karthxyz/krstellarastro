package com.google.android.gms.internal.drive;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

class zzmi<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private boolean zzot;
    private final int zzvd;
    /* access modifiers changed from: private */
    public List<zzmp> zzve;
    /* access modifiers changed from: private */
    public Map<K, V> zzvf;
    private volatile zzmr zzvg;
    /* access modifiers changed from: private */
    public Map<K, V> zzvh;
    private volatile zzml zzvi;

    private zzmi(int i2) {
        this.zzvd = i2;
        this.zzve = Collections.emptyList();
        this.zzvf = Collections.emptyMap();
        this.zzvh = Collections.emptyMap();
    }

    private final int zza(K k2) {
        int i2;
        int size = this.zzve.size();
        int i3 = size - 1;
        if (i3 >= 0) {
            int compareTo = k2.compareTo((Comparable) this.zzve.get(i3).getKey());
            if (compareTo > 0) {
                i2 = size + 1;
                return -i2;
            } else if (compareTo == 0) {
                return i3;
            }
        }
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) / 2;
            int compareTo2 = k2.compareTo((Comparable) this.zzve.get(i5).getKey());
            if (compareTo2 < 0) {
                i3 = i5 - 1;
            } else if (compareTo2 <= 0) {
                return i5;
            } else {
                i4 = i5 + 1;
            }
        }
        i2 = i4 + 1;
        return -i2;
    }

    public static <FieldDescriptorType extends zzkd<FieldDescriptorType>> zzmi<FieldDescriptorType, Object> zzav(int i2) {
        return new zzmj(i2);
    }

    /* access modifiers changed from: private */
    public final V zzax(int i2) {
        zzeu();
        V value = this.zzve.remove(i2).getValue();
        if (!this.zzvf.isEmpty()) {
            Iterator it = zzev().entrySet().iterator();
            this.zzve.add(new zzmp(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    /* access modifiers changed from: private */
    public final void zzeu() {
        if (this.zzot) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> zzev() {
        zzeu();
        if (this.zzvf.isEmpty() && !(this.zzvf instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzvf = treeMap;
            this.zzvh = treeMap.descendingMap();
        }
        return (SortedMap) this.zzvf;
    }

    public void clear() {
        zzeu();
        if (!this.zzve.isEmpty()) {
            this.zzve.clear();
        }
        if (!this.zzvf.isEmpty()) {
            this.zzvf.clear();
        }
    }

    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza(comparable) >= 0 || this.zzvf.containsKey(comparable);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        if (this.zzvg == null) {
            this.zzvg = new zzmr(this, (zzmj) null);
        }
        return this.zzvg;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzmi)) {
            return super.equals(obj);
        }
        zzmi zzmi = (zzmi) obj;
        int size = size();
        if (size != zzmi.size()) {
            return false;
        }
        int zzer = zzer();
        if (zzer != zzmi.zzer()) {
            return entrySet().equals(zzmi.entrySet());
        }
        for (int i2 = 0; i2 < zzer; i2++) {
            if (!zzaw(i2).equals(zzmi.zzaw(i2))) {
                return false;
            }
        }
        if (zzer != size) {
            return this.zzvf.equals(zzmi.zzvf);
        }
        return true;
    }

    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int zza = zza(comparable);
        return zza >= 0 ? this.zzve.get(zza).getValue() : this.zzvf.get(comparable);
    }

    public int hashCode() {
        int zzer = zzer();
        int i2 = 0;
        for (int i3 = 0; i3 < zzer; i3++) {
            i2 += this.zzve.get(i3).hashCode();
        }
        return this.zzvf.size() > 0 ? i2 + this.zzvf.hashCode() : i2;
    }

    public final boolean isImmutable() {
        return this.zzot;
    }

    public V remove(Object obj) {
        zzeu();
        Comparable comparable = (Comparable) obj;
        int zza = zza(comparable);
        if (zza >= 0) {
            return zzax(zza);
        }
        if (this.zzvf.isEmpty()) {
            return null;
        }
        return this.zzvf.remove(comparable);
    }

    public int size() {
        return this.zzvf.size() + this.zzve.size();
    }

    public final Map.Entry<K, V> zzaw(int i2) {
        return this.zzve.get(i2);
    }

    public void zzbp() {
        if (!this.zzot) {
            this.zzvf = this.zzvf.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzvf);
            this.zzvh = this.zzvh.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzvh);
            this.zzot = true;
        }
    }

    public final int zzer() {
        return this.zzve.size();
    }

    public final Iterable<Map.Entry<K, V>> zzes() {
        return this.zzvf.isEmpty() ? zzmm.zzex() : this.zzvf.entrySet();
    }

    public final Set<Map.Entry<K, V>> zzet() {
        if (this.zzvi == null) {
            this.zzvi = new zzml(this, (zzmj) null);
        }
        return this.zzvi;
    }

    public /* synthetic */ zzmi(int i2, zzmj zzmj) {
        this(i2);
    }

    /* renamed from: zza */
    public final V put(K k2, V v2) {
        zzeu();
        int zza = zza(k2);
        if (zza >= 0) {
            return this.zzve.get(zza).setValue(v2);
        }
        zzeu();
        if (this.zzve.isEmpty() && !(this.zzve instanceof ArrayList)) {
            this.zzve = new ArrayList(this.zzvd);
        }
        int i2 = -(zza + 1);
        if (i2 >= this.zzvd) {
            return zzev().put(k2, v2);
        }
        int size = this.zzve.size();
        int i3 = this.zzvd;
        if (size == i3) {
            zzmp remove = this.zzve.remove(i3 - 1);
            zzev().put((Comparable) remove.getKey(), remove.getValue());
        }
        this.zzve.add(i2, new zzmp(this, k2, v2));
        return null;
    }
}
