package androidx.fragment.app;

import java.util.ArrayList;

public final class W implements V {

    /* renamed from: a  reason: collision with root package name */
    public final int f3181a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3182b = 1;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ X f3183c;

    public W(X x2, int i2) {
        this.f3183c = x2;
        this.f3181a = i2;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        Fragment fragment = this.f3183c.f3218x;
        if (fragment != null && this.f3181a < 0 && fragment.getChildFragmentManager().O(-1, 0)) {
            return false;
        }
        return this.f3183c.P(arrayList, arrayList2, (String) null, this.f3181a, this.f3182b);
    }
}
