package D0;

import B0.a;
import C0.i;
import C0.q;
import androidx.work.impl.WorkDatabase;
import t0.n;
import t0.x;

public final class v implements n {

    /* renamed from: a  reason: collision with root package name */
    public final i f229a;

    /* renamed from: b  reason: collision with root package name */
    public final a f230b;

    /* renamed from: c  reason: collision with root package name */
    public final q f231c;

    static {
        x.g("WMFgUpdater");
    }

    public v(WorkDatabase workDatabase, a aVar, i iVar) {
        this.f230b = aVar;
        this.f229a = iVar;
        this.f231c = workDatabase.t();
    }
}
