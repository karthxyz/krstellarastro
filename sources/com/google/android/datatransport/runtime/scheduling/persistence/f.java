package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class f implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4177a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f4178b;

    public /* synthetic */ f(SQLiteEventStore sQLiteEventStore, int i2) {
        this.f4177a = i2;
        this.f4178b = sQLiteEventStore;
    }

    public final Object apply(Object obj) {
        switch (this.f4177a) {
            case 0:
                return this.f4178b.lambda$resetClientMetrics$23((SQLiteDatabase) obj);
            case 1:
                return this.f4178b.lambda$cleanUp$11((Cursor) obj);
            default:
                return this.f4178b.lambda$recordFailure$3((Cursor) obj);
        }
    }
}
