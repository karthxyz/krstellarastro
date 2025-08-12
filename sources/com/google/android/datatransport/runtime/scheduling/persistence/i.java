package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class i implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4184a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f4185b;

    public /* synthetic */ i(long j2, int i2) {
        this.f4184a = i2;
        this.f4185b = j2;
    }

    public final Object apply(Object obj) {
        switch (this.f4184a) {
            case 0:
                return SQLiteEventStore.lambda$getTimeWindow$22(this.f4185b, (SQLiteDatabase) obj);
            default:
                return ((Cursor) obj).moveToNext();
        }
    }
}
