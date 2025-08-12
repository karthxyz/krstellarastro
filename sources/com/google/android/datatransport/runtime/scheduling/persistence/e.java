package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class e implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4174a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f4175b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4176c;

    public /* synthetic */ e(TransportContext transportContext, long j2) {
        this.f4175b = j2;
        this.f4176c = transportContext;
    }

    public final Object apply(Object obj) {
        switch (this.f4174a) {
            case 0:
                return SQLiteEventStore.lambda$recordNextCallTime$7(this.f4175b, (TransportContext) this.f4176c, (SQLiteDatabase) obj);
            default:
                return ((SQLiteEventStore) this.f4176c).lambda$cleanUp$12(this.f4175b, (SQLiteDatabase) obj);
        }
    }

    public /* synthetic */ e(SQLiteEventStore sQLiteEventStore, long j2) {
        this.f4176c = sQLiteEventStore;
        this.f4175b = j2;
    }
}
