package androidx.transition;

import java.util.ArrayList;

/* renamed from: androidx.transition.k  reason: case insensitive filesystem */
public final class C0271k extends z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3845a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3846b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3847c = null;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3848d = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3849e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3850f;
    public final /* synthetic */ C0273m g;

    public C0271k(C0273m mVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.g = mVar;
        this.f3845a = obj;
        this.f3846b = arrayList;
        this.f3849e = obj2;
        this.f3850f = arrayList2;
    }

    public final void onTransitionEnd(C0284y yVar) {
        yVar.removeListener(this);
    }

    public final void onTransitionStart(C0284y yVar) {
        C0273m mVar = this.g;
        Object obj = this.f3845a;
        if (obj != null) {
            mVar.t(obj, this.f3846b, (ArrayList) null);
        }
        Object obj2 = this.f3847c;
        if (obj2 != null) {
            mVar.t(obj2, this.f3848d, (ArrayList) null);
        }
        Object obj3 = this.f3849e;
        if (obj3 != null) {
            mVar.t(obj3, this.f3850f, (ArrayList) null);
        }
    }
}
