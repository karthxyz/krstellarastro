package u0;

import C0.f;
import f1.g;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import t0.C0403H;
import t0.x;

/* renamed from: u0.q  reason: case insensitive filesystem */
public final class C0443q extends f {

    /* renamed from: j  reason: collision with root package name */
    public static final String f5751j = x.g("WorkContinuationImpl");

    /* renamed from: e  reason: collision with root package name */
    public final u f5752e;

    /* renamed from: f  reason: collision with root package name */
    public final List f5753f;
    public final ArrayList g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f5754h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public boolean f5755i;

    public C0443q(u uVar, List list) {
        this.f5752e = uVar;
        this.f5753f = list;
        this.g = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            String uuid = ((C0403H) list.get(i2)).f5440a.toString();
            g.d(uuid, "id.toString()");
            this.g.add(uuid);
            this.f5754h.add(uuid);
        }
    }

    public static boolean E(C0443q qVar, HashSet hashSet) {
        hashSet.addAll(qVar.g);
        HashSet F = F(qVar);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (F.contains((String) it.next())) {
                return true;
            }
        }
        hashSet.removeAll(qVar.g);
        return false;
    }

    public static HashSet F(C0443q qVar) {
        HashSet hashSet = new HashSet();
        qVar.getClass();
        return hashSet;
    }
}
