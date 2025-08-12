package androidx.fragment.app;

import A.a;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.fragment.app.d  reason: case insensitive filesystem */
public final class C0185d implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3264c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3265d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3266f;
    public final /* synthetic */ Object g;

    public C0185d(C0194m mVar, ArrayList arrayList, t0 t0Var) {
        this.g = mVar;
        this.f3265d = arrayList;
        this.f3266f = t0Var;
    }

    public final void run() {
        switch (this.f3264c) {
            case 0:
                List list = (List) this.f3265d;
                t0 t0Var = (t0) this.f3266f;
                if (list.contains(t0Var)) {
                    list.remove(t0Var);
                    ((C0194m) this.g).getClass();
                    a.a(t0Var.f3359a, t0Var.f3361c.mView);
                    return;
                }
                return;
            default:
                ((p0) this.f3265d).getClass();
                p0.g((Rect) this.g, (View) this.f3266f);
                return;
        }
    }

    public C0185d(p0 p0Var, View view, Rect rect) {
        this.f3265d = p0Var;
        this.f3266f = view;
        this.g = rect;
    }
}
