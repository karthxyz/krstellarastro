package r1;

import W0.g;
import e1.p;
import f1.h;
import m1.h0;

public final class x extends h implements p {

    /* renamed from: f  reason: collision with root package name */
    public static final x f6675f = new x(2, 0);
    public static final x g = new x(2, 1);

    /* renamed from: i  reason: collision with root package name */
    public static final x f6676i = new x(2, 2);

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f6677d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(int i2, int i3) {
        super(i2);
        this.f6677d = i3;
    }

    public final Object e(Object obj, Object obj2) {
        Integer num;
        int i2;
        switch (this.f6677d) {
            case 0:
                g gVar = (g) obj2;
                if (!(gVar instanceof h0)) {
                    return obj;
                }
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    i2 = 1;
                }
                if (i2 == 0) {
                    return gVar;
                }
                return Integer.valueOf(i2 + 1);
            case 1:
                h0 h0Var = (h0) obj;
                g gVar2 = (g) obj2;
                if (h0Var != null) {
                    return h0Var;
                }
                if (gVar2 instanceof h0) {
                    return (h0) gVar2;
                }
                return null;
            default:
                g gVar3 = (g) obj2;
                return (z) obj;
        }
    }
}
