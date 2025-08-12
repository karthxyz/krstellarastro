package androidx.appcompat.view.menu;

import C.j;
import android.view.ActionProvider;

public final class r implements ActionProvider.VisibilityListener {

    /* renamed from: a  reason: collision with root package name */
    public j f2152a;

    /* renamed from: b  reason: collision with root package name */
    public final ActionProvider f2153b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v f2154c;

    public r(v vVar, ActionProvider actionProvider) {
        this.f2154c = vVar;
        this.f2153b = actionProvider;
    }

    public final void onActionProviderVisibilityChanged(boolean z2) {
        j jVar = this.f2152a;
        if (jVar != null) {
            q qVar = (q) jVar.f101d;
            qVar.n.onItemVisibleChanged(qVar);
        }
    }
}
