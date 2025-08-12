package m1;

import n1.d;
import r1.o;
import r1.w;
import t1.C0570d;

/* renamed from: m1.x  reason: case insensitive filesystem */
public abstract class C0543x {

    /* renamed from: a  reason: collision with root package name */
    public static final C0544y f6454a;

    static {
        String str;
        C0544y yVar;
        int i2 = w.f6674a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null || !Boolean.parseBoolean(str)) {
            yVar = C0542w.f6452q;
        } else {
            C0570d dVar = C.f6373a;
            d dVar2 = o.f6668a;
            d dVar3 = dVar2.f6460j;
            if (!(dVar2 instanceof C0544y)) {
                yVar = C0542w.f6452q;
            } else {
                yVar = dVar2;
            }
        }
        f6454a = yVar;
    }
}
