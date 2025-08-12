package l0;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import e1.r;
import f1.g;
import k0.e;

public final /* synthetic */ class a implements SQLiteDatabase.CursorFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5197a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5198b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f5197a = i2;
        this.f5198b = obj;
    }

    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        switch (this.f5197a) {
            case 0:
                e eVar = (e) this.f5198b;
                g.e(eVar, "$query");
                g.b(sQLiteQuery);
                eVar.a(new i(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            default:
                r rVar = (r) this.f5198b;
                g.e(rVar, "$tmp0");
                return (Cursor) rVar.h(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
        }
    }
}
