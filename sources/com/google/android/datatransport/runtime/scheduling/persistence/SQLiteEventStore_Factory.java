package com.google.android.datatransport.runtime.scheduling.persistence;

import Q0.a;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.time.Clock;

public final class SQLiteEventStore_Factory implements Factory<SQLiteEventStore> {
    private final a clockProvider;
    private final a configProvider;
    private final a packageNameProvider;
    private final a schemaManagerProvider;
    private final a wallClockProvider;

    public SQLiteEventStore_Factory(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.wallClockProvider = aVar;
        this.clockProvider = aVar2;
        this.configProvider = aVar3;
        this.schemaManagerProvider = aVar4;
        this.packageNameProvider = aVar5;
    }

    public static SQLiteEventStore_Factory create(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new SQLiteEventStore_Factory(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static SQLiteEventStore newInstance(Clock clock, Clock clock2, Object obj, Object obj2, a aVar) {
        return new SQLiteEventStore(clock, clock2, (EventStoreConfig) obj, (SchemaManager) obj2, aVar);
    }

    public SQLiteEventStore get() {
        return newInstance((Clock) this.wallClockProvider.get(), (Clock) this.clockProvider.get(), this.configProvider.get(), this.schemaManagerProvider.get(), this.packageNameProvider);
    }
}
