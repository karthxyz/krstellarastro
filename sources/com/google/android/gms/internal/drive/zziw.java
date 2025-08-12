package com.google.android.gms.internal.drive;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

abstract class zziw<E> extends AbstractList<E> implements zzkp<E> {
    private boolean zznh = true;

    public void add(int i2, E e2) {
        zzbq();
        super.add(i2, e2);
    }

    public boolean addAll(int i2, Collection<? extends E> collection) {
        zzbq();
        return super.addAll(i2, collection);
    }

    public void clear() {
        zzbq();
        super.clear();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (!get(i2).equals(list.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int size = size();
        int i2 = 1;
        for (int i3 = 0; i3 < size; i3++) {
            i2 = (i2 * 31) + get(i3).hashCode();
        }
        return i2;
    }

    public E remove(int i2) {
        zzbq();
        return super.remove(i2);
    }

    public boolean removeAll(Collection<?> collection) {
        zzbq();
        return super.removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        zzbq();
        return super.retainAll(collection);
    }

    public E set(int i2, E e2) {
        zzbq();
        return super.set(i2, e2);
    }

    public boolean zzbo() {
        return this.zznh;
    }

    public final void zzbp() {
        this.zznh = false;
    }

    public final void zzbq() {
        if (!this.zznh) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean add(E e2) {
        zzbq();
        return super.add(e2);
    }

    public boolean addAll(Collection<? extends E> collection) {
        zzbq();
        return super.addAll(collection);
    }

    public boolean remove(Object obj) {
        zzbq();
        return super.remove(obj);
    }
}
