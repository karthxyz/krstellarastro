package X;

import androidx.fragment.app.Fragment;
import f1.g;

public abstract class h extends RuntimeException {

    /* renamed from: c  reason: collision with root package name */
    public final Fragment f1857c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment, String str) {
        super(str);
        g.e(fragment, "fragment");
        this.f1857c = fragment;
    }
}
