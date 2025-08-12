package B;

import com.google.android.material.sidesheet.SideSheetBehavior;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f61c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f62d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f63f;

    public /* synthetic */ n(int i2, int i3, Object obj) {
        this.f61c = i3;
        this.f63f = obj;
        this.f62d = i2;
    }

    public final void run() {
        switch (this.f61c) {
            case 0:
                ((o) this.f63f).onFontRetrievalFailed(this.f62d);
                return;
            default:
                ((SideSheetBehavior) this.f63f).lambda$setState$0(this.f62d);
                return;
        }
    }
}
