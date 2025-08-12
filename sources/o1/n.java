package o1;

import A.a;
import C0.f;
import T0.c;
import T0.i;
import W0.d;
import e1.l;
import m1.m0;
import r1.C0560a;

public final class n extends C0549d {

    /* renamed from: t  reason: collision with root package name */
    public final int f6504t;

    public n(int i2, int i3, l lVar) {
        super(i2, lVar);
        this.f6504t = i3;
        if (i3 == 1) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + f1.l.a(C0549d.class).b() + " instead").toString());
        } else if (i2 < 1) {
            throw new IllegalArgumentException(a.p("Buffered channel capacity must be at least 1, but ", i2, " was specified").toString());
        }
    }

    public final Object I(Object obj, boolean z2) {
        C0557l lVar;
        m0 m0Var;
        l lVar2;
        c b3;
        i iVar = i.f1776a;
        if (this.f6504t == 3) {
            Object n = super.n(obj);
            if ((!(n instanceof C0555j)) || (n instanceof C0554i)) {
                return n;
            }
            if (!z2 || (lVar2 = this.f6477d) == null || (b3 = C0560a.b(lVar2, obj, (c) null)) == null) {
                return iVar;
            }
            throw b3;
        }
        Object obj2 = obj;
        J0.a aVar = C0551f.f6482d;
        C0557l lVar3 = (C0557l) C0549d.f6471o.get(this);
        while (true) {
            long andIncrement = C0549d.f6468f.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean v2 = v(andIncrement, false);
            int i2 = C0551f.f6480b;
            long j3 = (long) i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (lVar3.f6672f != j4) {
                C0557l d2 = C0549d.d(this, j4, lVar3);
                if (d2 != null) {
                    lVar = d2;
                } else if (v2) {
                    return new C0554i(s());
                } else {
                    Object obj3 = obj;
                }
            } else {
                lVar = lVar3;
            }
            long j5 = j3;
            int i4 = i2;
            int f2 = C0549d.f(this, lVar, i3, obj, j2, aVar, v2);
            if (f2 == 0) {
                lVar.a();
                return iVar;
            } else if (f2 == 1) {
                return iVar;
            } else {
                if (f2 != 2) {
                    if (f2 == 3) {
                        throw new IllegalStateException("unexpected".toString());
                    } else if (f2 != 4) {
                        if (f2 == 5) {
                            lVar.a();
                        }
                        Object obj4 = obj;
                        lVar3 = lVar;
                    } else {
                        if (j2 < C0549d.g.get(this)) {
                            lVar.a();
                        }
                        return new C0554i(s());
                    }
                } else if (v2) {
                    lVar.h();
                    return new C0554i(s());
                } else {
                    if (aVar instanceof m0) {
                        m0Var = (m0) aVar;
                    } else {
                        m0Var = null;
                    }
                    if (m0Var != null) {
                        m0Var.a(lVar, i3 + i4);
                    }
                    j((lVar.f6672f * j5) + ((long) i3));
                    return iVar;
                }
            }
        }
    }

    public final Object b(d dVar, Object obj) {
        c b3;
        if (!(I(obj, true) instanceof C0554i)) {
            return i.f1776a;
        }
        l lVar = this.f6477d;
        if (lVar == null || (b3 = C0560a.b(lVar, obj, (c) null)) == null) {
            throw s();
        }
        f.b(b3, s());
        throw b3;
    }

    public final Object n(Object obj) {
        return I(obj, false);
    }

    public final boolean w() {
        if (this.f6504t == 2) {
            return true;
        }
        return false;
    }
}
