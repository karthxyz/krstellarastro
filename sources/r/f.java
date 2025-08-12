package r;

public final class f extends C0.f {
    public final boolean h(h hVar, d dVar, d dVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f5333d != dVar) {
                    return false;
                }
                hVar.f5333d = dVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean i(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.f5332c != obj) {
                    return false;
                }
                hVar.f5332c = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f5334f != gVar) {
                    return false;
                }
                hVar.f5334f = gVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(g gVar, g gVar2) {
        gVar.f5328b = gVar2;
    }

    public final void y(g gVar, Thread thread) {
        gVar.f5327a = thread;
    }
}
