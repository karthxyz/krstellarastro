package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.C0144b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

public final class E implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3510c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3511d;

    public /* synthetic */ E(RecyclerView recyclerView, int i2) {
        this.f3510c = i2;
        this.f3511d = recyclerView;
    }

    public final void run() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        long j2;
        RecyclerView recyclerView3 = this.f3511d;
        switch (this.f3510c) {
            case 0:
                RecyclerView recyclerView4 = recyclerView3;
                if (recyclerView4.mFirstLayoutComplete && !recyclerView4.isLayoutRequested()) {
                    if (!recyclerView4.mIsAttached) {
                        recyclerView4.requestLayout();
                        return;
                    } else if (recyclerView4.mLayoutSuppressed) {
                        recyclerView4.mLayoutWasDefered = true;
                        return;
                    } else {
                        recyclerView4.consumePendingUpdateOperations();
                        return;
                    }
                } else {
                    return;
                }
            default:
                P p2 = recyclerView3.mItemAnimator;
                if (p2 != null) {
                    C0246k kVar = (C0246k) p2;
                    ArrayList arrayList = kVar.f3634h;
                    boolean z2 = !arrayList.isEmpty();
                    ArrayList arrayList2 = kVar.f3636j;
                    boolean z3 = !arrayList2.isEmpty();
                    ArrayList arrayList3 = kVar.f3637k;
                    boolean z4 = !arrayList3.isEmpty();
                    ArrayList arrayList4 = kVar.f3635i;
                    boolean z5 = !arrayList4.isEmpty();
                    if (z2 || z3 || z5 || z4) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            recyclerView2 = recyclerView3;
                            long j3 = kVar.f3531d;
                            if (hasNext) {
                                o0 o0Var = (o0) it.next();
                                View view = o0Var.itemView;
                                ViewPropertyAnimator animate = view.animate();
                                kVar.f3642q.add(o0Var);
                                animate.setDuration(j3).alpha(0.0f).setListener(new C0241f(kVar, o0Var, animate, view)).start();
                                recyclerView3 = recyclerView2;
                            } else {
                                arrayList.clear();
                                if (z3) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    kVar.f3639m.add(arrayList5);
                                    arrayList2.clear();
                                    C0240e eVar = new C0240e(kVar, arrayList5, 0);
                                    if (z2) {
                                        View view2 = ((C0245j) arrayList5.get(0)).f3628a.itemView;
                                        WeakHashMap weakHashMap = C0144b0.f2916a;
                                        view2.postOnAnimationDelayed(eVar, j3);
                                    } else {
                                        eVar.run();
                                    }
                                }
                                if (z4) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    kVar.n.add(arrayList6);
                                    arrayList3.clear();
                                    C0240e eVar2 = new C0240e(kVar, arrayList6, 1);
                                    if (z2) {
                                        View view3 = ((C0244i) arrayList6.get(0)).f3622a.itemView;
                                        WeakHashMap weakHashMap2 = C0144b0.f2916a;
                                        view3.postOnAnimationDelayed(eVar2, j3);
                                    } else {
                                        eVar2.run();
                                    }
                                }
                                if (z5) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    kVar.f3638l.add(arrayList7);
                                    arrayList4.clear();
                                    C0240e eVar3 = new C0240e(kVar, arrayList7, 2);
                                    if (z2 || z3 || z4) {
                                        long j4 = 0;
                                        if (!z2) {
                                            j3 = 0;
                                        }
                                        if (z3) {
                                            j2 = kVar.f3532e;
                                        } else {
                                            j2 = 0;
                                        }
                                        if (z4) {
                                            j4 = kVar.f3533f;
                                        }
                                        long max = Math.max(j2, j4) + j3;
                                        View view4 = ((o0) arrayList7.get(0)).itemView;
                                        WeakHashMap weakHashMap3 = C0144b0.f2916a;
                                        view4.postOnAnimationDelayed(eVar3, max);
                                    } else {
                                        eVar3.run();
                                    }
                                }
                            }
                        }
                    } else {
                        recyclerView2 = recyclerView3;
                    }
                    recyclerView = recyclerView2;
                } else {
                    recyclerView = recyclerView3;
                }
                recyclerView.mPostedAnimatorRunner = false;
                return;
        }
    }
}
