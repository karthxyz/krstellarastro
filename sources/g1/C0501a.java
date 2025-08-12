package G1;

import K1.C0512d;
import android.support.v4.media.session.b;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v1.g;

/* renamed from: G1.a  reason: case insensitive filesystem */
public final class C0501a implements Cloneable {

    /* renamed from: c  reason: collision with root package name */
    public final g f6003c;

    /* renamed from: d  reason: collision with root package name */
    public final InetAddress f6004d;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f6005f;
    public final C0504d g;

    /* renamed from: i  reason: collision with root package name */
    public final C0503c f6006i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f6007j;

    public C0501a(g gVar, InetAddress inetAddress, List list, boolean z2, C0504d dVar, C0503c cVar) {
        b.v(gVar, "Target host");
        if (gVar.f6733f < 0) {
            int i2 = -1;
            InetAddress inetAddress2 = gVar.f6734i;
            String str = gVar.g;
            if (inetAddress2 != null) {
                if ("http".equalsIgnoreCase(str)) {
                    i2 = 80;
                } else if ("https".equalsIgnoreCase(str)) {
                    i2 = 443;
                }
                gVar = new g(inetAddress2, i2, str);
            } else {
                if ("http".equalsIgnoreCase(str)) {
                    i2 = 80;
                } else if ("https".equalsIgnoreCase(str)) {
                    i2 = 443;
                }
                gVar = new g(gVar.f6731c, i2, str);
            }
        }
        this.f6003c = gVar;
        this.f6004d = inetAddress;
        this.f6005f = (list == null || list.isEmpty()) ? null : new ArrayList(list);
        if (dVar == C0504d.f6012d) {
            b.d("Proxy required if tunnelled", this.f6005f != null);
        }
        this.f6007j = z2;
        this.g = dVar == null ? C0504d.f6011c : dVar;
        this.f6006i = cVar == null ? C0503c.f6008c : cVar;
    }

    public final int b() {
        ArrayList arrayList = this.f6005f;
        if (arrayList != null) {
            return 1 + arrayList.size();
        }
        return 1;
    }

    public final Object clone() {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0501a)) {
            return false;
        }
        C0501a aVar = (C0501a) obj;
        if (this.f6007j != aVar.f6007j || this.g != aVar.g || this.f6006i != aVar.f6006i || !C0512d.i(this.f6003c, aVar.f6003c) || !C0512d.i(this.f6004d, aVar.f6004d) || !C0512d.i(this.f6005f, aVar.f6005f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int t2 = C0512d.t(C0512d.t(17, this.f6003c), this.f6004d);
        ArrayList arrayList = this.f6005f;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                t2 = C0512d.t(t2, (g) it.next());
            }
        }
        return C0512d.t(C0512d.t(C0512d.s(t2, this.f6007j ? 1 : 0), this.g), this.f6006i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((b() * 30) + 50);
        InetAddress inetAddress = this.f6004d;
        if (inetAddress != null) {
            sb.append(inetAddress);
            sb.append("->");
        }
        sb.append('{');
        if (this.g == C0504d.f6012d) {
            sb.append('t');
        }
        if (this.f6006i == C0503c.f6009d) {
            sb.append('l');
        }
        if (this.f6007j) {
            sb.append('s');
        }
        sb.append("}->");
        ArrayList arrayList = this.f6005f;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((g) it.next());
                sb.append("->");
            }
        }
        sb.append(this.f6003c);
        return sb.toString();
    }
}
