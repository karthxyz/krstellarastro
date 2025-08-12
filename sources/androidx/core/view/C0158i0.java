package androidx.core.view;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.g;
import android.view.View;
import android.view.ViewGroup;
import e1.p;
import f1.e;
import f1.l;
import f1.m;
import k1.c;

/* renamed from: androidx.core.view.i0  reason: case insensitive filesystem */
public final class C0158i0 extends g implements p, e {

    /* renamed from: d  reason: collision with root package name */
    public final int f2941d = 2;

    /* renamed from: f  reason: collision with root package name */
    public int f2942f;
    public /* synthetic */ Object g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ View f2943i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0158i0(View view, d dVar) {
        super(dVar);
        this.f2943i = view;
    }

    public final int c() {
        return this.f2941d;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0158i0) k((d) obj2, (c) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        C0158i0 i0Var = new C0158i0(this.f2943i, dVar);
        i0Var.g = obj;
        return i0Var;
    }

    public final Object m(Object obj) {
        Object obj2;
        Object obj3 = a.f1858c;
        int i2 = this.f2942f;
        View view = this.f2943i;
        if (i2 != 0) {
            Object obj4 = i.f1776a;
            if (i2 == 1) {
                c cVar = (c) this.g;
                C0512d.G(obj);
                if (view instanceof ViewGroup) {
                    this.g = null;
                    this.f2942f = 2;
                    cVar.getClass();
                    F f2 = new F(new C0156h0((ViewGroup) view, 0));
                    if (!f2.f2884d.hasNext()) {
                        obj2 = obj4;
                    } else {
                        cVar.f5185f = f2;
                        cVar.f5183c = 2;
                        cVar.g = this;
                        obj2 = obj3;
                    }
                    if (obj2 != obj3) {
                        obj2 = obj4;
                    }
                    if (obj2 == obj3) {
                        return obj3;
                    }
                }
            } else if (i2 == 2) {
                C0512d.G(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj4;
        }
        C0512d.G(obj);
        c cVar2 = (c) this.g;
        this.g = cVar2;
        this.f2942f = 1;
        cVar2.f5184d = view;
        cVar2.f5183c = 3;
        cVar2.g = this;
        return obj3;
    }

    public final String toString() {
        if (this.f1869c != null) {
            return super.toString();
        }
        l.f4915a.getClass();
        String a3 = m.a(this);
        f1.g.d(a3, "renderLambdaToString(this)");
        return a3;
    }
}
