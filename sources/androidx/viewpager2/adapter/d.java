package androidx.viewpager2.adapter;

import C.j;
import C0.m;
import H0.C0016f0;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.C0144b0;
import androidx.fragment.app.C0182a;
import androidx.fragment.app.C0206z;
import androidx.fragment.app.E;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.L;
import androidx.fragment.app.X;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0221o;
import androidx.recyclerview.widget.H;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.common.math.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p.C0375b;
import p.C0380g;
import p.C0381h;

public abstract class d extends H {

    /* renamed from: a  reason: collision with root package name */
    public final C0221o f4016a;

    /* renamed from: b  reason: collision with root package name */
    public final X f4017b;

    /* renamed from: c  reason: collision with root package name */
    public final C0381h f4018c = new C0381h();

    /* renamed from: d  reason: collision with root package name */
    public final C0381h f4019d = new C0381h();

    /* renamed from: e  reason: collision with root package name */
    public final C0381h f4020e = new C0381h();

    /* renamed from: f  reason: collision with root package name */
    public c f4021f;
    public final j g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4022h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4023i;

    public d(E e2) {
        X supportFragmentManager = e2.getSupportFragmentManager();
        C0221o lifecycle = e2.getLifecycle();
        j jVar = new j(27, false);
        jVar.f101d = new CopyOnWriteArrayList();
        this.g = jVar;
        this.f4022h = false;
        this.f4023i = false;
        this.f4017b = supportFragmentManager;
        this.f4016a = lifecycle;
        super.setHasStableIds(true);
    }

    public static void a(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        } else if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public final boolean b(long j2) {
        return j2 >= 0 && j2 < ((long) getItemCount());
    }

    public abstract Fragment c(int i2);

    public final void d() {
        C0381h hVar;
        C0381h hVar2;
        Fragment fragment;
        View view;
        if (this.f4023i && !this.f4017b.K()) {
            C0380g gVar = new C0380g(0);
            int i2 = 0;
            while (true) {
                hVar = this.f4018c;
                int x2 = hVar.x();
                hVar2 = this.f4020e;
                if (i2 >= x2) {
                    break;
                }
                long u2 = hVar.u(i2);
                if (!b(u2)) {
                    gVar.add(Long.valueOf(u2));
                    hVar2.w(u2);
                }
                i2++;
            }
            if (!this.f4022h) {
                this.f4023i = false;
                for (int i3 = 0; i3 < hVar.x(); i3++) {
                    long u3 = hVar.u(i3);
                    if (hVar2.t(u3) < 0 && ((fragment = (Fragment) hVar.r(u3)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                        gVar.add(Long.valueOf(u3));
                    }
                }
            }
            C0375b bVar = new C0375b(gVar);
            while (bVar.hasNext()) {
                g(((Long) bVar.next()).longValue());
            }
        }
    }

    public final Long e(int i2) {
        Long l2 = null;
        int i3 = 0;
        while (true) {
            C0381h hVar = this.f4020e;
            if (i3 >= hVar.x()) {
                return l2;
            }
            if (((Integer) hVar.y(i3)).intValue() == i2) {
                if (l2 == null) {
                    l2 = Long.valueOf(hVar.u(i3));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
            i3++;
        }
    }

    public final void f(e eVar) {
        Fragment fragment = (Fragment) this.f4018c.r(eVar.getItemId());
        if (fragment != null) {
            FrameLayout frameLayout = (FrameLayout) eVar.itemView;
            View view = fragment.getView();
            if (fragment.isAdded() || view == null) {
                boolean isAdded = fragment.isAdded();
                X x2 = this.f4017b;
                if (isAdded && view == null) {
                    ((CopyOnWriteArrayList) x2.f3208m.f3278c).add(new L(new m(this, fragment, frameLayout)));
                } else if (!fragment.isAdded() || view.getParent() == null) {
                    if (fragment.isAdded()) {
                        a(view, frameLayout);
                    } else if (!x2.K()) {
                        ((CopyOnWriteArrayList) x2.f3208m.f3278c).add(new L(new m(this, fragment, frameLayout)));
                        j jVar = this.g;
                        jVar.getClass();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((CopyOnWriteArrayList) jVar.f101d).iterator();
                        if (!it.hasNext()) {
                            try {
                                fragment.setMenuVisibility(false);
                                C0182a aVar = new C0182a(x2);
                                aVar.c(0, fragment, "f" + eVar.getItemId(), 1);
                                aVar.i(fragment, C0220n.g);
                                aVar.f();
                                this.f4021f.b(false);
                            } finally {
                                j.r(arrayList);
                            }
                        } else {
                            a.n(it.next());
                            throw null;
                        }
                    } else if (!x2.f3190H) {
                        this.f4016a.a(new FragmentStateAdapter$1(this, eVar));
                    }
                } else if (view.getParent() != frameLayout) {
                    a(view, frameLayout);
                }
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    public final void g(long j2) {
        ViewParent parent;
        C0381h hVar = this.f4018c;
        Fragment fragment = (Fragment) hVar.r(j2);
        if (fragment != null) {
            if (!(fragment.getView() == null || (parent = fragment.getView().getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            boolean b3 = b(j2);
            C0381h hVar2 = this.f4019d;
            if (!b3) {
                hVar2.w(j2);
            }
            if (!fragment.isAdded()) {
                hVar.w(j2);
                return;
            }
            X x2 = this.f4017b;
            if (x2.K()) {
                this.f4023i = true;
                return;
            }
            boolean isAdded = fragment.isAdded();
            j jVar = this.g;
            if (isAdded && b(j2)) {
                jVar.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = ((CopyOnWriteArrayList) jVar.f101d).iterator();
                if (!it.hasNext()) {
                    C0206z V2 = x2.V(fragment);
                    j.r(arrayList);
                    hVar2.v(j2, V2);
                } else {
                    a.n(it.next());
                    throw null;
                }
            }
            jVar.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((CopyOnWriteArrayList) jVar.f101d).iterator();
            if (!it2.hasNext()) {
                try {
                    C0182a aVar = new C0182a(x2);
                    aVar.h(fragment);
                    aVar.f();
                    hVar.w(j2);
                } finally {
                    j.r(arrayList2);
                }
            } else {
                a.n(it2.next());
                throw null;
            }
        }
    }

    public final long getItemId(int i2) {
        return (long) i2;
    }

    public final void h(Parcelable parcelable) {
        String next;
        C0381h hVar = this.f4019d;
        if (hVar.x() == 0) {
            C0381h hVar2 = this.f4018c;
            if (hVar2.x() == 0) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean z2 = true;
                    if (it.hasNext()) {
                        next = it.next();
                        if (!next.startsWith("f#") || next.length() <= 2) {
                            z2 = false;
                        }
                        if (z2) {
                            hVar2.v(Long.parseLong(next.substring(2)), this.f4017b.C(bundle, next));
                        } else if (next.startsWith("s#") && next.length() > 2) {
                            long parseLong = Long.parseLong(next.substring(2));
                            C0206z zVar = (C0206z) bundle.getParcelable(next);
                            if (b(parseLong)) {
                                hVar.v(parseLong, zVar);
                            }
                        }
                    } else if (hVar2.x() != 0) {
                        this.f4023i = true;
                        this.f4022h = true;
                        d();
                        Handler handler = new Handler(Looper.getMainLooper());
                        C0016f0 f0Var = new C0016f0(this, 5);
                        this.f4016a.a(new FragmentStateAdapter$4(handler, f0Var));
                        handler.postDelayed(f0Var, 10000);
                        return;
                    } else {
                        return;
                    }
                }
                throw new IllegalArgumentException("Unexpected key in savedState: ".concat(next));
            }
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.f4021f == null) {
            c cVar = new c(this);
            this.f4021f = cVar;
            ViewPager2 a3 = c.a(recyclerView);
            cVar.f4013d = a3;
            a aVar = new a(cVar);
            cVar.f4010a = aVar;
            ((ArrayList) a3.f4029f.f4008b).add(aVar);
            b bVar = new b(cVar);
            cVar.f4011b = bVar;
            registerAdapterDataObserver(bVar);
            FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3 fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3 = new FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3(cVar);
            cVar.f4012c = fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3;
            this.f4016a.a(fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3);
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void onBindViewHolder(o0 o0Var, int i2) {
        e eVar = (e) o0Var;
        long itemId = eVar.getItemId();
        int id = ((FrameLayout) eVar.itemView).getId();
        Long e2 = e(id);
        C0381h hVar = this.f4020e;
        if (!(e2 == null || e2.longValue() == itemId)) {
            g(e2.longValue());
            hVar.w(e2.longValue());
        }
        hVar.v(itemId, Integer.valueOf(id));
        long j2 = (long) i2;
        C0381h hVar2 = this.f4018c;
        if (hVar2.t(j2) < 0) {
            Fragment c3 = c(i2);
            c3.setInitialSavedState((C0206z) this.f4019d.r(j2));
            hVar2.v(j2, c3);
        }
        WeakHashMap weakHashMap = C0144b0.f2916a;
        if (((FrameLayout) eVar.itemView).isAttachedToWindow()) {
            f(eVar);
        }
        d();
    }

    public final o0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        int i3 = e.f4024a;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap weakHashMap = C0144b0.f2916a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new o0(frameLayout);
    }

    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        c cVar = this.f4021f;
        cVar.getClass();
        ViewPager2 a3 = c.a(recyclerView);
        ((ArrayList) a3.f4029f.f4008b).remove(cVar.f4010a);
        b bVar = cVar.f4011b;
        d dVar = cVar.f4015f;
        dVar.unregisterAdapterDataObserver(bVar);
        dVar.f4016a.b(cVar.f4012c);
        cVar.f4013d = null;
        this.f4021f = null;
    }

    public final /* bridge */ /* synthetic */ boolean onFailedToRecycleView(o0 o0Var) {
        e eVar = (e) o0Var;
        return true;
    }

    public final void onViewAttachedToWindow(o0 o0Var) {
        f((e) o0Var);
        d();
    }

    public final void onViewRecycled(o0 o0Var) {
        Long e2 = e(((FrameLayout) ((e) o0Var).itemView).getId());
        if (e2 != null) {
            g(e2.longValue());
            this.f4020e.w(e2.longValue());
        }
    }

    public final void setHasStableIds(boolean z2) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }
}
