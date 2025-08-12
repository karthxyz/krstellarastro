package g0;

import C0.f;
import C0.s;
import U0.p;
import V0.h;
import f1.g;
import java.util.Collections;
import java.util.Set;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final s f4955a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f4956b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f4957c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f4958d;

    public l(s sVar, int[] iArr, String[] strArr) {
        boolean z2;
        Set set;
        g.e(sVar, "observer");
        this.f4955a = sVar;
        this.f4956b = iArr;
        this.f4957c = strArr;
        if (strArr.length == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            set = Collections.singleton(strArr[0]);
            g.d(set, "singleton(element)");
        } else {
            set = p.f1789c;
        }
        this.f4958d = set;
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final void a(Set set) {
        int[] iArr = this.f4956b;
        int length = iArr.length;
        Set set2 = p.f1789c;
        h hVar = set2;
        if (length != 0) {
            int i2 = 0;
            if (length != 1) {
                h hVar2 = new h();
                int length2 = iArr.length;
                int i3 = 0;
                while (i2 < length2) {
                    int i4 = i3 + 1;
                    if (set.contains(Integer.valueOf(iArr[i2]))) {
                        hVar2.add(this.f4957c[i3]);
                    }
                    i2++;
                    i3 = i4;
                }
                f.f(hVar2);
                hVar = hVar2;
            } else {
                hVar = set2;
                if (set.contains(Integer.valueOf(iArr[0]))) {
                    hVar = this.f4958d;
                }
            }
        }
        if (!hVar.isEmpty()) {
            this.f4955a.F(hVar);
        }
    }
}
