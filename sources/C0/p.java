package C0;

import a.C0073a;
import android.database.Cursor;
import g0.r;
import java.util.concurrent.Callable;

public final class p implements Callable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f173c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q f174d;

    public p(q qVar, r rVar) {
        this.f174d = qVar;
        this.f173c = rVar;
    }

    public final Object call() {
        Boolean bool;
        Cursor v2 = C0073a.v(this.f174d.f175a, this.f173c);
        try {
            if (v2.moveToFirst()) {
                boolean z2 = false;
                if (v2.getInt(0) != 0) {
                    z2 = true;
                }
                bool = Boolean.valueOf(z2);
            } else {
                bool = Boolean.FALSE;
            }
            return bool;
        } finally {
            v2.close();
        }
    }

    public final void finalize() {
        this.f173c.release();
    }
}
