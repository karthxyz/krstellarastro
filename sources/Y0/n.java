package y0;

import C0.o;
import W0.d;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import f.O;
import f1.g;
import m1.C0541v;
import m1.S;
import m1.r;
import t0.x;

public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5944a;

    static {
        String g = x.g("WorkConstraintsTracker");
        g.d(g, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f5944a = g;
    }

    public static final S a(O o2, o oVar, r rVar, i iVar) {
        g.e(o2, "<this>");
        g.e(rVar, "dispatcher");
        g.e(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return C0541v.m(C0541v.a(rVar), (r) null, 0, new m(o2, oVar, iVar, (d) null), 3);
    }
}
