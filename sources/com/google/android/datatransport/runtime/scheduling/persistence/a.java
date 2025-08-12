package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.Map;

public final /* synthetic */ class a implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4162a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SQLiteEventStore f4163b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f4164c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ClientMetrics.Builder f4165d;

    public /* synthetic */ a(SQLiteEventStore sQLiteEventStore, Map map, ClientMetrics.Builder builder, int i2) {
        this.f4162a = i2;
        this.f4163b = sQLiteEventStore;
        this.f4164c = map;
        this.f4165d = builder;
    }

    public final Object apply(Object obj) {
        switch (this.f4162a) {
            case 0:
                Map map = this.f4164c;
                return this.f4163b.lambda$loadClientMetrics$20("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", map, this.f4165d, (SQLiteDatabase) obj);
            default:
                return this.f4163b.lambda$loadClientMetrics$19(this.f4164c, this.f4165d, (Cursor) obj);
        }
    }
}
