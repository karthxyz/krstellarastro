package androidx.fragment.app;

import androidx.activity.result.c;
import java.util.concurrent.atomic.AtomicReference;

public final class r extends c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3350a;

    public r(AtomicReference atomicReference) {
        this.f3350a = atomicReference;
    }

    public final void a(Object obj) {
        c cVar = (c) this.f3350a.get();
        if (cVar != null) {
            cVar.a(obj);
            return;
        }
        throw new IllegalStateException("Operation cannot be started before fragment is in created state");
    }
}
