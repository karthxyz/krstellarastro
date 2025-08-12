package j0;

import android.os.Bundle;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0227v;
import androidx.savedstate.Recreator;
import f1.g;
import java.util.Map;
import m.d;
import m.f;

/* renamed from: j0.e  reason: case insensitive filesystem */
public final class C0352e {

    /* renamed from: a  reason: collision with root package name */
    public final C0353f f5115a;

    /* renamed from: b  reason: collision with root package name */
    public final C0351d f5116b = new C0351d();

    /* renamed from: c  reason: collision with root package name */
    public boolean f5117c;

    public C0352e(C0353f fVar) {
        this.f5115a = fVar;
    }

    public final void a() {
        C0353f fVar = this.f5115a;
        C0221o lifecycle = fVar.getLifecycle();
        if (((C0227v) lifecycle).f3475c == C0220n.f3466d) {
            lifecycle.a(new Recreator(fVar));
            this.f5116b.c(lifecycle);
            this.f5117c = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
    }

    public final void b(Bundle bundle) {
        boolean z2;
        Bundle bundle2;
        if (!this.f5117c) {
            a();
        }
        C0227v vVar = (C0227v) this.f5115a.getLifecycle();
        if (vVar.f3475c.compareTo(C0220n.g) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            C0351d dVar = this.f5116b;
            if (!dVar.f5110b) {
                throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
            } else if (!dVar.f5112d) {
                if (bundle != null) {
                    bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                } else {
                    bundle2 = null;
                }
                dVar.f5111c = bundle2;
                dVar.f5112d = true;
            } else {
                throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
            }
        } else {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + vVar.f3475c).toString());
        }
    }

    public final void c(Bundle bundle) {
        g.e(bundle, "outBundle");
        C0351d dVar = this.f5116b;
        dVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = dVar.f5111c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        f fVar = dVar.f5109a;
        fVar.getClass();
        d dVar2 = new d(fVar);
        fVar.f5248f.put(dVar2, Boolean.FALSE);
        while (dVar2.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar2.next();
            bundle2.putBundle((String) entry.getKey(), ((C0350c) entry.getValue()).a());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }
}
