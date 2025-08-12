package androidx.recyclerview.widget;

public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    public int f3644a;

    /* renamed from: b  reason: collision with root package name */
    public int f3645b;

    /* renamed from: c  reason: collision with root package name */
    public int f3646c;

    /* renamed from: d  reason: collision with root package name */
    public int f3647d;

    /* renamed from: e  reason: collision with root package name */
    public int f3648e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3649f;
    public boolean g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3650h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3651i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3652j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f3653k;

    /* renamed from: l  reason: collision with root package name */
    public int f3654l;

    /* renamed from: m  reason: collision with root package name */
    public long f3655m;
    public int n;

    public final void a(int i2) {
        if ((this.f3647d & i2) == 0) {
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i2) + " but it is " + Integer.toBinaryString(this.f3647d));
        }
    }

    public final int b() {
        return this.g ? this.f3645b - this.f3646c : this.f3648e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f3644a + ", mData=null, mItemCount=" + this.f3648e + ", mIsMeasuring=" + this.f3651i + ", mPreviousLayoutItemCount=" + this.f3645b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f3646c + ", mStructureChanged=" + this.f3649f + ", mInPreLayout=" + this.g + ", mRunSimpleAnimations=" + this.f3652j + ", mRunPredictiveAnimations=" + this.f3653k + '}';
    }
}
