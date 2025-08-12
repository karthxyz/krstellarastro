package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

public final class x0 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3763a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public int f3764b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public int f3765c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    public int f3766d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final int f3767e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f3768f;

    public x0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i2) {
        this.f3768f = staggeredGridLayoutManager;
        this.f3767e = i2;
    }

    public final void a() {
        ArrayList arrayList = this.f3763a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        this.f3765c = this.f3768f.f3538c.b(view);
        ((u0) view.getLayoutParams()).getClass();
    }

    public final void b() {
        this.f3763a.clear();
        this.f3764b = Integer.MIN_VALUE;
        this.f3765c = Integer.MIN_VALUE;
        this.f3766d = 0;
    }

    public final int c() {
        boolean z2 = this.f3768f.f3542h;
        ArrayList arrayList = this.f3763a;
        return z2 ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public final int d() {
        boolean z2 = this.f3768f.f3542h;
        ArrayList arrayList = this.f3763a;
        return z2 ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public final int e(int i2, int i3) {
        int i4;
        boolean z2;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f3768f;
        int k2 = staggeredGridLayoutManager.f3538c.k();
        int g = staggeredGridLayoutManager.f3538c.g();
        if (i3 > i2) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        while (i2 != i3) {
            View view = (View) this.f3763a.get(i2);
            int e2 = staggeredGridLayoutManager.f3538c.e(view);
            int b3 = staggeredGridLayoutManager.f3538c.b(view);
            boolean z3 = false;
            if (e2 <= g) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (b3 >= k2) {
                z3 = true;
            }
            if (z2 && z3 && (e2 < k2 || b3 > g)) {
                return staggeredGridLayoutManager.getPosition(view);
            }
            i2 += i4;
        }
        return -1;
    }

    public final int f(int i2) {
        int i3 = this.f3765c;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (this.f3763a.size() == 0) {
            return i2;
        }
        a();
        return this.f3765c;
    }

    public final View g(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f3768f;
        ArrayList arrayList = this.f3763a;
        View view = null;
        if (i3 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f3542h && staggeredGridLayoutManager.getPosition(view2) >= i2) || ((!staggeredGridLayoutManager.f3542h && staggeredGridLayoutManager.getPosition(view2) <= i2) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                View view3 = (View) arrayList.get(i4);
                if ((staggeredGridLayoutManager.f3542h && staggeredGridLayoutManager.getPosition(view3) <= i2) || ((!staggeredGridLayoutManager.f3542h && staggeredGridLayoutManager.getPosition(view3) >= i2) || !view3.hasFocusable())) {
                    break;
                }
                i4++;
                view = view3;
            }
        }
        return view;
    }

    public final int h(int i2) {
        int i3 = this.f3764b;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (this.f3763a.size() == 0) {
            return i2;
        }
        View view = (View) this.f3763a.get(0);
        this.f3764b = this.f3768f.f3538c.e(view);
        ((u0) view.getLayoutParams()).getClass();
        return this.f3764b;
    }
}
