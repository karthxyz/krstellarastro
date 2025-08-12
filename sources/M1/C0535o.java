package m1;

import W0.g;
import W0.i;
import e1.p;
import f1.h;

/* renamed from: m1.o  reason: case insensitive filesystem */
public final class C0535o extends h implements p {

    /* renamed from: f  reason: collision with root package name */
    public static final C0535o f6435f = new C0535o(2, 0);
    public static final C0535o g = new C0535o(2, 1);

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f6436d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0535o(int i2, int i3) {
        super(i2);
        this.f6436d = i3;
    }

    public final Object e(Object obj, Object obj2) {
        switch (this.f6436d) {
            case 0:
                return ((i) obj).l((g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                g gVar = (g) obj2;
                return bool;
            default:
                return ((i) obj).l((g) obj2);
        }
    }
}
