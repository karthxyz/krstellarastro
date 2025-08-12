package androidx.appcompat.widget;

public final /* synthetic */ class n1 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2476c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Toolbar f2477d;

    public /* synthetic */ n1(Toolbar toolbar, int i2) {
        this.f2476c = i2;
        this.f2477d = toolbar;
    }

    public final void run() {
        switch (this.f2476c) {
            case 0:
                this.f2477d.collapseActionView();
                return;
            default:
                this.f2477d.invalidateMenu();
                return;
        }
    }
}
