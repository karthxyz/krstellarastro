package androidx.core.view;

import C.j;
import P.r;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

public final class Y implements OnReceiveContentListener {

    /* renamed from: a  reason: collision with root package name */
    public final C0180y f2910a;

    public Y(C0180y yVar) {
        this.f2910a = yVar;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        C0151f fVar = new C0151f(new j(contentInfo));
        C0151f a3 = ((r) this.f2910a).a(view, fVar);
        if (a3 == null) {
            return null;
        }
        if (a3 == fVar) {
            return contentInfo;
        }
        ContentInfo j2 = a3.f2927a.j();
        Objects.requireNonNull(j2);
        return D0.j.h(j2);
    }
}
