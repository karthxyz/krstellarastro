package W0;

import e1.p;
import f1.g;
import f1.h;

public final class b extends h implements p {

    /* renamed from: f  reason: collision with root package name */
    public static final b f1843f = new b(2, 0);
    public static final b g = new b(2, 1);

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1844d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3) {
        super(i2);
        this.f1844d = i3;
    }

    public final Object e(Object obj, Object obj2) {
        c cVar;
        switch (this.f1844d) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                g.e(str, "acc");
                g.e(gVar, "element");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                g.e(iVar, "acc");
                g.e(gVar2, "element");
                i j2 = iVar.j(gVar2.getKey());
                j jVar = j.f1848c;
                if (j2 == jVar) {
                    return gVar2;
                }
                e eVar = e.f1847c;
                f fVar = (f) j2.e(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, j2);
                } else {
                    i j3 = j2.j(eVar);
                    if (j3 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, j3));
                }
                return cVar;
        }
    }
}
