package u0;

import C0.j;
import D0.o;
import G0.a;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.Executor;
import t0.C0405a;

/* renamed from: u0.i  reason: case insensitive filesystem */
public final /* synthetic */ class C0435i implements C0428b {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f5738c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f5739d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0405a f5740f;
    public final /* synthetic */ WorkDatabase g;

    public /* synthetic */ C0435i(o oVar, List list, C0405a aVar, WorkDatabase workDatabase) {
        this.f5738c = oVar;
        this.f5739d = list;
        this.f5740f = aVar;
        this.g = workDatabase;
    }

    public final void e(j jVar, boolean z2) {
        this.f5738c.execute(new a(this.f5739d, jVar, this.f5740f, this.g, 1));
    }
}
