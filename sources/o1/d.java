package O1;

import S1.a;
import S1.c;

public final class d extends a {

    /* renamed from: c  reason: collision with root package name */
    public final c f6041c = null;

    /* renamed from: d  reason: collision with root package name */
    public final c f6042d;

    /* renamed from: f  reason: collision with root package name */
    public final c f6043f;
    public final c g;

    public d(c cVar, c cVar2) {
        this.f6042d = cVar;
        this.f6043f = cVar2;
        this.g = null;
    }

    public final c b(Object obj, String str) {
        throw new UnsupportedOperationException("Setting parameters in a stack is not supported.");
    }

    public final Object h(String str) {
        Object obj;
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4 = this.g;
        if (cVar4 != null) {
            obj = cVar4.h(str);
        } else {
            obj = null;
        }
        if (obj == null && (cVar3 = this.f6043f) != null) {
            obj = cVar3.h(str);
        }
        if (obj == null && (cVar2 = this.f6042d) != null) {
            obj = cVar2.h(str);
        }
        if (obj != null || (cVar = this.f6041c) == null) {
            return obj;
        }
        return cVar.h(str);
    }
}
