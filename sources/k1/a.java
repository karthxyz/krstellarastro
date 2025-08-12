package k1;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

public final class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f5182a;

    public a(f fVar) {
        this.f5182a = new AtomicReference(fVar);
    }

    public final Iterator iterator() {
        b bVar = (b) this.f5182a.getAndSet((Object) null);
        if (bVar != null) {
            return bVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
