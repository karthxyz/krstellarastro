package androidx.lifecycle;

import T0.g;
import android.os.Bundle;
import j0.C0350c;
import j0.C0351d;
import java.util.Map;

public final class P implements C0350c {

    /* renamed from: a  reason: collision with root package name */
    public final C0351d f3431a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3432b;

    /* renamed from: c  reason: collision with root package name */
    public Bundle f3433c;

    /* renamed from: d  reason: collision with root package name */
    public final g f3434d;

    public P(C0351d dVar, Z z2) {
        f1.g.e(dVar, "savedStateRegistry");
        f1.g.e(z2, "viewModelStoreOwner");
        this.f3431a = dVar;
        this.f3434d = new g(new O(z2, 0));
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3433c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : b().f3435d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a3 = ((L) entry.getValue()).f3420e.a();
            if (!f1.g.a(a3, Bundle.EMPTY)) {
                bundle.putBundle(str, a3);
            }
        }
        this.f3432b = false;
        return bundle;
    }

    public final Q b() {
        return (Q) this.f3434d.a();
    }

    public final void c() {
        if (!this.f3432b) {
            Bundle a3 = this.f3431a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.f3433c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (a3 != null) {
                bundle.putAll(a3);
            }
            this.f3433c = bundle;
            this.f3432b = true;
            b();
        }
    }
}
