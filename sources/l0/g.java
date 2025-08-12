package l0;

import B.d;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.support.v4.media.session.b;
import m0.C0370a;

public final class g extends SQLiteOpenHelper {

    /* renamed from: p  reason: collision with root package name */
    public static final /* synthetic */ int f5208p = 0;

    /* renamed from: c  reason: collision with root package name */
    public final Context f5209c;

    /* renamed from: d  reason: collision with root package name */
    public final d f5210d;

    /* renamed from: f  reason: collision with root package name */
    public final d f5211f;
    public final boolean g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5212i;

    /* renamed from: j  reason: collision with root package name */
    public final C0370a f5213j;

    /* renamed from: o  reason: collision with root package name */
    public boolean f5214o;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(android.content.Context r8, java.lang.String r9, l0.d r10, B.d r11, boolean r12) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            f1.g.e(r8, r0)
            java.lang.String r0 = "callback"
            f1.g.e(r11, r0)
            l0.e r6 = new l0.e
            r6.<init>(r11, r10)
            r4 = 0
            int r5 = r11.f42a
            r1 = r7
            r2 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7.f5209c = r8
            r7.f5210d = r10
            r7.f5211f = r11
            r7.g = r12
            m0.a r10 = new m0.a
            if (r9 != 0) goto L_0x0031
            java.util.UUID r9 = java.util.UUID.randomUUID()
            java.lang.String r9 = r9.toString()
            java.lang.String r11 = "randomUUID().toString()"
            f1.g.d(r9, r11)
        L_0x0031:
            java.io.File r8 = r8.getCacheDir()
            r11 = 0
            r10.<init>(r9, r8, r11)
            r7.f5213j = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.g.<init>(android.content.Context, java.lang.String, l0.d, B.d, boolean):void");
    }

    public final c a(boolean z2) {
        boolean z3;
        C0370a aVar = this.f5213j;
        try {
            if (this.f5214o || getDatabaseName() == null) {
                z3 = false;
            } else {
                z3 = true;
            }
            aVar.a(z3);
            this.f5212i = false;
            SQLiteDatabase f2 = f(z2);
            if (this.f5212i) {
                close();
                c a3 = a(z2);
                aVar.b();
                return a3;
            }
            c b3 = b(f2);
            aVar.b();
            return b3;
        } catch (Throwable th) {
            aVar.b();
            throw th;
        }
    }

    public final c b(SQLiteDatabase sQLiteDatabase) {
        f1.g.e(sQLiteDatabase, "sqLiteDatabase");
        return b.q(this.f5210d, sQLiteDatabase);
    }

    public final void close() {
        C0370a aVar = this.f5213j;
        try {
            aVar.a(aVar.f5250a);
            super.close();
            this.f5210d.f5203a = null;
            this.f5214o = false;
        } finally {
            aVar.b();
        }
    }

    public final SQLiteDatabase e(boolean z2) {
        SQLiteDatabase readableDatabase;
        if (z2) {
            readableDatabase = getWritableDatabase();
        } else {
            readableDatabase = getReadableDatabase();
        }
        f1.g.d(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:12|11|13|14|15|16|17) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.sqlite.SQLiteDatabase f(boolean r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.getDatabaseName()
            boolean r1 = r5.f5214o
            android.content.Context r2 = r5.f5209c
            if (r0 == 0) goto L_0x0032
            if (r1 != 0) goto L_0x0032
            java.io.File r1 = r2.getDatabasePath(r0)
            java.io.File r1 = r1.getParentFile()
            if (r1 == 0) goto L_0x0032
            r1.mkdirs()
            boolean r3 = r1.isDirectory()
            if (r3 != 0) goto L_0x0032
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Invalid database parent file, not a directory: "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r3 = "SupportSQLite"
            android.util.Log.w(r3, r1)
        L_0x0032:
            android.database.sqlite.SQLiteDatabase r6 = r5.e(r6)     // Catch:{ all -> 0x0037 }
            return r6
        L_0x0037:
            super.close()
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Thread.sleep(r3)     // Catch:{ InterruptedException -> 0x003f }
        L_0x003f:
            android.database.sqlite.SQLiteDatabase r6 = r5.e(r6)     // Catch:{ all -> 0x0044 }
            return r6
        L_0x0044:
            r1 = move-exception
            super.close()
            boolean r3 = r1 instanceof l0.f
            if (r3 == 0) goto L_0x0068
            l0.f r1 = (l0.f) r1
            int r3 = r1.f5206c
            int r3 = s.f.d(r3)
            java.lang.Throwable r1 = r1.f5207d
            if (r3 == 0) goto L_0x0067
            r4 = 1
            if (r3 == r4) goto L_0x0067
            r4 = 2
            if (r3 == r4) goto L_0x0067
            r4 = 3
            if (r3 == r4) goto L_0x0067
            boolean r3 = r1 instanceof android.database.sqlite.SQLiteException
            if (r3 == 0) goto L_0x0066
            goto L_0x0072
        L_0x0066:
            throw r1
        L_0x0067:
            throw r1
        L_0x0068:
            boolean r3 = r1 instanceof android.database.sqlite.SQLiteException
            if (r3 == 0) goto L_0x007f
            if (r0 == 0) goto L_0x007e
            boolean r3 = r5.g
            if (r3 == 0) goto L_0x007e
        L_0x0072:
            r2.deleteDatabase(r0)
            android.database.sqlite.SQLiteDatabase r6 = r5.e(r6)     // Catch:{ f -> 0x007a }
            return r6
        L_0x007a:
            r6 = move-exception
            java.lang.Throwable r6 = r6.f5207d
            throw r6
        L_0x007e:
            throw r1
        L_0x007f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.g.f(boolean):android.database.sqlite.SQLiteDatabase");
    }

    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        f1.g.e(sQLiteDatabase, "db");
        boolean z2 = this.f5212i;
        d dVar = this.f5211f;
        if (!z2 && dVar.f42a != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            dVar.i(b(sQLiteDatabase));
        } catch (Throwable th) {
            throw new f(1, th);
        }
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        f1.g.e(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.f5211f.j(b(sQLiteDatabase));
        } catch (Throwable th) {
            throw new f(2, th);
        }
    }

    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        f1.g.e(sQLiteDatabase, "db");
        this.f5212i = true;
        try {
            this.f5211f.k(b(sQLiteDatabase), i2, i3);
        } catch (Throwable th) {
            throw new f(4, th);
        }
    }

    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        f1.g.e(sQLiteDatabase, "db");
        if (!this.f5212i) {
            try {
                this.f5211f.l(b(sQLiteDatabase));
            } catch (Throwable th) {
                throw new f(5, th);
            }
        }
        this.f5214o = true;
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        f1.g.e(sQLiteDatabase, "sqLiteDatabase");
        this.f5212i = true;
        try {
            this.f5211f.m(b(sQLiteDatabase), i2, i3);
        } catch (Throwable th) {
            throw new f(3, th);
        }
    }
}
