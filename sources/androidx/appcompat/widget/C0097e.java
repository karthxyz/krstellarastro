package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.e  reason: case insensitive filesystem */
public final class C0097e implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2416c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f2417d;

    public /* synthetic */ C0097e(ActionBarOverlayLayout actionBarOverlayLayout, int i2) {
        this.f2416c = i2;
        this.f2417d = actionBarOverlayLayout;
    }

    public final void run() {
        switch (this.f2416c) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f2417d;
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.f2220E = actionBarOverlayLayout.g.animate().translationY(0.0f).setListener(actionBarOverlayLayout.F);
                return;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f2417d;
                actionBarOverlayLayout2.b();
                actionBarOverlayLayout2.f2220E = actionBarOverlayLayout2.g.animate().translationY((float) (-actionBarOverlayLayout2.g.getHeight())).setListener(actionBarOverlayLayout2.F);
                return;
        }
    }
}
