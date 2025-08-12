package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import com.google.common.math.a;
import java.util.ArrayList;

/* renamed from: androidx.recyclerview.widget.k  reason: case insensitive filesystem */
public final class C0246k extends P {

    /* renamed from: s  reason: collision with root package name */
    public static TimeInterpolator f3633s;
    public boolean g;

    /* renamed from: h  reason: collision with root package name */
    public ArrayList f3634h;

    /* renamed from: i  reason: collision with root package name */
    public ArrayList f3635i;

    /* renamed from: j  reason: collision with root package name */
    public ArrayList f3636j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f3637k;

    /* renamed from: l  reason: collision with root package name */
    public ArrayList f3638l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f3639m;
    public ArrayList n;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f3640o;

    /* renamed from: p  reason: collision with root package name */
    public ArrayList f3641p;

    /* renamed from: q  reason: collision with root package name */
    public ArrayList f3642q;

    /* renamed from: r  reason: collision with root package name */
    public ArrayList f3643r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((o0) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    /* JADX WARNING: type inference failed for: r12v8, types: [androidx.recyclerview.widget.i, java.lang.Object] */
    public final boolean a(o0 o0Var, o0 o0Var2, O o2, O o3) {
        int i2;
        int i3;
        int i4 = o2.f3526a;
        int i5 = o2.f3527b;
        if (o0Var2.shouldIgnore()) {
            int i6 = o2.f3526a;
            i2 = o2.f3527b;
            i3 = i6;
        } else {
            i3 = o3.f3526a;
            i2 = o3.f3527b;
        }
        if (o0Var == o0Var2) {
            return g(o0Var, i4, i5, i3, i2);
        }
        float translationX = o0Var.itemView.getTranslationX();
        float translationY = o0Var.itemView.getTranslationY();
        float alpha = o0Var.itemView.getAlpha();
        l(o0Var);
        o0Var.itemView.setTranslationX(translationX);
        o0Var.itemView.setTranslationY(translationY);
        o0Var.itemView.setAlpha(alpha);
        l(o0Var2);
        o0Var2.itemView.setTranslationX((float) (-((int) (((float) (i3 - i4)) - translationX))));
        o0Var2.itemView.setTranslationY((float) (-((int) (((float) (i2 - i5)) - translationY))));
        o0Var2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.f3637k;
        ? obj = new Object();
        obj.f3622a = o0Var;
        obj.f3623b = o0Var2;
        obj.f3624c = i4;
        obj.f3625d = i5;
        obj.f3626e = i3;
        obj.f3627f = i2;
        arrayList.add(obj);
        return true;
    }

    public final void d(o0 o0Var) {
        View view = o0Var.itemView;
        view.animate().cancel();
        ArrayList arrayList = this.f3636j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((C0245j) arrayList.get(size)).f3628a == o0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(o0Var);
                arrayList.remove(size);
            }
        }
        j(this.f3637k, o0Var);
        if (this.f3634h.remove(o0Var)) {
            view.setAlpha(1.0f);
            c(o0Var);
        }
        if (this.f3635i.remove(o0Var)) {
            view.setAlpha(1.0f);
            c(o0Var);
        }
        ArrayList arrayList2 = this.n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, o0Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f3639m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((C0245j) arrayList5.get(size4)).f3628a == o0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(o0Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.f3638l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(o0Var)) {
                view.setAlpha(1.0f);
                c(o0Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f3642q.remove(o0Var);
        this.f3640o.remove(o0Var);
        this.f3643r.remove(o0Var);
        this.f3641p.remove(o0Var);
        i();
    }

    public final void e() {
        ArrayList arrayList = this.f3636j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0245j jVar = (C0245j) arrayList.get(size);
            View view = jVar.f3628a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(jVar.f3628a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f3634h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((o0) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f3635i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            o0 o0Var = (o0) arrayList3.get(size3);
            o0Var.itemView.setAlpha(1.0f);
            c(o0Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f3637k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0244i iVar = (C0244i) arrayList4.get(size4);
            o0 o0Var2 = iVar.f3622a;
            if (o0Var2 != null) {
                k(iVar, o0Var2);
            }
            o0 o0Var3 = iVar.f3623b;
            if (o0Var3 != null) {
                k(iVar, o0Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.f3639m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C0245j jVar2 = (C0245j) arrayList6.get(size6);
                    View view2 = jVar2.f3628a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(jVar2.f3628a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f3638l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    o0 o0Var4 = (o0) arrayList8.get(size8);
                    o0Var4.itemView.setAlpha(1.0f);
                    c(o0Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0244i iVar2 = (C0244i) arrayList10.get(size10);
                    o0 o0Var5 = iVar2.f3622a;
                    if (o0Var5 != null) {
                        k(iVar2, o0Var5);
                    }
                    o0 o0Var6 = iVar2.f3623b;
                    if (o0Var6 != null) {
                        k(iVar2, o0Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.f3642q);
            h(this.f3641p);
            h(this.f3640o);
            h(this.f3643r);
            ArrayList arrayList11 = this.f3529b;
            if (arrayList11.size() <= 0) {
                arrayList11.clear();
            } else {
                a.n(arrayList11.get(0));
                throw null;
            }
        }
    }

    public final boolean f() {
        return !this.f3635i.isEmpty() || !this.f3637k.isEmpty() || !this.f3636j.isEmpty() || !this.f3634h.isEmpty() || !this.f3641p.isEmpty() || !this.f3642q.isEmpty() || !this.f3640o.isEmpty() || !this.f3643r.isEmpty() || !this.f3639m.isEmpty() || !this.f3638l.isEmpty() || !this.n.isEmpty();
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [androidx.recyclerview.widget.j, java.lang.Object] */
    public final boolean g(o0 o0Var, int i2, int i3, int i4, int i5) {
        View view = o0Var.itemView;
        int translationX = i2 + ((int) view.getTranslationX());
        int translationY = i3 + ((int) o0Var.itemView.getTranslationY());
        l(o0Var);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            c(o0Var);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX((float) (-i6));
        }
        if (i7 != 0) {
            view.setTranslationY((float) (-i7));
        }
        ArrayList arrayList = this.f3636j;
        ? obj = new Object();
        obj.f3628a = o0Var;
        obj.f3629b = translationX;
        obj.f3630c = translationY;
        obj.f3631d = i4;
        obj.f3632e = i5;
        arrayList.add(obj);
        return true;
    }

    public final void i() {
        if (!f()) {
            ArrayList arrayList = this.f3529b;
            if (arrayList.size() <= 0) {
                arrayList.clear();
            } else {
                a.n(arrayList.get(0));
                throw null;
            }
        }
    }

    public final void j(ArrayList arrayList, o0 o0Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0244i iVar = (C0244i) arrayList.get(size);
            if (k(iVar, o0Var) && iVar.f3622a == null && iVar.f3623b == null) {
                arrayList.remove(iVar);
            }
        }
    }

    public final boolean k(C0244i iVar, o0 o0Var) {
        if (iVar.f3623b == o0Var) {
            iVar.f3623b = null;
        } else if (iVar.f3622a != o0Var) {
            return false;
        } else {
            iVar.f3622a = null;
        }
        o0Var.itemView.setAlpha(1.0f);
        o0Var.itemView.setTranslationX(0.0f);
        o0Var.itemView.setTranslationY(0.0f);
        c(o0Var);
        return true;
    }

    public final void l(o0 o0Var) {
        if (f3633s == null) {
            f3633s = new ValueAnimator().getInterpolator();
        }
        o0Var.itemView.animate().setInterpolator(f3633s);
        d(o0Var);
    }
}
