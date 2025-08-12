package g0;

import C0.o;
import U0.h;
import U0.r;
import android.os.Build;
import androidx.lifecycle.O;
import androidx.work.impl.WorkDatabase;
import f1.g;
import i1.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.j;
import l1.b;
import l1.k;
import t0.C0403H;
import t0.C0408d;
import t0.C0413i;

public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public Object f4997a;

    /* renamed from: b  reason: collision with root package name */
    public Object f4998b;

    /* renamed from: c  reason: collision with root package name */
    public final Serializable f4999c;

    public t(WorkDatabase workDatabase) {
        g.e(workDatabase, "database");
        this.f4997a = workDatabase;
        this.f4998b = new AtomicBoolean(false);
        this.f4999c = new T0.g(new O(this, 1));
    }

    public j a() {
        ((WorkDatabase) this.f4997a).a();
        if (((AtomicBoolean) this.f4998b).compareAndSet(false, true)) {
            return (j) ((T0.g) this.f4999c).a();
        }
        return d();
    }

    public C0403H b() {
        boolean z2;
        ArrayList arrayList;
        Object obj;
        C0403H c3 = c();
        C0408d dVar = ((o) this.f4998b).f159j;
        if ((Build.VERSION.SDK_INT < 24 || !dVar.f()) && !dVar.f5467e && !dVar.f5465c && !dVar.f5466d) {
            z2 = false;
        } else {
            z2 = true;
        }
        o oVar = (o) this.f4998b;
        if (oVar.f165q) {
            if (!(!z2)) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints".toString());
            } else if (oVar.g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed".toString());
            }
        }
        if (oVar.f172x == null) {
            String str = oVar.f153c;
            String[] strArr = {"."};
            g.e(str, "<this>");
            String str2 = strArr[0];
            if (str2.length() == 0) {
                b<c> N2 = k.N(str, strArr, false, 0);
                ArrayList arrayList2 = new ArrayList(h.K(new k1.g(N2)));
                for (c cVar : N2) {
                    g.e(cVar, "range");
                    arrayList2.add(str.subSequence(cVar.f5101c, cVar.f5102d + 1).toString());
                }
                arrayList = arrayList2;
            } else {
                int J2 = k.J(str, str2, 0, false);
                if (J2 != -1) {
                    ArrayList arrayList3 = new ArrayList(10);
                    int i2 = 0;
                    do {
                        arrayList3.add(str.subSequence(i2, J2).toString());
                        i2 = str2.length() + J2;
                        J2 = k.J(str, str2, i2, false);
                    } while (J2 != -1);
                    arrayList3.add(str.subSequence(i2, str.length()).toString());
                    arrayList = arrayList3;
                } else {
                    arrayList = android.support.v4.media.session.b.s(str.toString());
                }
            }
            if (arrayList.size() == 1) {
                obj = arrayList.get(0);
            } else if (!arrayList.isEmpty()) {
                obj = arrayList.get(U0.g.H(arrayList));
            } else {
                throw new NoSuchElementException("List is empty.");
            }
            String str3 = (String) obj;
            int i3 = 127;
            if (str3.length() > 127) {
                int length = str3.length();
                if (127 > length) {
                    i3 = length;
                }
                str3 = str3.substring(0, i3);
                g.d(str3, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            oVar.f172x = str3;
        }
        UUID randomUUID = UUID.randomUUID();
        g.d(randomUUID, "randomUUID()");
        this.f4997a = randomUUID;
        String uuid = randomUUID.toString();
        g.d(uuid, "id.toString()");
        o oVar2 = (o) this.f4998b;
        g.e(oVar2, "other");
        int i4 = oVar2.f152b;
        C0413i iVar = r4;
        C0413i iVar2 = new C0413i(oVar2.f155e);
        C0413i iVar3 = r4;
        C0413i iVar4 = new C0413i(oVar2.f156f);
        long j2 = oVar2.f157h;
        long j3 = oVar2.f158i;
        C0408d dVar2 = r4;
        C0408d dVar3 = new C0408d(oVar2.f159j);
        C0403H h2 = c3;
        this.f4998b = new o(uuid, i4, oVar2.f153c, oVar2.f154d, iVar, iVar3, oVar2.g, j2, j3, dVar2, oVar2.f160k, oVar2.f161l, oVar2.f162m, oVar2.n, oVar2.f163o, oVar2.f164p, oVar2.f165q, oVar2.f166r, oVar2.f167s, oVar2.f169u, oVar2.f170v, oVar2.f171w, oVar2.f172x, 524288);
        return h2;
    }

    public abstract C0403H c();

    public j d() {
        String e2 = e();
        WorkDatabase workDatabase = (WorkDatabase) this.f4997a;
        workDatabase.getClass();
        workDatabase.a();
        workDatabase.b();
        return workDatabase.h().m().e(e2);
    }

    public abstract String e();

    public void f(j jVar) {
        g.e(jVar, "statement");
        if (jVar == ((j) ((T0.g) this.f4999c).a())) {
            ((AtomicBoolean) this.f4998b).set(false);
        }
    }

    public t(Class cls) {
        UUID randomUUID = UUID.randomUUID();
        g.d(randomUUID, "randomUUID()");
        this.f4997a = randomUUID;
        String uuid = ((UUID) this.f4997a).toString();
        g.d(uuid, "id.toString()");
        this.f4998b = new o(uuid, 0, cls.getName(), (String) null, (C0413i) null, (C0413i) null, 0, 0, 0, (C0408d) null, 0, 0, 0, 0, 0, 0, false, 0, 0, 0, 0, 0, (String) null, 16777210);
        LinkedHashSet linkedHashSet = new LinkedHashSet(r.F(1));
        linkedHashSet.add(new String[]{cls.getName()}[0]);
        this.f4999c = linkedHashSet;
    }
}
