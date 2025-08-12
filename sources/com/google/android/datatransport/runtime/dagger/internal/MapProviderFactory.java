package com.google.android.datatransport.runtime.dagger.internal;

import Q0.a;
import com.google.android.datatransport.runtime.dagger.Lazy;
import com.google.android.datatransport.runtime.dagger.internal.AbstractMapFactory;
import java.util.Map;

public final class MapProviderFactory<K, V> extends AbstractMapFactory<K, V, a> implements Lazy<Map<K, a>> {

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, a> {
        private Builder(int i2) {
            super(i2);
        }

        public MapProviderFactory<K, V> build() {
            return new MapProviderFactory<>(this.map);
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

    private MapProviderFactory(Map<K, a> map) {
        super(map);
    }

    public static <K, V> Builder<K, V> builder(int i2) {
        return new Builder<>(i2);
    }

    public Map<K, a> get() {
        return contributingMap();
    }
}
