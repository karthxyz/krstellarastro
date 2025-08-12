package F0;

import A.a;
import C0.f;
import C0.i;
import C0.l;
import C0.o;
import C0.s;
import a.C0073a;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import f1.g;
import g0.r;
import java.util.ArrayList;
import java.util.Iterator;
import t0.x;

public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final String f276a;

    static {
        String g = x.g("DiagnosticsWrkr");
        g.d(g, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f276a = g;
    }

    /* JADX INFO: finally extract failed */
    public static final String a(l lVar, s sVar, i iVar, ArrayList arrayList) {
        Integer num;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            C0.g l2 = iVar.l(f.p(oVar));
            if (l2 != null) {
                num = Integer.valueOf(l2.f135c);
            } else {
                num = null;
            }
            lVar.getClass();
            r b3 = r.b(1, "SELECT name FROM workname WHERE work_spec_id=?");
            String str = oVar.f151a;
            b3.c(1, str);
            WorkDatabase workDatabase = lVar.f142a;
            workDatabase.b();
            Cursor v2 = C0073a.v(workDatabase, b3);
            try {
                ArrayList arrayList2 = new ArrayList(v2.getCount());
                while (v2.moveToNext()) {
                    arrayList2.add(v2.getString(0));
                }
                v2.close();
                b3.release();
                String O2 = U0.f.O(arrayList2, ",", (e1.l) null, 62);
                String O3 = U0.f.O(sVar.D(str), ",", (e1.l) null, 62);
                StringBuilder t2 = a.t("\n", str, "\t ");
                t2.append(oVar.f153c);
                t2.append("\t ");
                t2.append(num);
                t2.append("\t ");
                t2.append(com.google.common.math.a.p(oVar.f152b));
                t2.append("\t ");
                t2.append(O2);
                t2.append("\t ");
                t2.append(O3);
                t2.append(9);
                sb.append(t2.toString());
            } catch (Throwable th) {
                v2.close();
                b3.release();
                throw th;
            }
        }
        String sb2 = sb.toString();
        g.d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
