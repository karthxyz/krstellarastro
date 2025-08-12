package androidx.fragment.app;

import java.util.ArrayList;

/* renamed from: androidx.fragment.app.g  reason: case insensitive filesystem */
public final class C0188g implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3283c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3284d;

    public /* synthetic */ C0188g(Object obj, int i2) {
        this.f3283c = i2;
        this.f3284d = obj;
    }

    public final void run() {
        switch (this.f3283c) {
            case 0:
                C0189h hVar = (C0189h) this.f3284d;
                hVar.f3294b.endViewTransition(hVar.f3295c);
                hVar.f3296d.a();
                return;
            case 1:
                i0.a(4, (ArrayList) this.f3284d);
                return;
            case 2:
                C0198q qVar = (C0198q) this.f3284d;
                qVar.mOnDismissListener.onDismiss(qVar.mDialog);
                return;
            case 3:
                ((C0194m) this.f3284d).d();
                return;
            default:
                ((X) this.f3284d).x(true);
                return;
        }
    }
}
