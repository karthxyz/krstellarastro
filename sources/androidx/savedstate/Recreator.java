package androidx.savedstate;

import A.a;
import android.os.Bundle;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.N;
import androidx.lifecycle.U;
import androidx.lifecycle.Y;
import androidx.lifecycle.Z;
import androidx.lifecycle.r;
import f1.g;
import j0.C0349b;
import j0.C0351d;
import j0.C0353f;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

public final class Recreator implements r {

    /* renamed from: c  reason: collision with root package name */
    public final C0353f f3780c;

    public Recreator(C0353f fVar) {
        g.e(fVar, "owner");
        this.f3780c = fVar;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        if (mVar == C0219m.ON_CREATE) {
            tVar.getLifecycle().b(this);
            C0353f fVar = this.f3780c;
            Bundle a3 = fVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
            if (a3 != null) {
                ArrayList<String> stringArrayList = a3.getStringArrayList("classes_to_restore");
                if (stringArrayList != null) {
                    for (String next : stringArrayList) {
                        try {
                            Class<? extends U> asSubclass = Class.forName(next, false, Recreator.class.getClassLoader()).asSubclass(C0349b.class);
                            g.d(asSubclass, "{\n                Class.…class.java)\n            }");
                            try {
                                Constructor<? extends U> declaredConstructor = asSubclass.getDeclaredConstructor((Class[]) null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance((Object[]) null);
                                    g.d(newInstance, "{\n                constr…wInstance()\n            }");
                                    C0349b bVar = (C0349b) newInstance;
                                    if (fVar instanceof Z) {
                                        Y viewModelStore = ((Z) fVar).getViewModelStore();
                                        C0351d savedStateRegistry = fVar.getSavedStateRegistry();
                                        viewModelStore.getClass();
                                        LinkedHashMap linkedHashMap = viewModelStore.f3455a;
                                        Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                        while (it.hasNext()) {
                                            String str = (String) it.next();
                                            g.e(str, "key");
                                            U u2 = (U) linkedHashMap.get(str);
                                            g.b(u2);
                                            N.a(u2, savedStateRegistry, fVar.getLifecycle());
                                        }
                                        if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                            savedStateRegistry.e();
                                        }
                                    } else {
                                        throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                                    }
                                } catch (Exception e2) {
                                    throw new RuntimeException(a.r("Failed to instantiate ", next), e2);
                                }
                            } catch (NoSuchMethodException e3) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                            }
                        } catch (ClassNotFoundException e4) {
                            throw new RuntimeException(a.s("Class ", next, " wasn't found"), e4);
                        }
                    }
                    return;
                }
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
