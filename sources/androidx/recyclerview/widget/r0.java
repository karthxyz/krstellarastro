package androidx.recyclerview.widget;

public final class r0 extends C0233a0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3707a = false;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s0 f3708b;

    public r0(s0 s0Var) {
        this.f3708b = s0Var;
    }

    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        if (i2 == 0 && this.f3707a) {
            this.f3707a = false;
            this.f3708b.snapToTargetExistingView();
        }
    }

    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        if (i2 != 0 || i3 != 0) {
            this.f3707a = true;
        }
    }
}
