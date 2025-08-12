package l0;

import C0.f;
import J0.a;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import com.google.android.gms.actions.SearchIntents;
import f1.g;
import java.io.Closeable;
import k0.e;

public final class c implements Closeable {

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f5200d = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: f  reason: collision with root package name */
    public static final String[] f5201f = new String[0];

    /* renamed from: c  reason: collision with root package name */
    public final SQLiteDatabase f5202c;

    public c(SQLiteDatabase sQLiteDatabase) {
        g.e(sQLiteDatabase, "delegate");
        this.f5202c = sQLiteDatabase;
    }

    public final void a() {
        this.f5202c.beginTransaction();
    }

    public final void b() {
        this.f5202c.beginTransactionNonExclusive();
    }

    public final void close() {
        this.f5202c.close();
    }

    public final j e(String str) {
        g.e(str, "sql");
        SQLiteStatement compileStatement = this.f5202c.compileStatement(str);
        g.d(compileStatement, "delegate.compileStatement(sql)");
        return new j(compileStatement);
    }

    public final void f() {
        this.f5202c.endTransaction();
    }

    public final void g(String str) {
        g.e(str, "sql");
        this.f5202c.execSQL(str);
    }

    public final void j(String str, Object[] objArr) {
        g.e(str, "sql");
        g.e(objArr, "bindArgs");
        this.f5202c.execSQL(str, objArr);
    }

    public final boolean l() {
        return this.f5202c.inTransaction();
    }

    public final boolean n() {
        return this.f5202c.isOpen();
    }

    public final boolean o() {
        SQLiteDatabase sQLiteDatabase = this.f5202c;
        g.e(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    public final Cursor p(String str) {
        g.e(str, SearchIntents.EXTRA_QUERY);
        return q(new a(str));
    }

    public final Cursor q(e eVar) {
        g.e(eVar, SearchIntents.EXTRA_QUERY);
        Cursor rawQueryWithFactory = this.f5202c.rawQueryWithFactory(new a(new b(eVar), 1), eVar.e(), f5201f, (String) null);
        g.d(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }

    public final Cursor r(e eVar, CancellationSignal cancellationSignal) {
        g.e(eVar, SearchIntents.EXTRA_QUERY);
        String e2 = eVar.e();
        String[] strArr = f5201f;
        g.b(cancellationSignal);
        a aVar = new a(eVar, 0);
        SQLiteDatabase sQLiteDatabase = this.f5202c;
        g.e(sQLiteDatabase, "sQLiteDatabase");
        g.e(e2, "sql");
        Cursor rawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(aVar, e2, strArr, (String) null, cancellationSignal);
        g.d(rawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
        return rawQueryWithFactory;
    }

    public final void s() {
        this.f5202c.setTransactionSuccessful();
    }

    public final int t(String str, int i2, ContentValues contentValues, String str2, Object[] objArr) {
        int i3;
        String str3;
        g.e(str, "table");
        g.e(contentValues, "values");
        if (contentValues.size() != 0) {
            int size = contentValues.size();
            if (objArr == null) {
                i3 = size;
            } else {
                i3 = objArr.length + size;
            }
            Object[] objArr2 = new Object[i3];
            StringBuilder sb = new StringBuilder("UPDATE ");
            sb.append(f5200d[i2]);
            sb.append(str);
            sb.append(" SET ");
            int i4 = 0;
            for (String next : contentValues.keySet()) {
                if (i4 > 0) {
                    str3 = ",";
                } else {
                    str3 = "";
                }
                sb.append(str3);
                sb.append(next);
                objArr2[i4] = contentValues.get(next);
                sb.append("=?");
                i4++;
            }
            if (objArr != null) {
                for (int i5 = size; i5 < i3; i5++) {
                    objArr2[i5] = objArr[i5 - size];
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                sb.append(" WHERE ");
                sb.append(str2);
            }
            String sb2 = sb.toString();
            g.d(sb2, "StringBuilder().apply(builderAction).toString()");
            j e2 = e(sb2);
            f.e(e2, objArr2);
            return e2.f5222d.executeUpdateDelete();
        }
        throw new IllegalArgumentException("Empty values".toString());
    }
}
