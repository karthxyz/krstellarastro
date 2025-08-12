package androidx.transition;

import java.util.ArrayList;
import p.C0379f;

public final class A extends z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0379f f3781a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ B f3782b;

    public A(B b3, C0379f fVar) {
        this.f3782b = b3;
        this.f3781a = fVar;
    }

    public final void onTransitionEnd(C0284y yVar) {
        ((ArrayList) this.f3781a.get(this.f3782b.f3784d)).remove(yVar);
        yVar.removeListener(this);
    }
}
