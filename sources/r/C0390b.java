package r;

/* renamed from: r.b  reason: case insensitive filesystem */
public final class C0390b extends Throwable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5316c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0390b(String str, int i2) {
        super(str);
        this.f5316c = i2;
    }

    private final synchronized Throwable a() {
        return this;
    }

    private final synchronized Throwable b() {
        return this;
    }

    public final synchronized Throwable fillInStackTrace() {
        switch (this.f5316c) {
            case 0:
                a();
                return this;
            default:
                b();
                return this;
        }
    }
}
