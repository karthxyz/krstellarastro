package w0;

/* renamed from: w0.e  reason: case insensitive filesystem */
public final /* synthetic */ class C0464e implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5870c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0465f f5871d;

    public /* synthetic */ C0464e(C0465f fVar, int i2) {
        this.f5870c = i2;
        this.f5871d = fVar;
    }

    public final void run() {
        switch (this.f5870c) {
            case 0:
                C0465f.a(this.f5871d);
                return;
            default:
                C0465f.b(this.f5871d);
                return;
        }
    }
}
