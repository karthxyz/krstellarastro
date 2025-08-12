package com.google.android.datatransport.runtime.dagger.internal;

import Q0.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {
    /* access modifiers changed from: private */
    public final Map<K, a> contributingMap;

    public static abstract class Builder<K, V, V2> {
        final LinkedHashMap<K, a> map;

        public Builder(int i2) {
            this.map = DaggerCollections.newLinkedHashMapWithExpectedSize(i2);
        }

        public Builder<K, V, V2> put(K k2, a aVar) {
            this.map.put(Preconditions.checkNotNull(k2, "key"), Preconditions.checkNotNull(aVar, "provider"));
            return this;
        }

        public Builder<K, V, V2> putAll(a aVar) {
            if (aVar instanceof DelegateFactory) {
                return putAll(((DelegateFactory) aVar).getDelegate());
            }
            this.map.putAll(((AbstractMapFactory) aVar).contributingMap);
            return this;
        }
    }

    public AbstractMapFactory(Map<K, a> map) {
        this.contributingMap = Collections.unmodifiableMap(map);
    }

    public final Map<K, a> contributingMap() {
        return this.contributingMap;
    }

    public abstract /* synthetic */ Object get();
}
