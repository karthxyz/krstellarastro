package l0;

import android.database.sqlite.SQLiteProgram;
import f1.g;
import k0.d;

public class i implements d {

    /* renamed from: c  reason: collision with root package name */
    public final SQLiteProgram f5221c;

    public i(SQLiteProgram sQLiteProgram) {
        g.e(sQLiteProgram, "delegate");
        this.f5221c = sQLiteProgram;
    }

    public final void c(int i2, String str) {
        g.e(str, "value");
        this.f5221c.bindString(i2, str);
    }

    public final void close() {
        this.f5221c.close();
    }

    public final void d(double d2, int i2) {
        this.f5221c.bindDouble(i2, d2);
    }

    public final void h(int i2) {
        this.f5221c.bindNull(i2);
    }

    public final void i(int i2, long j2) {
        this.f5221c.bindLong(i2, j2);
    }

    public final void k(int i2, byte[] bArr) {
        this.f5221c.bindBlob(i2, bArr);
    }
}
