package com.google.api.client.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class ArrayMap<K, V> extends AbstractMap<K, V> implements Cloneable {
    private Object[] data;
    int size;

    public final class Entry implements Map.Entry<K, V> {
        private int index;

        public Entry(int i2) {
            this.index = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Objects.equal(getKey(), entry.getKey()) && Objects.equal(getValue(), entry.getValue());
        }

        public K getKey() {
            return ArrayMap.this.getKey(this.index);
        }

        public V getValue() {
            return ArrayMap.this.getValue(this.index);
        }

        public int hashCode() {
            Object key = getKey();
            Object value = getValue();
            int i2 = 0;
            int hashCode = key != null ? key.hashCode() : 0;
            if (value != null) {
                i2 = value.hashCode();
            }
            return hashCode ^ i2;
        }

        public V setValue(V v2) {
            return ArrayMap.this.set(this.index, v2);
        }
    }

    public final class EntryIterator implements Iterator<Map.Entry<K, V>> {
        private int nextIndex;
        private boolean removed;

        public EntryIterator() {
        }

        public boolean hasNext() {
            return this.nextIndex < ArrayMap.this.size;
        }

        public void remove() {
            int i2 = this.nextIndex - 1;
            if (this.removed || i2 < 0) {
                throw new IllegalArgumentException();
            }
            ArrayMap.this.remove(i2);
            this.nextIndex--;
            this.removed = true;
        }

        public Map.Entry<K, V> next() {
            int i2 = this.nextIndex;
            ArrayMap arrayMap = ArrayMap.this;
            if (i2 != arrayMap.size) {
                this.nextIndex = i2 + 1;
                this.removed = false;
                return new Entry(i2);
            }
            throw new NoSuchElementException();
        }
    }

    public final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        public EntrySet() {
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }

        public int size() {
            return ArrayMap.this.size;
        }
    }

    public static <K, V> ArrayMap<K, V> create() {
        return new ArrayMap<>();
    }

    private int getDataIndexOfKey(Object obj) {
        int i2 = this.size << 1;
        Object[] objArr = this.data;
        int i3 = 0;
        while (i3 < i2) {
            Object obj2 = objArr[i3];
            if (obj == null) {
                if (obj2 != null) {
                    i3 += 2;
                }
            } else if (!obj.equals(obj2)) {
                i3 += 2;
            }
            return i3;
        }
        return -2;
    }

    public static <K, V> ArrayMap<K, V> of(Object... objArr) {
        ArrayMap<K, V> create = create(1);
        int length = objArr.length;
        if (1 != length % 2) {
            create.size = objArr.length / 2;
            Object[] objArr2 = new Object[length];
            create.data = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, length);
            return create;
        }
        throw new IllegalArgumentException("missing value for last key: " + objArr[length - 1]);
    }

    private V removeFromDataIndexOfKey(int i2) {
        int i3 = this.size << 1;
        if (i2 < 0 || i2 >= i3) {
            return null;
        }
        V valueAtDataIndex = valueAtDataIndex(i2 + 1);
        Object[] objArr = this.data;
        int i4 = (i3 - i2) - 2;
        if (i4 != 0) {
            System.arraycopy(objArr, i2 + 2, objArr, i2, i4);
        }
        this.size--;
        setData(i3 - 2, (Object) null, (Object) null);
        return valueAtDataIndex;
    }

    private void setData(int i2, K k2, V v2) {
        Object[] objArr = this.data;
        objArr[i2] = k2;
        objArr[i2 + 1] = v2;
    }

    private void setDataCapacity(int i2) {
        if (i2 == 0) {
            this.data = null;
            return;
        }
        int i3 = this.size;
        Object[] objArr = this.data;
        if (i3 == 0 || i2 != objArr.length) {
            Object[] objArr2 = new Object[i2];
            this.data = objArr2;
            if (i3 != 0) {
                System.arraycopy(objArr, 0, objArr2, 0, i3 << 1);
            }
        }
    }

    private V valueAtDataIndex(int i2) {
        if (i2 < 0) {
            return null;
        }
        return this.data[i2];
    }

    public final void add(K k2, V v2) {
        set(this.size, k2, v2);
    }

    public void clear() {
        this.size = 0;
        this.data = null;
    }

    public ArrayMap<K, V> clone() {
        try {
            ArrayMap<K, V> arrayMap = (ArrayMap) super.clone();
            Object[] objArr = this.data;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                arrayMap.data = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return arrayMap;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final boolean containsKey(Object obj) {
        return -2 != getDataIndexOfKey(obj);
    }

    public final boolean containsValue(Object obj) {
        int i2 = this.size << 1;
        Object[] objArr = this.data;
        int i3 = 1;
        while (i3 < i2) {
            Object obj2 = objArr[i3];
            if (obj == null) {
                if (obj2 != null) {
                    i3 += 2;
                }
            } else if (!obj.equals(obj2)) {
                i3 += 2;
            }
            return true;
        }
        return false;
    }

    public final void ensureCapacity(int i2) {
        if (i2 >= 0) {
            Object[] objArr = this.data;
            int i3 = i2 << 1;
            int length = objArr == null ? 0 : objArr.length;
            if (i3 > length) {
                int i4 = (length / 2) * 3;
                int i5 = i4 + 1;
                if (i5 % 2 != 0) {
                    i5 = i4 + 2;
                }
                if (i5 >= i3) {
                    i3 = i5;
                }
                setDataCapacity(i3);
                return;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public final Set<Map.Entry<K, V>> entrySet() {
        return new EntrySet();
    }

    public final V get(Object obj) {
        return valueAtDataIndex(getDataIndexOfKey(obj) + 1);
    }

    public final int getIndexOfKey(K k2) {
        return getDataIndexOfKey(k2) >> 1;
    }

    public final K getKey(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            return null;
        }
        return this.data[i2 << 1];
    }

    public final V getValue(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            return null;
        }
        return valueAtDataIndex((i2 << 1) + 1);
    }

    public final V put(K k2, V v2) {
        int indexOfKey = getIndexOfKey(k2);
        if (indexOfKey == -1) {
            indexOfKey = this.size;
        }
        return set(indexOfKey, k2, v2);
    }

    public final V remove(int i2) {
        return removeFromDataIndexOfKey(i2 << 1);
    }

    public final V set(int i2, V v2) {
        int i3 = this.size;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException();
        }
        int i4 = (i2 << 1) + 1;
        V valueAtDataIndex = valueAtDataIndex(i4);
        this.data[i4] = v2;
        return valueAtDataIndex;
    }

    public final int size() {
        return this.size;
    }

    public final void trim() {
        setDataCapacity(this.size << 1);
    }

    public static <K, V> ArrayMap<K, V> create(int i2) {
        ArrayMap<K, V> create = create();
        create.ensureCapacity(i2);
        return create;
    }

    public final V remove(Object obj) {
        return removeFromDataIndexOfKey(getDataIndexOfKey(obj));
    }

    public final V set(int i2, K k2, V v2) {
        if (i2 >= 0) {
            int i3 = i2 + 1;
            ensureCapacity(i3);
            int i4 = i2 << 1;
            V valueAtDataIndex = valueAtDataIndex(i4 + 1);
            setData(i4, k2, v2);
            if (i3 > this.size) {
                this.size = i3;
            }
            return valueAtDataIndex;
        }
        throw new IndexOutOfBoundsException();
    }
}
