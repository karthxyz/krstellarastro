package androidx.fragment.app;

import a0.C0075b;
import a0.C0076c;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.C0215i;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0227v;
import androidx.lifecycle.N;
import androidx.lifecycle.V;
import androidx.lifecycle.Y;
import androidx.lifecycle.Z;
import j0.C0351d;
import j0.C0352e;
import j0.C0353f;
import java.util.LinkedHashMap;

public final class q0 implements C0215i, C0353f, Z {

    /* renamed from: c  reason: collision with root package name */
    public final Fragment f3347c;

    /* renamed from: d  reason: collision with root package name */
    public final Y f3348d;

    /* renamed from: f  reason: collision with root package name */
    public C0227v f3349f = null;
    public C0352e g = null;

    public q0(Fragment fragment, Y y2) {
        this.f3347c = fragment;
        this.f3348d = y2;
    }

    public final void a(C0219m mVar) {
        this.f3349f.e(mVar);
    }

    public final void b() {
        if (this.f3349f == null) {
            this.f3349f = new C0227v(this);
            C0352e eVar = new C0352e(this);
            this.g = eVar;
            eVar.a();
        }
    }

    public final C0075b getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.f3347c;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        C0076c cVar = new C0076c();
        LinkedHashMap linkedHashMap = cVar.f1878a;
        if (application != null) {
            linkedHashMap.put(V.f3451c, application);
        }
        linkedHashMap.put(N.f3426a, fragment);
        linkedHashMap.put(N.f3427b, this);
        if (fragment.getArguments() != null) {
            linkedHashMap.put(N.f3428c, fragment.getArguments());
        }
        return cVar;
    }

    public final C0221o getLifecycle() {
        b();
        return this.f3349f;
    }

    public final C0351d getSavedStateRegistry() {
        b();
        return this.g.f5116b;
    }

    public final Y getViewModelStore() {
        b();
        return this.f3348d;
    }
}
