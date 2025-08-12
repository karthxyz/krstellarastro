package u0;

import C0.o;
import C0.q;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t0.C0405a;
import t0.k;
import t0.x;

/* renamed from: u0.j  reason: case insensitive filesystem */
public abstract class C0436j {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5741a = x.g("Schedulers");

    public static void a(q qVar, k kVar, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            kVar.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qVar.j(((o) it.next()).f151a, currentTimeMillis);
            }
        }
    }

    public static void b(C0405a aVar, WorkDatabase workDatabase, List list) {
        ArrayList arrayList;
        if (list != null && list.size() != 0) {
            q t2 = workDatabase.t();
            workDatabase.c();
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    arrayList = t2.d();
                    a(t2, aVar.f5449d, arrayList);
                } else {
                    arrayList = null;
                }
                ArrayList c3 = t2.c(aVar.f5455k);
                a(t2, aVar.f5449d, c3);
                if (arrayList != null) {
                    c3.addAll(arrayList);
                }
                ArrayList b3 = t2.b();
                workDatabase.o();
                workDatabase.k();
                if (c3.size() > 0) {
                    o[] oVarArr = (o[]) c3.toArray(new o[c3.size()]);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C0434h hVar = (C0434h) it.next();
                        if (hVar.d()) {
                            hVar.b(oVarArr);
                        }
                    }
                }
                if (b3.size() > 0) {
                    o[] oVarArr2 = (o[]) b3.toArray(new o[b3.size()]);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C0434h hVar2 = (C0434h) it2.next();
                        if (!hVar2.d()) {
                            hVar2.b(oVarArr2);
                        }
                    }
                }
            } catch (Throwable th) {
                workDatabase.k();
                throw th;
            }
        }
    }
}
