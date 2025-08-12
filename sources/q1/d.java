package q1;

import U0.f;
import W0.i;
import W0.j;
import X0.a;
import e1.l;
import java.util.ArrayList;
import m1.C0541v;
import o1.q;
import p1.g;
import p1.h;

public abstract class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final i f6588a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6589b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6590c;

    public d(i iVar, int i2, int i3) {
        this.f6588a = iVar;
        this.f6589b = i2;
        this.f6590c = i3;
    }

    public Object a(h hVar, W0.d dVar) {
        Object c3 = C0541v.c(new b(hVar, this, (W0.d) null), dVar);
        if (c3 == a.f1858c) {
            return c3;
        }
        return T0.i.f1776a;
    }

    public abstract Object b(q qVar, W0.d dVar);

    public abstract d c(i iVar, int i2, int i3);

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        j jVar = j.f1848c;
        i iVar = this.f6588a;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i2 = this.f6589b;
        if (i2 != -3) {
            arrayList.add("capacity=" + i2);
        }
        int i3 = this.f6590c;
        if (i3 != 1) {
            arrayList.add("onBufferOverflow=".concat(com.google.common.math.a.s(i3)));
        }
        return getClass().getSimpleName() + '[' + f.O(arrayList, ", ", (l) null, 62) + ']';
    }
}
