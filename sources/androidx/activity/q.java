package androidx.activity;

import T0.i;
import U0.d;
import androidx.fragment.app.O;
import e1.a;
import f1.h;
import java.util.ListIterator;

public final class q extends h implements a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1964d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ x f1965f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(x xVar, int i2) {
        super(0);
        this.f1964d = i2;
        this.f1965f = xVar;
    }

    public final Object a() {
        Object obj;
        switch (this.f1964d) {
            case 0:
                this.f1965f.b();
                return i.f1776a;
            case 1:
                x xVar = this.f1965f;
                d dVar = xVar.f2000b;
                ListIterator listIterator = dVar.listIterator(dVar.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj = listIterator.previous();
                        if (((O) obj).f3170a) {
                        }
                    } else {
                        obj = null;
                    }
                }
                O o2 = (O) obj;
                xVar.f2001c = null;
                return i.f1776a;
            default:
                this.f1965f.b();
                return i.f1776a;
        }
    }
}
