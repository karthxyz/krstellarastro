package Y1;

import W1.a;
import W1.b;
import W1.c;
import W1.d;
import W1.f;
import W1.h;
import W1.j;
import com.google.common.base.Ascii;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public a f6151a;

    /* renamed from: b  reason: collision with root package name */
    public a f6152b;

    /* renamed from: c  reason: collision with root package name */
    public String f6153c;

    /* renamed from: d  reason: collision with root package name */
    public long f6154d;

    /* renamed from: e  reason: collision with root package name */
    public m f6155e;

    /* renamed from: f  reason: collision with root package name */
    public m f6156f;
    public int g;

    public m(c cVar, c cVar2, long j2, int i2) {
        h hVar;
        a aVar = (a) cVar;
        if (!aVar.r()) {
            if (aVar.c() instanceof b) {
                hVar = new h(aVar.b(), aVar.s(), 0);
            } else {
                hVar = new h(aVar.b(), aVar.s(), 0);
            }
            aVar = hVar;
        }
        this.f6151a = aVar;
        a aVar2 = (a) cVar2;
        this.f6152b = !aVar2.r() ? new j(aVar2) : aVar2;
        this.f6155e = null;
        this.f6156f = null;
        this.g = i2;
        this.f6154d = j2;
        this.f6153c = null;
    }

    public static void a(m mVar, c cVar, long j2, int i2) {
        mVar.g = i2;
        a aVar = (a) cVar;
        if (mVar.f6152b == null) {
            if (!aVar.r()) {
                aVar = new j(aVar);
            }
        } else if (!aVar.r()) {
            a aVar2 = mVar.f6152b;
            if (aVar2 instanceof j) {
                ((j) aVar2).D(aVar);
            } else {
                mVar.f6152b = new j(aVar);
            }
            mVar.f6154d = j2;
            String str = mVar.f6153c;
            if (str != null) {
                if (str.length() == aVar.s()) {
                    int s2 = aVar.s();
                    while (true) {
                        int i3 = s2 - 1;
                        if (s2 <= 0) {
                            return;
                        }
                        if (aVar.l(aVar.f6062f + i3) != mVar.f6153c.charAt(i3)) {
                            mVar.f6153c = null;
                            return;
                        }
                        s2 = i3;
                    }
                }
                mVar.f6153c = null;
            }
            return;
        }
        mVar.f6152b = aVar;
        mVar.f6154d = j2;
        mVar.f6153c = null;
    }

    public final String b() {
        if (this.f6153c == null) {
            this.f6153c = f.c(this.f6152b);
        }
        return this.f6153c;
    }

    public final void c(c cVar) {
        a aVar = this.f6151a;
        if (!(aVar instanceof d) || ((d) aVar).f6069u < 0) {
            int i2 = aVar.f6062f;
            int i3 = aVar.g;
            while (i2 < i3) {
                int i4 = i2 + 1;
                byte l2 = this.f6151a.l(i2);
                if (!(l2 == 10 || l2 == 13 || l2 == 58)) {
                    ((a) cVar).w(l2);
                }
                i2 = i4;
            }
        } else {
            ((a) cVar).u(aVar);
        }
        a aVar2 = (a) cVar;
        aVar2.w((byte) 58);
        aVar2.w((byte) 32);
        a aVar3 = this.f6152b;
        if ((!(aVar3 instanceof d) || ((d) aVar3).f6069u < 0) && this.f6154d < 0) {
            int i5 = aVar3.f6062f;
            int i6 = aVar3.g;
            while (i5 < i6) {
                int i7 = i5 + 1;
                byte l3 = this.f6152b.l(i5);
                if (!(l3 == 10 || l3 == 13)) {
                    aVar2.w(l3);
                }
                i5 = i7;
            }
        } else {
            aVar2.u(aVar3);
        }
        aVar2.w(Ascii.CR);
        aVar2.w((byte) 10);
    }

    public final String toString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer("[");
        String str2 = "";
        if (this.f6156f == null) {
            str = str2;
        } else {
            str = "<-";
        }
        stringBuffer.append(str);
        stringBuffer.append(f.c(this.f6151a));
        stringBuffer.append("=");
        stringBuffer.append(this.g);
        stringBuffer.append("=");
        stringBuffer.append(this.f6152b);
        if (this.f6155e != null) {
            str2 = "->";
        }
        stringBuffer.append(str2);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
