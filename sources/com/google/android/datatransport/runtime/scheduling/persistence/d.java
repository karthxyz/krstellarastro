package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class d implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4171a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f4172b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4173c;

    public /* synthetic */ d(SQLiteEventStore sQLiteEventStore, Object obj, int i2) {
        this.f4171a = i2;
        this.f4172b = sQLiteEventStore;
        this.f4173c = obj;
    }

    public final Object apply(Object obj) {
        switch (this.f4171a) {
            case 0:
                return this.f4172b.lambda$hasPendingEventsFor$6((TransportContext) this.f4173c, (SQLiteDatabase) obj);
            case 1:
                return this.f4172b.lambda$loadBatch$8((TransportContext) this.f4173c, (SQLiteDatabase) obj);
            default:
                return this.f4172b.lambda$recordFailure$4((String) this.f4173c, "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", (SQLiteDatabase) obj);
        }
    }
}
