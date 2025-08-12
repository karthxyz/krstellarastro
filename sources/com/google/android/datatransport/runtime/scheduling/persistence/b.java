package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.List;

public final /* synthetic */ class b implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4166a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f4167b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TransportContext f4168c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4169d;

    public /* synthetic */ b(SQLiteEventStore sQLiteEventStore, Object obj, TransportContext transportContext, int i2) {
        this.f4166a = i2;
        this.f4167b = sQLiteEventStore;
        this.f4169d = obj;
        this.f4168c = transportContext;
    }

    public final Object apply(Object obj) {
        switch (this.f4166a) {
            case 0:
                return this.f4167b.lambda$loadEvents$14((List) this.f4169d, this.f4168c, (Cursor) obj);
            default:
                return this.f4167b.lambda$persist$1((EventInternal) this.f4169d, this.f4168c, (SQLiteDatabase) obj);
        }
    }
}
