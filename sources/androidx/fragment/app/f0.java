package androidx.fragment.app;

import G.d;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public final class f0 implements d {

    /* renamed from: c  reason: collision with root package name */
    public final Object f3280c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3281d;

    /* renamed from: f  reason: collision with root package name */
    public final Object f3282f;
    public Object g;

    public f0() {
        this.f3280c = new ArrayList();
        this.f3281d = new HashMap();
        this.f3282f = new HashMap();
    }

    public void a() {
        View view = (View) this.f3280c;
        view.clearAnimation();
        ((ViewGroup) this.f3281d).endViewTransition(view);
        ((C0191j) this.f3282f).a();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + ((t0) this.g) + " has been cancelled.");
        }
    }

    public void b(Fragment fragment) {
        if (!((ArrayList) this.f3280c).contains(fragment)) {
            synchronized (((ArrayList) this.f3280c)) {
                ((ArrayList) this.f3280c).add(fragment);
            }
            fragment.mAdded = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    public Fragment c(String str) {
        e0 e0Var = (e0) ((HashMap) this.f3281d).get(str);
        if (e0Var != null) {
            return e0Var.f3275c;
        }
        return null;
    }

    public Fragment d(String str) {
        Fragment findFragmentByWho;
        for (e0 e0Var : ((HashMap) this.f3281d).values()) {
            if (e0Var != null && (findFragmentByWho = e0Var.f3275c.findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    public ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (e0 e0Var : ((HashMap) this.f3281d).values()) {
            if (e0Var != null) {
                arrayList.add(e0Var);
            }
        }
        return arrayList;
    }

    public ArrayList f() {
        Fragment fragment;
        ArrayList arrayList = new ArrayList();
        for (e0 e0Var : ((HashMap) this.f3281d).values()) {
            if (e0Var != null) {
                fragment = e0Var.f3275c;
            } else {
                fragment = null;
            }
            arrayList.add(fragment);
        }
        return arrayList;
    }

    public List g() {
        ArrayList arrayList;
        if (((ArrayList) this.f3280c).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f3280c)) {
            arrayList = new ArrayList((ArrayList) this.f3280c);
        }
        return arrayList;
    }

    public void h(e0 e0Var) {
        Fragment fragment = e0Var.f3275c;
        String str = fragment.mWho;
        HashMap hashMap = (HashMap) this.f3281d;
        if (hashMap.get(str) == null) {
            hashMap.put(fragment.mWho, e0Var);
            if (fragment.mRetainInstanceChangedWhileDetached) {
                if (fragment.mRetainInstance) {
                    ((a0) this.g).c(fragment);
                } else {
                    ((a0) this.g).f(fragment);
                }
                fragment.mRetainInstanceChangedWhileDetached = false;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Added fragment to active set " + fragment);
            }
        }
    }

    public void i(e0 e0Var) {
        Fragment fragment = e0Var.f3275c;
        if (fragment.mRetainInstance) {
            ((a0) this.g).f(fragment);
        }
        if (((e0) ((HashMap) this.f3281d).put(fragment.mWho, (Object) null)) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    public f0(View view, ViewGroup viewGroup, C0191j jVar, t0 t0Var) {
        this.f3280c = view;
        this.f3281d = viewGroup;
        this.f3282f = jVar;
        this.g = t0Var;
    }
}
