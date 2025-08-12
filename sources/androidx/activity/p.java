package androidx.activity;

import T0.i;
import U0.d;
import androidx.fragment.app.O;
import e1.l;
import f1.g;
import f1.h;
import java.util.ListIterator;

public final class p extends h implements l {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1962d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ x f1963f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(x xVar, int i2) {
        super(1);
        this.f1962d = i2;
        this.f1963f = xVar;
    }

    public final Object f(Object obj) {
        Object obj2;
        Object obj3;
        b bVar = (b) obj;
        switch (this.f1962d) {
            case 0:
                g.e(bVar, "backEvent");
                x xVar = this.f1963f;
                d dVar = xVar.f2000b;
                ListIterator listIterator = dVar.listIterator(dVar.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((O) obj2).f3170a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                xVar.f2001c = (O) obj2;
                return i.f1776a;
            default:
                g.e(bVar, "backEvent");
                d dVar2 = this.f1963f.f2000b;
                ListIterator listIterator2 = dVar2.listIterator(dVar2.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        obj3 = listIterator2.previous();
                        if (((O) obj3).f3170a) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                O o2 = (O) obj3;
                return i.f1776a;
        }
    }
}
