package D0;

import C0.d;
import C0.l;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l f202c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f203d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f204f;

    public /* synthetic */ g(l lVar, int i2, int i3) {
        this.f202c = lVar;
        this.f203d = i2;
        this.f204f = i3;
    }

    public final Object call() {
        int i2;
        l lVar = this.f202c;
        WorkDatabase workDatabase = lVar.f142a;
        Long g = workDatabase.l().g("next_job_scheduler_id");
        int i3 = 0;
        if (g != null) {
            i2 = (int) g.longValue();
        } else {
            i2 = 0;
        }
        if (i2 != Integer.MAX_VALUE) {
            i3 = i2 + 1;
        }
        workDatabase.l().h(new d("next_job_scheduler_id", Long.valueOf((long) i3)));
        int i4 = this.f203d;
        if (i4 > i2 || i2 > this.f204f) {
            lVar.f142a.l().h(new d("next_job_scheduler_id", Long.valueOf((long) (i4 + 1))));
            i2 = i4;
        }
        return Integer.valueOf(i2);
    }
}
