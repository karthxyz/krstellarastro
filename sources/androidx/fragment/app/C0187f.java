package androidx.fragment.app;

import C0.m;
import G.d;
import android.animation.Animator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.fragment.app.f  reason: case insensitive filesystem */
public final class C0187f implements d {

    /* renamed from: c  reason: collision with root package name */
    public final Cloneable f3278c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3279d;

    public C0187f(Animator animator) {
        this.f3279d = null;
        this.f3278c = animator;
    }

    public void a() {
        ((Animator) this.f3278c).end();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animator from operation " + ((t0) this.f3279d) + " has been canceled.");
        }
    }

    public void b(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.b(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void c(boolean z2) {
        X x2 = (X) this.f3279d;
        Context context = x2.f3215u.f3159d;
        Fragment fragment = x2.f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.c(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void d(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.d(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void e(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.e(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void f(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.f(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void g(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.g(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void h(boolean z2) {
        X x2 = (X) this.f3279d;
        Context context = x2.f3215u.f3159d;
        Fragment fragment = x2.f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.h(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void i(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void j(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.j(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void k(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.k(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void l(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.l(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void m(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public void n(Fragment fragment, View view, boolean z2) {
        Fragment fragment2 = ((X) this.f3279d).f3217w;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f3208m.n(fragment, view, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                m mVar = l2.f3164a;
                X x2 = (X) this.f3279d;
                if (fragment == ((Fragment) mVar.f145b)) {
                    C0187f fVar = x2.f3208m;
                    synchronized (((CopyOnWriteArrayList) fVar.f3278c)) {
                        try {
                            int size = ((CopyOnWriteArrayList) fVar.f3278c).size();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= size) {
                                    break;
                                } else if (((L) ((CopyOnWriteArrayList) fVar.f3278c).get(i2)).f3164a == mVar) {
                                    ((CopyOnWriteArrayList) fVar.f3278c).remove(i2);
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        } catch (Throwable th) {
                            while (true) {
                                throw th;
                            }
                        }
                    }
                    ((androidx.viewpager2.adapter.d) mVar.f147d).getClass();
                    androidx.viewpager2.adapter.d.a(view, (FrameLayout) mVar.f146c);
                }
            }
        }
    }

    public void o(boolean z2) {
        Fragment fragment = ((X) this.f3279d).f3217w;
        if (fragment != null) {
            fragment.getParentFragmentManager().f3208m.o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3278c).iterator();
        while (it.hasNext()) {
            L l2 = (L) it.next();
            if (!z2 || l2.f3165b) {
                l2.f3164a.getClass();
            }
        }
    }

    public C0187f(Animator animator, t0 t0Var) {
        this.f3278c = animator;
        this.f3279d = t0Var;
    }

    public C0187f(Animation animation) {
        this.f3279d = animation;
        this.f3278c = null;
    }

    public C0187f(X x2) {
        this.f3278c = new CopyOnWriteArrayList();
        this.f3279d = x2;
    }
}
