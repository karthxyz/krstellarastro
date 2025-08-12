package v;

import T1.g;
import com.google.common.math.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import s.c;
import s.f;
import u.C0417c;
import u.d;
import u.e;
import u.j;

public final class n {

    /* renamed from: f  reason: collision with root package name */
    public static int f5816f;

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f5817a;

    /* renamed from: b  reason: collision with root package name */
    public int f5818b;

    /* renamed from: c  reason: collision with root package name */
    public int f5819c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f5820d;

    /* renamed from: e  reason: collision with root package name */
    public int f5821e;

    public final void a(ArrayList arrayList) {
        int size = this.f5817a.size();
        if (this.f5821e != -1 && size > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                n nVar = (n) arrayList.get(i2);
                if (this.f5821e == nVar.f5818b) {
                    c(this.f5819c, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(c cVar, int i2) {
        int n;
        C0417c cVar2;
        ArrayList arrayList = this.f5817a;
        if (arrayList.size() == 0) {
            return 0;
        }
        e eVar = (e) ((d) arrayList.get(0)).f5551T;
        cVar.t();
        eVar.b(cVar, false);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((d) arrayList.get(i3)).b(cVar, false);
        }
        if (i2 == 0 && eVar.f5618z0 > 0) {
            j.a(eVar, cVar, arrayList, 0);
        }
        if (i2 == 1 && eVar.f5598A0 > 0) {
            j.a(eVar, cVar, arrayList, 1);
        }
        try {
            cVar.p();
        } catch (Exception e2) {
            System.err.println(e2.toString() + "\n" + Arrays.toString(e2.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f5820d = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            d dVar = (d) arrayList.get(i4);
            g gVar = new g(26);
            new WeakReference(dVar);
            c.n(dVar.f5541I);
            c.n(dVar.f5542J);
            c.n(dVar.f5543K);
            c.n(dVar.f5544L);
            c.n(dVar.f5545M);
            this.f5820d.add(gVar);
        }
        if (i2 == 0) {
            n = c.n(eVar.f5541I);
            cVar2 = eVar.f5543K;
        } else {
            n = c.n(eVar.f5542J);
            cVar2 = eVar.f5544L;
        }
        int n2 = c.n(cVar2);
        cVar.t();
        return n2 - n;
    }

    public final void c(int i2, n nVar) {
        Iterator it = this.f5817a.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            ArrayList arrayList = nVar.f5817a;
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
            }
            int i3 = nVar.f5818b;
            if (i2 == 0) {
                dVar.f5583n0 = i3;
            } else {
                dVar.f5585o0 = i3;
            }
        }
        this.f5821e = nVar.f5818b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i2 = this.f5819c;
        if (i2 == 0) {
            str = "Horizontal";
        } else if (i2 == 1) {
            str = "Vertical";
        } else if (i2 == 2) {
            str = "Both";
        } else {
            str = "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String i3 = a.i(sb, this.f5818b, "] <");
        Iterator it = this.f5817a.iterator();
        while (it.hasNext()) {
            StringBuilder c3 = f.c(i3, " ");
            c3.append(((d) it.next()).f5572h0);
            i3 = c3.toString();
        }
        return a.g(i3, " >");
    }
}
