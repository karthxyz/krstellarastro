package androidx.appcompat.widget;

public final /* synthetic */ class y1 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2557c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ z1 f2558d;

    public /* synthetic */ y1(z1 z1Var, int i2) {
        this.f2557c = i2;
        this.f2558d = z1Var;
    }

    public final void run() {
        switch (this.f2557c) {
            case 0:
                this.f2558d.c(false);
                return;
            default:
                this.f2558d.a();
                return;
        }
    }
}
