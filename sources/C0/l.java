package C0;

import androidx.work.impl.WorkDatabase;
import f1.g;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final WorkDatabase f142a;

    public l(WorkDatabase workDatabase, int i2) {
        switch (i2) {
            case 1:
                g.e(workDatabase, "workDatabase");
                this.f142a = workDatabase;
                return;
            case 2:
                this.f142a = workDatabase;
                return;
            default:
                this.f142a = workDatabase;
                new b(workDatabase, 3);
                return;
        }
    }
}
