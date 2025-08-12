package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.recyclerview.widget.e  reason: case insensitive filesystem */
public final class C0240e implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3595c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3596d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0246k f3597f;

    public /* synthetic */ C0240e(C0246k kVar, ArrayList arrayList, int i2) {
        this.f3595c = i2;
        this.f3597f = kVar;
        this.f3596d = arrayList;
    }

    public final void run() {
        View view;
        View view2;
        Iterator it;
        switch (this.f3595c) {
            case 0:
                ArrayList arrayList = this.f3596d;
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    C0246k kVar = this.f3597f;
                    if (hasNext) {
                        C0245j jVar = (C0245j) it2.next();
                        o0 o0Var = jVar.f3628a;
                        kVar.getClass();
                        View view3 = o0Var.itemView;
                        int i2 = jVar.f3631d - jVar.f3629b;
                        int i3 = jVar.f3632e - jVar.f3630c;
                        if (i2 != 0) {
                            view3.animate().translationX(0.0f);
                        }
                        if (i3 != 0) {
                            view3.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator animate = view3.animate();
                        kVar.f3641p.add(o0Var);
                        animate.setDuration(kVar.f3532e).setListener(new C0242g(kVar, o0Var, i2, view3, i3, animate)).start();
                    } else {
                        arrayList.clear();
                        kVar.f3639m.remove(arrayList);
                        return;
                    }
                }
            case 1:
                ArrayList arrayList2 = this.f3596d;
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    boolean hasNext2 = it3.hasNext();
                    C0246k kVar2 = this.f3597f;
                    if (hasNext2) {
                        C0244i iVar = (C0244i) it3.next();
                        kVar2.getClass();
                        o0 o0Var2 = iVar.f3622a;
                        if (o0Var2 == null) {
                            view = null;
                        } else {
                            view = o0Var2.itemView;
                        }
                        o0 o0Var3 = iVar.f3623b;
                        if (o0Var3 != null) {
                            view2 = o0Var3.itemView;
                        } else {
                            view2 = null;
                        }
                        ArrayList arrayList3 = kVar2.f3643r;
                        long j2 = kVar2.f3533f;
                        if (view != null) {
                            ViewPropertyAnimator duration = view.animate().setDuration(j2);
                            arrayList3.add(iVar.f3622a);
                            duration.translationX((float) (iVar.f3626e - iVar.f3624c));
                            duration.translationY((float) (iVar.f3627f - iVar.f3625d));
                            C0243h hVar = r4;
                            it = it3;
                            C0243h hVar2 = new C0243h(kVar2, iVar, duration, view, 0);
                            duration.alpha(0.0f).setListener(hVar).start();
                        } else {
                            it = it3;
                        }
                        if (view2 != null) {
                            ViewPropertyAnimator animate2 = view2.animate();
                            arrayList3.add(iVar.f3623b);
                            animate2.translationX(0.0f).translationY(0.0f).setDuration(j2).alpha(1.0f).setListener(new C0243h(kVar2, iVar, animate2, view2, 1)).start();
                        }
                        it3 = it;
                    } else {
                        arrayList2.clear();
                        kVar2.n.remove(arrayList2);
                        return;
                    }
                }
            default:
                ArrayList arrayList4 = this.f3596d;
                Iterator it4 = arrayList4.iterator();
                while (true) {
                    boolean hasNext3 = it4.hasNext();
                    C0246k kVar3 = this.f3597f;
                    if (hasNext3) {
                        o0 o0Var4 = (o0) it4.next();
                        kVar3.getClass();
                        View view4 = o0Var4.itemView;
                        ViewPropertyAnimator animate3 = view4.animate();
                        kVar3.f3640o.add(o0Var4);
                        animate3.alpha(1.0f).setDuration(kVar3.f3530c).setListener(new C0241f(kVar3, o0Var4, view4, animate3)).start();
                    } else {
                        arrayList4.clear();
                        kVar3.f3638l.remove(arrayList4);
                        return;
                    }
                }
        }
    }
}
