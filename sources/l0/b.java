package l0;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import e1.r;
import f1.g;
import f1.h;
import k0.e;

public final class b extends h implements r {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e f5199d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(4);
        this.f5199d = eVar;
    }

    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        g.b(sQLiteQuery);
        this.f5199d.a(new i(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
