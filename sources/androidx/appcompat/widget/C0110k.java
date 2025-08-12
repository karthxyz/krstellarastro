package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.o;

/* renamed from: androidx.appcompat.widget.k  reason: case insensitive filesystem */
public final class C0110k implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final C0106i f2440c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0116n f2441d;

    public C0110k(C0116n nVar, C0106i iVar) {
        this.f2441d = nVar;
        this.f2440c = iVar;
    }

    public final void run() {
        C0116n nVar = this.f2441d;
        o oVar = nVar.f2461f;
        if (oVar != null) {
            oVar.changeMenuMode();
        }
        View view = (View) nVar.f2465p;
        if (!(view == null || view.getWindowToken() == null)) {
            C0106i iVar = this.f2440c;
            if (!iVar.b()) {
                if (iVar.f2169f != null) {
                    iVar.d(0, 0, false, false);
                }
            }
            nVar.f2454B = iVar;
        }
        nVar.f2456D = null;
    }
}
