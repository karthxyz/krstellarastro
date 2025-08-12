package com.google.api.client.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

final class DataMap extends AbstractMap<String, Object> {
    final ClassInfo classInfo;
    final Object object;

    public final class Entry implements Map.Entry<String, Object> {
        private final FieldInfo fieldInfo;
        private Object fieldValue;

        public Entry(FieldInfo fieldInfo2, Object obj) {
            this.fieldInfo = fieldInfo2;
            this.fieldValue = Preconditions.checkNotNull(obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return getKey().equals(entry.getKey()) && getValue().equals(entry.getValue());
        }

        public Object getValue() {
            return this.fieldValue;
        }

        public int hashCode() {
            return getKey().hashCode() ^ getValue().hashCode();
        }

        public Object setValue(Object obj) {
            Object obj2 = this.fieldValue;
            this.fieldValue = Preconditions.checkNotNull(obj);
            this.fieldInfo.setValue(DataMap.this.object, obj);
            return obj2;
        }

        public String getKey() {
            String name = this.fieldInfo.getName();
            return DataMap.this.classInfo.getIgnoreCase() ? name.toLowerCase(Locale.US) : name;
        }
    }

    public final class EntryIterator implements Iterator<Map.Entry<String, Object>> {
        private FieldInfo currentFieldInfo;
        private boolean isComputed;
        private boolean isRemoved;
        private FieldInfo nextFieldInfo;
        private Object nextFieldValue;
        private int nextKeyIndex = -1;

        public EntryIterator() {
        }

        public boolean hasNext() {
            if (!this.isComputed) {
                this.isComputed = true;
                Object obj = null;
                while (true) {
                    this.nextFieldValue = obj;
                    if (this.nextFieldValue != null) {
                        break;
                    }
                    int i2 = this.nextKeyIndex + 1;
                    this.nextKeyIndex = i2;
                    if (i2 >= DataMap.this.classInfo.names.size()) {
                        break;
                    }
                    ClassInfo classInfo = DataMap.this.classInfo;
                    FieldInfo fieldInfo = classInfo.getFieldInfo(classInfo.names.get(this.nextKeyIndex));
                    this.nextFieldInfo = fieldInfo;
                    obj = fieldInfo.getValue(DataMap.this.object);
                }
            }
            return this.nextFieldValue != null;
        }

        public void remove() {
            Preconditions.checkState(this.currentFieldInfo != null && !this.isRemoved);
            this.isRemoved = true;
            this.currentFieldInfo.setValue(DataMap.this.object, (Object) null);
        }

        public Map.Entry<String, Object> next() {
            if (hasNext()) {
                FieldInfo fieldInfo = this.nextFieldInfo;
                this.currentFieldInfo = fieldInfo;
                Object obj = this.nextFieldValue;
                this.isComputed = false;
                this.isRemoved = false;
                this.nextFieldInfo = null;
                this.nextFieldValue = null;
                return new Entry(fieldInfo, obj);
            }
            throw new NoSuchElementException();
        }
    }

    public final class EntrySet extends AbstractSet<Map.Entry<String, Object>> {
        public EntrySet() {
        }

        public void clear() {
            for (String fieldInfo : DataMap.this.classInfo.names) {
                DataMap.this.classInfo.getFieldInfo(fieldInfo).setValue(DataMap.this.object, (Object) null);
            }
        }

        public boolean isEmpty() {
            for (String fieldInfo : DataMap.this.classInfo.names) {
                if (DataMap.this.classInfo.getFieldInfo(fieldInfo).getValue(DataMap.this.object) != null) {
                    return false;
                }
            }
            return true;
        }

        public EntryIterator iterator() {
            return new EntryIterator();
        }

        public int size() {
            int i2 = 0;
            for (String fieldInfo : DataMap.this.classInfo.names) {
                if (DataMap.this.classInfo.getFieldInfo(fieldInfo).getValue(DataMap.this.object) != null) {
                    i2++;
                }
            }
            return i2;
        }
    }

    public DataMap(Object obj, boolean z2) {
        this.object = obj;
        this.classInfo = ClassInfo.of(obj.getClass(), z2);
    }

    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public EntrySet entrySet() {
        return new EntrySet();
    }

    public Object get(Object obj) {
        FieldInfo fieldInfo;
        if ((obj instanceof String) && (fieldInfo = this.classInfo.getFieldInfo((String) obj)) != null) {
            return fieldInfo.getValue(this.object);
        }
        return null;
    }

    public Object put(String str, Object obj) {
        FieldInfo fieldInfo = this.classInfo.getFieldInfo(str);
        Preconditions.checkNotNull(fieldInfo, "no field of key " + str);
        Object value = fieldInfo.getValue(this.object);
        fieldInfo.setValue(this.object, Preconditions.checkNotNull(obj));
        return value;
    }
}
