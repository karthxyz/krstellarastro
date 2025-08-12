package u0;

import D0.m;
import K1.C0512d;
import T0.i;
import W0.d;
import Y0.h;
import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import e1.p;

/* renamed from: u0.o  reason: case insensitive filesystem */
public final class C0441o extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ boolean f5747i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Context f5748j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0441o(Context context, d dVar) {
        super(2, dVar);
        this.f5748j = context;
    }

    public final Object e(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        i iVar = i.f1776a;
        ((C0441o) k((d) obj2, bool)).m(iVar);
        return iVar;
    }

    public final d k(d dVar, Object obj) {
        C0441o oVar = new C0441o(this.f5748j, dVar);
        oVar.f5747i = ((Boolean) obj).booleanValue();
        return oVar;
    }

    public final Object m(Object obj) {
        C0512d.G(obj);
        m.a(this.f5748j, RescheduleReceiver.class, this.f5747i);
        return i.f1776a;
    }
}
