package e0;

import java.util.concurrent.Executor;
import l.C0368a;

public final /* synthetic */ class d implements Executor {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4649c;

    public /* synthetic */ d(int i2) {
        this.f4649c = i2;
    }

    public final void execute(Runnable runnable) {
        switch (this.f4649c) {
            case 0:
                runnable.run();
                return;
            default:
                C0368a.E().f5192a.f5195b.execute(runnable);
                return;
        }
    }
}
