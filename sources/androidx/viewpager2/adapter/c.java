package androidx.viewpager2.adapter;

import C.j;
import android.view.ViewParent;
import androidx.fragment.app.C0182a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.X;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.common.math.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p.C0381h;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public a f4010a;

    /* renamed from: b  reason: collision with root package name */
    public b f4011b;

    /* renamed from: c  reason: collision with root package name */
    public r f4012c;

    /* renamed from: d  reason: collision with root package name */
    public ViewPager2 f4013d;

    /* renamed from: e  reason: collision with root package name */
    public long f4014e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d f4015f;

    public c(d dVar) {
        this.f4015f = dVar;
    }

    public static ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
    }

    public final void b(boolean z2) {
        int currentItem;
        Fragment fragment;
        boolean z3;
        d dVar = this.f4015f;
        if (!dVar.f4017b.K() && this.f4013d.getScrollState() == 0) {
            C0381h hVar = dVar.f4018c;
            if (hVar.x() != 0 && dVar.getItemCount() != 0 && (currentItem = this.f4013d.getCurrentItem()) < dVar.getItemCount()) {
                long j2 = (long) currentItem;
                if ((j2 != this.f4014e || z2) && (fragment = (Fragment) hVar.r(j2)) != null && fragment.isAdded()) {
                    this.f4014e = j2;
                    X x2 = dVar.f4017b;
                    x2.getClass();
                    C0182a aVar = new C0182a(x2);
                    ArrayList arrayList = new ArrayList();
                    Fragment fragment2 = null;
                    for (int i2 = 0; i2 < hVar.x(); i2++) {
                        long u2 = hVar.u(i2);
                        Fragment fragment3 = (Fragment) hVar.y(i2);
                        if (fragment3.isAdded()) {
                            if (u2 != this.f4014e) {
                                aVar.i(fragment3, C0220n.g);
                                j jVar = dVar.g;
                                jVar.getClass();
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it = ((CopyOnWriteArrayList) jVar.f101d).iterator();
                                if (!it.hasNext()) {
                                    arrayList.add(arrayList2);
                                } else {
                                    a.n(it.next());
                                    throw null;
                                }
                            } else {
                                fragment2 = fragment3;
                            }
                            if (u2 == this.f4014e) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            fragment3.setMenuVisibility(z3);
                        }
                    }
                    if (fragment2 != null) {
                        aVar.i(fragment2, C0220n.f3468i);
                        j jVar2 = dVar.g;
                        jVar2.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = ((CopyOnWriteArrayList) jVar2.f101d).iterator();
                        if (!it2.hasNext()) {
                            arrayList.add(arrayList3);
                        } else {
                            a.n(it2.next());
                            throw null;
                        }
                    }
                    if (!aVar.f3297a.isEmpty()) {
                        aVar.f();
                        Collections.reverse(arrayList);
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            dVar.g.getClass();
                            j.r((List) it3.next());
                        }
                    }
                }
            }
        }
    }
}
