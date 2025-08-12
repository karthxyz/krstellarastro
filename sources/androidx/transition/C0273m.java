package androidx.transition;

import G.e;
import G0.b;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.p0;
import androidx.fragment.app.s0;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.transition.m  reason: case insensitive filesystem */
public class C0273m extends p0 {
    public static boolean s(C0284y yVar) {
        return !p0.h(yVar.getTargetIds()) || !p0.h(yVar.getTargetNames()) || !p0.h(yVar.getTargetTypes());
    }

    public final void a(View view, Object obj) {
        ((C0284y) obj).addTarget(view);
    }

    public final void b(Object obj, ArrayList arrayList) {
        C0284y yVar;
        C0284y yVar2 = (C0284y) obj;
        if (yVar2 != null) {
            int i2 = 0;
            if (yVar2 instanceof G) {
                G g = (G) yVar2;
                int size = g.f3790c.size();
                while (i2 < size) {
                    if (i2 < 0 || i2 >= g.f3790c.size()) {
                        yVar = null;
                    } else {
                        yVar = (C0284y) g.f3790c.get(i2);
                    }
                    b(yVar, arrayList);
                    i2++;
                }
            } else if (!s(yVar2) && p0.h(yVar2.getTargets())) {
                int size2 = arrayList.size();
                while (i2 < size2) {
                    yVar2.addTarget((View) arrayList.get(i2));
                    i2++;
                }
            }
        }
    }

    public final void c(ViewGroup viewGroup, Object obj) {
        C.a(viewGroup, (C0284y) obj);
    }

    public final boolean e(Object obj) {
        return obj instanceof C0284y;
    }

    public final Object f(Object obj) {
        if (obj != null) {
            return ((C0284y) obj).clone();
        }
        return null;
    }

    public final Object i(Object obj, Object obj2, Object obj3) {
        C0284y yVar = (C0284y) obj;
        C0284y yVar2 = (C0284y) obj2;
        C0284y yVar3 = (C0284y) obj3;
        if (yVar != null && yVar2 != null) {
            G g = new G();
            g.u(yVar);
            g.u(yVar2);
            g.y(1);
            yVar = g;
        } else if (yVar == null) {
            yVar = yVar2 != null ? yVar2 : null;
        }
        if (yVar3 == null) {
            return yVar;
        }
        G g2 = new G();
        if (yVar != null) {
            g2.u(yVar);
        }
        g2.u(yVar3);
        return g2;
    }

    public final Object j(Object obj, Object obj2) {
        G g = new G();
        if (obj != null) {
            g.u((C0284y) obj);
        }
        g.u((C0284y) obj2);
        return g;
    }

    public final void k(Object obj, View view, ArrayList arrayList) {
        ((C0284y) obj).addListener(new C0270j(view, arrayList));
    }

    public final void l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((C0284y) obj).addListener(new C0271k(this, obj2, arrayList, obj3, arrayList2));
    }

    public final void m(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            p0.g(rect, view);
            ((C0284y) obj).setEpicenterCallback(new C0269i(0, rect));
        }
    }

    public final void n(Object obj, Rect rect) {
        ((C0284y) obj).setEpicenterCallback(new C0269i(1, rect));
    }

    public final void o(Object obj, e eVar, s0 s0Var) {
        C0284y yVar = (C0284y) obj;
        eVar.b(new b(yVar, s0Var));
        yVar.addListener(new C0272l(s0Var));
    }

    public final void p(Object obj, View view, ArrayList arrayList) {
        G g = (G) obj;
        List<View> targets = g.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            p0.d((View) arrayList.get(i2), targets);
        }
        targets.add(view);
        arrayList.add(view);
        b(g, arrayList);
    }

    public final void q(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        G g = (G) obj;
        if (g != null) {
            g.getTargets().clear();
            g.getTargets().addAll(arrayList2);
            t(g, arrayList, arrayList2);
        }
    }

    public final Object r(Object obj) {
        if (obj == null) {
            return null;
        }
        G g = new G();
        g.u((C0284y) obj);
        return g;
    }

    public final void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        int i2;
        C0284y yVar;
        C0284y yVar2 = (C0284y) obj;
        int i3 = 0;
        if (yVar2 instanceof G) {
            G g = (G) yVar2;
            int size = g.f3790c.size();
            while (i3 < size) {
                if (i3 < 0 || i3 >= g.f3790c.size()) {
                    yVar = null;
                } else {
                    yVar = (C0284y) g.f3790c.get(i3);
                }
                t(yVar, arrayList, arrayList2);
                i3++;
            }
        } else if (!s(yVar2)) {
            List<View> targets = yVar2.getTargets();
            if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
                if (arrayList2 == null) {
                    i2 = 0;
                } else {
                    i2 = arrayList2.size();
                }
                while (i3 < i2) {
                    yVar2.addTarget((View) arrayList2.get(i3));
                    i3++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    yVar2.removeTarget((View) arrayList.get(size2));
                }
            }
        }
    }
}
