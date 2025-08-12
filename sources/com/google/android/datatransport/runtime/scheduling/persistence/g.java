package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.Map;

public final /* synthetic */ class g implements SQLiteEventStore.Function, SQLiteEventStore.Producer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4179a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4180b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f4179a = i2;
        this.f4180b = obj;
    }

    public Object apply(Object obj) {
        return SQLiteEventStore.lambda$loadMetadata$16((Map) this.f4180b, (Cursor) obj);
    }

    public Object produce() {
        switch (this.f4179a) {
            case 1:
                return ((SQLiteDatabase) this.f4180b).beginTransaction();
            default:
                return ((SchemaManager) this.f4180b).getWritableDatabase();
        }
    }
}
