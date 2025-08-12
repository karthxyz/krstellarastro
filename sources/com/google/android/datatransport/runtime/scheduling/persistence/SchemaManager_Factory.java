package com.google.android.datatransport.runtime.scheduling.persistence;

import Q0.a;
import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;

public final class SchemaManager_Factory implements Factory<SchemaManager> {
    private final a contextProvider;
    private final a dbNameProvider;
    private final a schemaVersionProvider;

    public SchemaManager_Factory(a aVar, a aVar2, a aVar3) {
        this.contextProvider = aVar;
        this.dbNameProvider = aVar2;
        this.schemaVersionProvider = aVar3;
    }

    public static SchemaManager_Factory create(a aVar, a aVar2, a aVar3) {
        return new SchemaManager_Factory(aVar, aVar2, aVar3);
    }

    public static SchemaManager newInstance(Context context, String str, int i2) {
        return new SchemaManager(context, str, i2);
    }

    public SchemaManager get() {
        return newInstance((Context) this.contextProvider.get(), (String) this.dbNameProvider.get(), ((Integer) this.schemaVersionProvider.get()).intValue());
    }
}
