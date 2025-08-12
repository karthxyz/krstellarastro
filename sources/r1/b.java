package R1;

import L1.C0513a;
import t0.C0402G;

public final class b extends C0402G implements C0513a {

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ int f6048p;

    public /* synthetic */ b(int i2) {
        this.f6048p = i2;
    }

    public final String c() {
        switch (this.f6048p) {
            case 0:
                return "comment";
            case 1:
                return "expires";
            case 2:
                return "max-age";
            case 3:
                return "secure";
            case 4:
                return "version";
            default:
                return "version";
        }
    }

    public b(String[] strArr) {
        this.f6048p = 1;
    }
}
