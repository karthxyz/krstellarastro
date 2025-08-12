package androidx.fragment.app;

import android.view.View;

/* renamed from: androidx.fragment.app.p  reason: case insensitive filesystem */
public final class C0197p extends G {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ G f3345c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0198q f3346d;

    public C0197p(C0198q qVar, G g) {
        this.f3346d = qVar;
        this.f3345c = g;
    }

    public final View b(int i2) {
        G g = this.f3345c;
        return g.c() ? g.b(i2) : this.f3346d.onFindViewById(i2);
    }

    public final boolean c() {
        return this.f3345c.c() || this.f3346d.onHasView();
    }
}
