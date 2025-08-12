package A0;

import B.o;
import android.app.job.JobParameters;
import android.graphics.Typeface;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.util.List;
import u0.C0437k;
import v0.C0458d;
import z0.C0489a;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f8c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f9d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f10f;

    public /* synthetic */ g(int i2, Object obj, Object obj2) {
        this.f8c = i2;
        this.f9d = obj;
        this.f10f = obj2;
    }

    public final void run() {
        switch (this.f8c) {
            case 0:
                for (C0489a a3 : (List) this.f9d) {
                    a3.a(((h) this.f10f).f15e);
                }
                return;
            case 1:
                ((o) this.f9d).onFontRetrieved((Typeface) this.f10f);
                return;
            case 2:
                ((JobInfoSchedulerService) this.f9d).lambda$onStartJob$0((JobParameters) this.f10f);
                return;
            case 3:
                Runnable runnable = (Runnable) this.f10f;
                D0.o oVar = (D0.o) this.f9d;
                oVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    oVar.d();
                }
            case 4:
                Runnable runnable2 = (Runnable) this.f9d;
                f1.g.e(runnable2, "$command");
                D0.o oVar2 = (D0.o) this.f10f;
                f1.g.e(oVar2, "this$0");
                try {
                    runnable2.run();
                    return;
                } finally {
                    oVar2.d();
                }
            default:
                ((C0458d) this.f9d).f5853b.j((C0437k) this.f10f, 3);
                return;
        }
    }
}
