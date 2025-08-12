package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

public final /* synthetic */ class h implements SQLiteEventStore.Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f4181a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LogEventDropped.Reason f4182b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f4183c;

    public /* synthetic */ h(long j2, LogEventDropped.Reason reason, String str) {
        this.f4181a = str;
        this.f4182b = reason;
        this.f4183c = j2;
    }

    public final Object apply(Object obj) {
        return SQLiteEventStore.lambda$recordLogEventDropped$18(this.f4181a, this.f4182b, this.f4183c, (SQLiteDatabase) obj);
    }
}
