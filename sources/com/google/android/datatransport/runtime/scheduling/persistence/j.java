package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager;

public final /* synthetic */ class j implements SchemaManager.Migration {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4186a;

    public /* synthetic */ j(int i2) {
        this.f4186a = i2;
    }

    public final void upgrade(SQLiteDatabase sQLiteDatabase) {
        switch (this.f4186a) {
            case 0:
                SchemaManager.lambda$static$0(sQLiteDatabase);
                return;
            case 1:
                SchemaManager.lambda$static$1(sQLiteDatabase);
                return;
            case 2:
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
                return;
            case 3:
                SchemaManager.lambda$static$3(sQLiteDatabase);
                return;
            default:
                SchemaManager.lambda$static$4(sQLiteDatabase);
                return;
        }
    }
}
