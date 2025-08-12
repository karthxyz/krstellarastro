package u0;

import C0.s;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: u0.d  reason: case insensitive filesystem */
public final /* synthetic */ class C0430d implements Callable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0432f f5719c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f5720d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f5721f;

    public /* synthetic */ C0430d(C0432f fVar, ArrayList arrayList, String str) {
        this.f5719c = fVar;
        this.f5720d = arrayList;
        this.f5721f = str;
    }

    public final Object call() {
        WorkDatabase workDatabase = this.f5719c.f5730e;
        s u2 = workDatabase.u();
        String str = this.f5721f;
        this.f5720d.addAll(u2.D(str));
        return workDatabase.t().h(str);
    }
}
