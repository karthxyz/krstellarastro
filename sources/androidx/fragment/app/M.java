package androidx.fragment.app;

import J.a;
import android.content.res.Configuration;
import z.E;
import z.o;

public final /* synthetic */ class M implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3166a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ X f3167b;

    public /* synthetic */ M(X x2, int i2) {
        this.f3166a = i2;
        this.f3167b = x2;
    }

    public final void accept(Object obj) {
        switch (this.f3166a) {
            case 0:
                Configuration configuration = (Configuration) obj;
                X x2 = this.f3167b;
                if (x2.I()) {
                    x2.h(false, configuration);
                    return;
                }
                return;
            case 1:
                Integer num = (Integer) obj;
                X x3 = this.f3167b;
                if (x3.I() && num.intValue() == 80) {
                    x3.l(false);
                    return;
                }
                return;
            case 2:
                o oVar = (o) obj;
                X x4 = this.f3167b;
                if (x4.I()) {
                    x4.m(oVar.f5959a, false);
                    return;
                }
                return;
            default:
                E e2 = (E) obj;
                X x5 = this.f3167b;
                if (x5.I()) {
                    x5.r(e2.f5946a, false);
                    return;
                }
                return;
        }
    }
}
