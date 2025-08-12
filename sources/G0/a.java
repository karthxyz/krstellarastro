package G0;

import C0.j;
import androidx.work.impl.WorkDatabase;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import java.util.List;
import t0.C0405a;
import u0.C0434h;
import u0.C0436j;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f291c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f292d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f293f;
    public final /* synthetic */ Object g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f294i;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f291c = i2;
        this.f292d = obj;
        this.f293f = obj2;
        this.g = obj3;
        this.f294i = obj4;
    }

    public final void run() {
        switch (this.f291c) {
            case 0:
                ((DefaultScheduler) this.f292d).lambda$schedule$1((TransportContext) this.f293f, (TransportScheduleCallback) this.g, (EventInternal) this.f294i);
                return;
            default:
                List<C0434h> list = (List) this.f292d;
                for (C0434h a3 : list) {
                    a3.a(((j) this.f293f).f140a);
                }
                C0436j.b((C0405a) this.g, (WorkDatabase) this.f294i, list);
                return;
        }
    }
}
