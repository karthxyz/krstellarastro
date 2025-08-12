package Y0;

import W0.d;
import W0.i;
import W0.j;

public abstract class g extends a {
    public g(d dVar) {
        super(dVar);
        if (dVar != null && dVar.g() != j.f1848c) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    public final i g() {
        return j.f1848c;
    }
}
