package androidx.fragment.app;

import A.a;
import G.e;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import s.f;

public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    public int f3359a;

    /* renamed from: b  reason: collision with root package name */
    public int f3360b;

    /* renamed from: c  reason: collision with root package name */
    public final Fragment f3361c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f3362d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f3363e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public boolean f3364f = false;
    public boolean g = false;

    /* renamed from: h  reason: collision with root package name */
    public final e0 f3365h;

    public t0(int i2, int i3, e0 e0Var, e eVar) {
        Fragment fragment = e0Var.f3275c;
        this.f3359a = i2;
        this.f3360b = i3;
        this.f3361c = fragment;
        eVar.b(new C0202v(this, 3));
        this.f3365h = e0Var;
    }

    public final void a() {
        if (!this.f3364f) {
            this.f3364f = true;
            HashSet hashSet = this.f3363e;
            if (hashSet.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(hashSet).iterator();
            while (it.hasNext()) {
                ((e) it.next()).a();
            }
        }
    }

    public final void b() {
        if (!this.g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            Iterator it = this.f3362d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f3365h.j();
    }

    public final void c(int i2, int i3) {
        int d2 = f.d(i3);
        Fragment fragment = this.f3361c;
        if (d2 != 0) {
            if (d2 != 1) {
                if (d2 == 2) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + a.I(this.f3359a) + " -> REMOVED. mLifecycleImpact  = " + a.H(this.f3360b) + " to REMOVING.");
                    }
                    this.f3359a = 1;
                    this.f3360b = 3;
                }
            } else if (this.f3359a == 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + a.H(this.f3360b) + " to ADDING.");
                }
                this.f3359a = 2;
                this.f3360b = 2;
            }
        } else if (this.f3359a != 1) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + a.I(this.f3359a) + " -> " + a.I(i2) + ". ");
            }
            this.f3359a = i2;
        }
    }

    public final void d() {
        int i2 = this.f3360b;
        e0 e0Var = this.f3365h;
        if (i2 == 2) {
            Fragment fragment = e0Var.f3275c;
            View findFocus = fragment.mView.findFocus();
            if (findFocus != null) {
                fragment.setFocusedView(findFocus);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + fragment);
                }
            }
            View requireView = this.f3361c.requireView();
            if (requireView.getParent() == null) {
                e0Var.a();
                requireView.setAlpha(0.0f);
            }
            if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                requireView.setVisibility(4);
            }
            requireView.setAlpha(fragment.getPostOnViewCreatedAlpha());
        } else if (i2 == 3) {
            Fragment fragment2 = e0Var.f3275c;
            View requireView2 = fragment2.requireView();
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + fragment2);
            }
            requireView2.clearFocus();
        }
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + a.I(this.f3359a) + "} {mLifecycleImpact = " + a.H(this.f3360b) + "} {mFragment = " + this.f3361c + "}";
    }
}
