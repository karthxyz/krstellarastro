package com.google.android.datatransport.runtime.dagger.internal;

import Q0.a;
import com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class MapFactory<K, V> extends AbstractMapFactory<K, V, V> {
    private static final a EMPTY = InstanceFactory.create(Collections.emptyMap());

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, V> {
        private Builder(int i2) {
            super(i2);
        }

        public MapFactory<K, V> build() {
            return new MapFactory<>(this.map);
        }

        public Builder<K, V> put(K k2, a aVar) {
            super.put(k2, aVar);
            return this;
        }

        public Builder<K, V> putAll(a aVar) {
            super.putAll(aVar);
            return this;
        }
    }

    private MapFactory(Map<K, a> map) {
        super(map);
    }

    public static <K, V> Builder<K, V> builder(int i2) {
        return new Builder<>(i2);
    }

    public static <K, V> a emptyMapProvider() {
        return EMPTY;
    }

    public Map<K, V> get() {
        LinkedHashMap newLinkedHashMapWithExpectedSize = DaggerCollections.newLinkedHashMapWithExpectedSize(contributingMap().size());
        for (Map.Entry entry : contributingMap().entrySet()) {
            newLinkedHashMapWithExpectedSize.put(entry.getKey(), ((a) entry.getValue()).get());
        }
        return Collections.unmodifiableMap(newLinkedHashMapWithExpectedSize);
    }
}
