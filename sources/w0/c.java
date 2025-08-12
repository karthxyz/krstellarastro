package W0;

import android.support.v4.media.session.b;
import e1.p;
import f1.g;
import java.io.Serializable;

public final class c implements i, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final i f1845c;

    /* renamed from: d  reason: collision with root package name */
    public final g f1846d;

    public c(g gVar, i iVar) {
        g.e(iVar, "left");
        g.e(gVar, "element");
        this.f1845c = iVar;
        this.f1846d = gVar;
    }

    public final g e(h hVar) {
        g.e(hVar, "key");
        c cVar = this;
        while (true) {
            g e2 = cVar.f1846d.e(hVar);
            if (e2 != null) {
                return e2;
            }
            i iVar = cVar.f1845c;
            if (!(iVar instanceof c)) {
                return iVar.e(hVar);
            }
            cVar = (c) iVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                cVar.getClass();
                int i2 = 2;
                c cVar2 = cVar;
                int i3 = 2;
                while (true) {
                    i iVar = cVar2.f1845c;
                    if (iVar instanceof c) {
                        cVar2 = (c) iVar;
                    } else {
                        cVar2 = null;
                    }
                    if (cVar2 == null) {
                        break;
                    }
                    i3++;
                }
                c cVar3 = this;
                while (true) {
                    i iVar2 = cVar3.f1845c;
                    if (iVar2 instanceof c) {
                        cVar3 = (c) iVar2;
                    } else {
                        cVar3 = null;
                    }
                    if (cVar3 == null) {
                        break;
                    }
                    i2++;
                }
                if (i3 == i2) {
                    c cVar4 = this;
                    while (true) {
                        g gVar = cVar4.f1846d;
                        if (!g.a(cVar.e(gVar.getKey()), gVar)) {
                            break;
                        }
                        i iVar3 = cVar4.f1845c;
                        if (iVar3 instanceof c) {
                            cVar4 = (c) iVar3;
                        } else {
                            g.c(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                            g gVar2 = (g) iVar3;
                            if (g.a(cVar.e(gVar2.getKey()), gVar2)) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final Object f(Object obj, p pVar) {
        return pVar.e(this.f1845c.f(obj, pVar), this.f1846d);
    }

    public final int hashCode() {
        return this.f1846d.hashCode() + this.f1845c.hashCode();
    }

    public final i j(h hVar) {
        g.e(hVar, "key");
        g gVar = this.f1846d;
        g e2 = gVar.e(hVar);
        i iVar = this.f1845c;
        if (e2 != null) {
            return iVar;
        }
        i j2 = iVar.j(hVar);
        if (j2 == iVar) {
            return this;
        }
        if (j2 == j.f1848c) {
            return gVar;
        }
        return new c(gVar, j2);
    }

    public final i l(i iVar) {
        return b.w(this, iVar);
    }

    public final String toString() {
        return "[" + ((String) f("", b.f1843f)) + ']';
    }
}
