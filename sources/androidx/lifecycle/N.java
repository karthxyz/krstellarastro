package androidx.lifecycle;

import C.j;
import C0.m;
import a0.C0074a;
import a0.C0075b;
import a0.C0076c;
import a0.C0077d;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.guruvashishta.brahmaved.R;
import f1.g;
import f1.l;
import j0.C0350c;
import j0.C0351d;
import j0.C0353f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

public abstract class N {

    /* renamed from: a  reason: collision with root package name */
    public static final V f3426a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final V f3427b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final V f3428c = new Object();

    public static final void a(U u2, C0351d dVar, C0221o oVar) {
        Object obj;
        g.e(dVar, "registry");
        g.e(oVar, "lifecycle");
        HashMap hashMap = u2.f3448a;
        if (hashMap == null) {
            obj = null;
        } else {
            synchronized (hashMap) {
                obj = u2.f3448a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController != null && !savedStateHandleController.f3445f) {
            savedStateHandleController.b(oVar, dVar);
            i(oVar, dVar);
        }
    }

    public static L b(Bundle bundle, Bundle bundle2) {
        if (bundle != null) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state".toString());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = parcelableArrayList.get(i2);
                g.c(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i2));
            }
            return new L(linkedHashMap);
        } else if (bundle2 == null) {
            return new L();
        } else {
            HashMap hashMap = new HashMap();
            for (String next : bundle2.keySet()) {
                g.d(next, "key");
                hashMap.put(next, bundle2.get(next));
            }
            return new L(hashMap);
        }
    }

    public static final L c(C0076c cVar) {
        P p2;
        Bundle bundle;
        V v2 = f3426a;
        LinkedHashMap linkedHashMap = cVar.f1878a;
        C0353f fVar = (C0353f) linkedHashMap.get(v2);
        if (fVar != null) {
            Z z2 = (Z) linkedHashMap.get(f3427b);
            if (z2 != null) {
                Bundle bundle2 = (Bundle) linkedHashMap.get(f3428c);
                String str = (String) linkedHashMap.get(V.f3452d);
                if (str != null) {
                    C0350c b3 = fVar.getSavedStateRegistry().b();
                    if (b3 instanceof P) {
                        p2 = (P) b3;
                    } else {
                        p2 = null;
                    }
                    if (p2 != null) {
                        LinkedHashMap linkedHashMap2 = f(z2).f3435d;
                        L l2 = (L) linkedHashMap2.get(str);
                        if (l2 != null) {
                            return l2;
                        }
                        Class[] clsArr = L.f3415f;
                        p2.c();
                        Bundle bundle3 = p2.f3433c;
                        if (bundle3 != null) {
                            bundle = bundle3.getBundle(str);
                        } else {
                            bundle = null;
                        }
                        Bundle bundle4 = p2.f3433c;
                        if (bundle4 != null) {
                            bundle4.remove(str);
                        }
                        Bundle bundle5 = p2.f3433c;
                        if (bundle5 != null && bundle5.isEmpty()) {
                            p2.f3433c = null;
                        }
                        L b4 = b(bundle, bundle2);
                        linkedHashMap2.put(str, b4);
                        return b4;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static void d(Activity activity, C0219m mVar) {
        g.e(activity, "activity");
        g.e(mVar, "event");
        if (activity instanceof C0225t) {
            C0221o lifecycle = ((C0225t) activity).getLifecycle();
            if (lifecycle instanceof C0227v) {
                ((C0227v) lifecycle).e(mVar);
            }
        }
    }

    public static final void e(C0353f fVar) {
        g.e(fVar, "<this>");
        C0220n nVar = ((C0227v) fVar.getLifecycle()).f3475c;
        if (nVar != C0220n.f3466d && nVar != C0220n.f3467f) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (fVar.getSavedStateRegistry().b() == null) {
            P p2 = new P(fVar.getSavedStateRegistry(), (Z) fVar);
            fVar.getSavedStateRegistry().d("androidx.lifecycle.internal.SavedStateHandlesProvider", p2);
            fVar.getLifecycle().a(new SavedStateHandleAttacher(p2));
        }
    }

    public static final Q f(Z z2) {
        C0075b bVar;
        g.e(z2, "<this>");
        ArrayList arrayList = new ArrayList();
        Class<Q> cls = Q.class;
        Class a3 = l.a(cls).a();
        g.c(a3, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        arrayList.add(new C0077d(a3));
        C0077d[] dVarArr = (C0077d[]) arrayList.toArray(new C0077d[0]);
        j jVar = new j((C0077d[]) Arrays.copyOf(dVarArr, dVarArr.length));
        Y viewModelStore = z2.getViewModelStore();
        if (z2 instanceof C0215i) {
            bVar = ((C0215i) z2).getDefaultViewModelCreationExtras();
        } else {
            bVar = C0074a.f1877b;
        }
        return (Q) new m(viewModelStore, (X) jVar, bVar).K("androidx.lifecycle.internal.SavedStateHandlesVM", cls);
    }

    public static void g(Activity activity) {
        g.e(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            J.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new J());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new Fragment(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static final void h(View view, C0225t tVar) {
        g.e(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, tVar);
    }

    public static void i(C0221o oVar, C0351d dVar) {
        C0220n nVar = ((C0227v) oVar).f3475c;
        if (nVar == C0220n.f3466d || nVar.compareTo(C0220n.g) >= 0) {
            dVar.e();
        } else {
            oVar.a(new LegacySavedStateHandleController$tryToAddRecreator$1(oVar, dVar));
        }
    }
}
