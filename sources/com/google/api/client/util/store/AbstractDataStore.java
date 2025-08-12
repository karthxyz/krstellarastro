package com.google.api.client.util.store;

import com.google.api.client.util.Preconditions;
import java.io.Serializable;

public abstract class AbstractDataStore<V extends Serializable> implements DataStore<V> {
    private final DataStoreFactory dataStoreFactory;
    private final String id;

    public AbstractDataStore(DataStoreFactory dataStoreFactory2, String str) {
        this.dataStoreFactory = (DataStoreFactory) Preconditions.checkNotNull(dataStoreFactory2);
        this.id = (String) Preconditions.checkNotNull(str);
    }

    public boolean containsKey(String str) {
        return get(str) != null;
    }

    public boolean containsValue(V v2) {
        return values().contains(v2);
    }

    public DataStoreFactory getDataStoreFactory() {
        return this.dataStoreFactory;
    }

    public final String getId() {
        return this.id;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public int size() {
        return keySet().size();
    }
}
