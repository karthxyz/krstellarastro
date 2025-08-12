package l0;

import android.database.sqlite.SQLiteStatement;
import k0.d;

public final class j extends i implements d {

    /* renamed from: d  reason: collision with root package name */
    public final SQLiteStatement f5222d;

    public j(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f5222d = sQLiteStatement;
    }

    public final long a() {
        return this.f5222d.executeInsert();
    }

    public final int b() {
        return this.f5222d.executeUpdateDelete();
    }
}
