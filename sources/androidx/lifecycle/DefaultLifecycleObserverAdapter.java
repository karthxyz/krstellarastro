package androidx.lifecycle;

import f1.g;

public final class DefaultLifecycleObserverAdapter implements r {

    /* renamed from: c  reason: collision with root package name */
    public final C0211e f3403c;

    /* renamed from: d  reason: collision with root package name */
    public final r f3404d;

    public DefaultLifecycleObserverAdapter(C0211e eVar, r rVar) {
        g.e(eVar, "defaultLifecycleObserver");
        this.f3403c = eVar;
        this.f3404d = rVar;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        int i2 = C0212f.f3463a[mVar.ordinal()];
        C0211e eVar = this.f3403c;
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
                eVar.getClass();
                break;
            case 3:
                eVar.onResume();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        r rVar = this.f3404d;
        if (rVar != null) {
            rVar.a(tVar, mVar);
        }
    }
}
