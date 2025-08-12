package androidx.fragment.app;

/* renamed from: androidx.fragment.app.s  reason: case insensitive filesystem */
public final class C0199s implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3353c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Fragment f3354d;

    public /* synthetic */ C0199s(Fragment fragment, int i2) {
        this.f3353c = i2;
        this.f3354d = fragment;
    }

    public final void run() {
        switch (this.f3353c) {
            case 0:
                this.f3354d.startPostponedEnterTransition();
                return;
            default:
                this.f3354d.callStartTransitionListener(false);
                return;
        }
    }
}
