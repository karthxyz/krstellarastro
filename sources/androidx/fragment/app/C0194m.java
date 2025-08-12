package androidx.fragment.app;

import A.a;
import T1.g;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0144b0;
import androidx.core.view.C0154g0;
import androidx.core.view.O;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.WeakHashMap;
import p.C0374a;
import p.C0377d;
import p.C0379f;

/* renamed from: androidx.fragment.app.m  reason: case insensitive filesystem */
public final class C0194m {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f3333a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3334b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3335c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public boolean f3336d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3337e = false;

    public C0194m(ViewGroup viewGroup) {
        this.f3333a = viewGroup;
    }

    public static void a(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!C0154g0.b(viewGroup)) {
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt.getVisibility() == 0) {
                        a(childAt, arrayList);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(viewGroup);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    public static void e(C0379f fVar, View view) {
        WeakHashMap weakHashMap = C0144b0.f2916a;
        String k2 = O.k(view);
        if (k2 != null) {
            fVar.put(k2, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    e(fVar, childAt);
                }
            }
        }
    }

    public static C0194m h(ViewGroup viewGroup, g gVar) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0194m) {
            return (C0194m) tag;
        }
        gVar.getClass();
        C0194m mVar = new C0194m(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, mVar);
        return mVar;
    }

    public static C0194m i(ViewGroup viewGroup, X x2) {
        return h(viewGroup, x2.F());
    }

    public static void k(C0379f fVar, Collection collection) {
        Iterator it = ((C0374a) fVar.entrySet()).iterator();
        while (true) {
            C0377d dVar = (C0377d) it;
            if (dVar.hasNext()) {
                dVar.next();
                WeakHashMap weakHashMap = C0144b0.f2916a;
                if (!collection.contains(O.k((View) dVar.getValue()))) {
                    dVar.remove();
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, G.e] */
    public final void b(int i2, int i3, e0 e0Var) {
        synchronized (this.f3334b) {
            try {
                ? obj = new Object();
                t0 f2 = f(e0Var.f3275c);
                if (f2 != null) {
                    f2.c(i2, i3);
                    return;
                }
                t0 t0Var = new t0(i2, i3, e0Var, obj);
                this.f3334b.add(t0Var);
                t0Var.f3362d.add(new s0(this, t0Var, 0));
                t0Var.f3362d.add(new s0(this, t0Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r12v3, types: [p.f, p.k] */
    /* JADX WARNING: type inference failed for: r1v31, types: [p.f, p.k] */
    /* JADX WARNING: type inference failed for: r7v20, types: [p.f, p.k] */
    /* JADX WARNING: type inference failed for: r11v11, types: [java.lang.Object, G.e] */
    /* JADX WARNING: type inference failed for: r5v17, types: [androidx.fragment.app.j, java.lang.Object, androidx.fragment.app.k] */
    /* JADX WARNING: type inference failed for: r5v18, types: [java.lang.Object, G.e] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x04a6  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x04b1  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x04bf  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x04c5  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x06a0  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x0756  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x07f7 A[LOOP:20: B:260:0x07f1->B:262:0x07f7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x0811  */
    /* JADX WARNING: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.util.ArrayList r40, boolean r41) {
        /*
            r39 = this;
            r0 = r39
            r1 = r40
            r2 = r41
            r4 = 2
            r5 = 1
            java.util.Iterator r6 = r40.iterator()
            r8 = 0
            r9 = 0
        L_0x000e:
            boolean r10 = r6.hasNext()
            r11 = 3
            if (r10 == 0) goto L_0x003c
            java.lang.Object r10 = r6.next()
            androidx.fragment.app.t0 r10 = (androidx.fragment.app.t0) r10
            androidx.fragment.app.Fragment r12 = r10.f3361c
            android.view.View r12 = r12.mView
            int r12 = A.a.c(r12)
            int r13 = r10.f3359a
            int r13 = s.f.d(r13)
            if (r13 == 0) goto L_0x0036
            if (r13 == r5) goto L_0x0032
            if (r13 == r4) goto L_0x0036
            if (r13 == r11) goto L_0x0036
            goto L_0x000e
        L_0x0032:
            if (r12 == r4) goto L_0x000e
            r9 = r10
            goto L_0x000e
        L_0x0036:
            if (r12 != r4) goto L_0x000e
            if (r8 != 0) goto L_0x000e
            r8 = r10
            goto L_0x000e
        L_0x003c:
            java.lang.String r6 = "FragmentManager"
            boolean r10 = android.util.Log.isLoggable(r6, r4)
            java.lang.String r12 = " to "
            if (r10 == 0) goto L_0x005d
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r13 = "Executing operations from "
            r10.<init>(r13)
            r10.append(r8)
            r10.append(r12)
            r10.append(r9)
            java.lang.String r10 = r10.toString()
            android.util.Log.v(r6, r10)
        L_0x005d:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r1)
            int r15 = r40.size()
            int r15 = r15 - r5
            java.lang.Object r15 = r1.get(r15)
            androidx.fragment.app.t0 r15 = (androidx.fragment.app.t0) r15
            androidx.fragment.app.Fragment r15 = r15.f3361c
            java.util.Iterator r16 = r40.iterator()
        L_0x007d:
            boolean r17 = r16.hasNext()
            if (r17 == 0) goto L_0x00a4
            java.lang.Object r17 = r16.next()
            r7 = r17
            androidx.fragment.app.t0 r7 = (androidx.fragment.app.t0) r7
            androidx.fragment.app.Fragment r7 = r7.f3361c
            androidx.fragment.app.x r7 = r7.mAnimationInfo
            androidx.fragment.app.x r11 = r15.mAnimationInfo
            int r4 = r11.f3375b
            r7.f3375b = r4
            int r4 = r11.f3376c
            r7.f3376c = r4
            int r4 = r11.f3377d
            r7.f3377d = r4
            int r4 = r11.f3378e
            r7.f3378e = r4
            r4 = 2
            r11 = 3
            goto L_0x007d
        L_0x00a4:
            java.util.Iterator r1 = r40.iterator()
        L_0x00a8:
            boolean r4 = r1.hasNext()
            r7 = 0
            if (r4 == 0) goto L_0x00f6
            java.lang.Object r4 = r1.next()
            androidx.fragment.app.t0 r4 = (androidx.fragment.app.t0) r4
            G.e r11 = new G.e
            r11.<init>()
            r4.d()
            java.util.HashSet r15 = r4.f3363e
            r15.add(r11)
            androidx.fragment.app.j r5 = new androidx.fragment.app.j
            r5.<init>(r4, r11)
            r5.f3316d = r7
            r5.f3315c = r2
            r10.add(r5)
            G.e r5 = new G.e
            r5.<init>()
            r4.d()
            r15.add(r5)
            androidx.fragment.app.l r11 = new androidx.fragment.app.l
            if (r2 == 0) goto L_0x00e1
            if (r4 != r8) goto L_0x00e4
        L_0x00df:
            r7 = 1
            goto L_0x00e4
        L_0x00e1:
            if (r4 != r9) goto L_0x00e4
            goto L_0x00df
        L_0x00e4:
            r11.<init>(r4, r5, r2, r7)
            r13.add(r11)
            androidx.fragment.app.d r5 = new androidx.fragment.app.d
            r5.<init>((androidx.fragment.app.C0194m) r0, (java.util.ArrayList) r14, (androidx.fragment.app.t0) r4)
            java.util.ArrayList r4 = r4.f3362d
            r4.add(r5)
            r5 = 1
            goto L_0x00a8
        L_0x00f6:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Iterator r4 = r13.iterator()
            r5 = 0
        L_0x0100:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L_0x0189
            java.lang.Object r11 = r4.next()
            androidx.fragment.app.l r11 = (androidx.fragment.app.C0193l) r11
            boolean r15 = r11.b()
            if (r15 == 0) goto L_0x0113
            goto L_0x0100
        L_0x0113:
            java.lang.Object r15 = r11.f3324c
            androidx.fragment.app.p0 r3 = r11.c(r15)
            java.lang.Object r7 = r11.f3326e
            r19 = r4
            androidx.fragment.app.p0 r4 = r11.c(r7)
            r26 = r12
            java.lang.String r12 = " returned Transition "
            r27 = r10
            java.lang.String r10 = "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "
            androidx.fragment.app.t0 r11 = r11.f3320a
            if (r3 == 0) goto L_0x0154
            if (r4 == 0) goto L_0x0154
            if (r3 != r4) goto L_0x0132
            goto L_0x0154
        L_0x0132:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r10)
            androidx.fragment.app.Fragment r3 = r11.f3361c
            r2.append(r3)
            r2.append(r12)
            r2.append(r15)
            java.lang.String r3 = " which uses a different Transition  type than its shared element transition "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0154:
            if (r3 == 0) goto L_0x0157
            goto L_0x0158
        L_0x0157:
            r3 = r4
        L_0x0158:
            if (r5 != 0) goto L_0x015c
            r5 = r3
            goto L_0x0180
        L_0x015c:
            if (r3 == 0) goto L_0x0180
            if (r5 != r3) goto L_0x0161
            goto L_0x0180
        L_0x0161:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r10)
            androidx.fragment.app.Fragment r3 = r11.f3361c
            r2.append(r3)
            r2.append(r12)
            r2.append(r15)
            java.lang.String r3 = " which uses a different Transition  type than other Fragments."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0180:
            r4 = r19
            r12 = r26
            r10 = r27
            r7 = 0
            goto L_0x0100
        L_0x0189:
            r27 = r10
            r26 = r12
            android.view.ViewGroup r3 = r0.f3333a
            if (r5 != 0) goto L_0x01b7
            java.util.Iterator r2 = r13.iterator()
        L_0x0195:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x01ac
            java.lang.Object r4 = r2.next()
            androidx.fragment.app.l r4 = (androidx.fragment.app.C0193l) r4
            androidx.fragment.app.t0 r5 = r4.f3320a
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r1.put(r5, r7)
            r4.a()
            goto L_0x0195
        L_0x01ac:
            r7 = r1
            r12 = r6
            r18 = r8
            r35 = r9
            r34 = r14
        L_0x01b4:
            r15 = 0
            goto L_0x0684
        L_0x01b7:
            android.view.View r4 = new android.view.View
            android.content.Context r7 = r3.getContext()
            r4.<init>(r7)
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            p.f r12 = new p.f
            r15 = 0
            r12.<init>(r15)
            java.util.Iterator r15 = r13.iterator()
            r0 = 0
            r28 = 0
            r29 = 0
        L_0x01de:
            boolean r19 = r15.hasNext()
            if (r19 == 0) goto L_0x03d9
            java.lang.Object r19 = r15.next()
            r30 = r15
            r15 = r19
            androidx.fragment.app.l r15 = (androidx.fragment.app.C0193l) r15
            java.lang.Object r15 = r15.f3326e
            if (r15 == 0) goto L_0x03bc
            if (r8 == 0) goto L_0x03bc
            if (r9 == 0) goto L_0x03bc
            java.lang.Object r0 = r5.f(r15)
            java.lang.Object r0 = r5.r(r0)
            androidx.fragment.app.Fragment r15 = r9.f3361c
            r34 = r14
            java.util.ArrayList r14 = r15.getSharedElementSourceNames()
            r31 = r13
            androidx.fragment.app.Fragment r13 = r8.f3361c
            r35 = r1
            java.util.ArrayList r1 = r13.getSharedElementSourceNames()
            r32 = r4
            java.util.ArrayList r4 = r13.getSharedElementTargetNames()
            r36 = r0
            r33 = r7
            r7 = 0
        L_0x021b:
            int r0 = r4.size()
            if (r7 >= r0) goto L_0x023c
            java.lang.Object r0 = r4.get(r7)
            int r0 = r14.indexOf(r0)
            r19 = r4
            r4 = -1
            if (r0 == r4) goto L_0x0237
            java.lang.Object r4 = r1.get(r7)
            java.lang.String r4 = (java.lang.String) r4
            r14.set(r0, r4)
        L_0x0237:
            r0 = 1
            int r7 = r7 + r0
            r4 = r19
            goto L_0x021b
        L_0x023c:
            java.util.ArrayList r0 = r15.getSharedElementTargetNames()
            if (r2 != 0) goto L_0x0249
            r13.getExitTransitionCallback()
            r15.getEnterTransitionCallback()
            goto L_0x024f
        L_0x0249:
            r13.getEnterTransitionCallback()
            r15.getExitTransitionCallback()
        L_0x024f:
            int r1 = r14.size()
            r4 = 0
        L_0x0254:
            if (r4 >= r1) goto L_0x026e
            java.lang.Object r7 = r14.get(r4)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r19 = r0.get(r4)
            r20 = r1
            r1 = r19
            java.lang.String r1 = (java.lang.String) r1
            r12.put(r7, r1)
            r1 = 1
            int r4 = r4 + r1
            r1 = r20
            goto L_0x0254
        L_0x026e:
            r1 = 2
            boolean r4 = android.util.Log.isLoggable(r6, r1)
            if (r4 == 0) goto L_0x02c9
            java.lang.String r1 = ">>> entering view names <<<"
            android.util.Log.v(r6, r1)
            java.util.Iterator r1 = r0.iterator()
        L_0x027e:
            boolean r4 = r1.hasNext()
            java.lang.String r7 = "Name: "
            if (r4 == 0) goto L_0x02a0
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            r19 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            android.util.Log.v(r6, r1)
            r1 = r19
            goto L_0x027e
        L_0x02a0:
            java.lang.String r1 = ">>> exiting view names <<<"
            android.util.Log.v(r6, r1)
            java.util.Iterator r1 = r14.iterator()
        L_0x02a9:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x02c9
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            r19 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            android.util.Log.v(r6, r1)
            r1 = r19
            goto L_0x02a9
        L_0x02c9:
            p.f r1 = new p.f
            r4 = 0
            r1.<init>(r4)
            android.view.View r7 = r13.mView
            e(r1, r7)
            r1.l(r14)
            java.util.Set r7 = r1.keySet()
            r12.l(r7)
            p.f r7 = new p.f
            r7.<init>(r4)
            android.view.View r4 = r15.mView
            e(r7, r4)
            r7.l(r0)
            java.util.Collection r4 = r12.values()
            r7.l(r4)
            androidx.fragment.app.n0 r4 = androidx.fragment.app.i0.f3313a
            int r4 = r12.f5282f
            r16 = 1
            int r4 = r4 + -1
        L_0x02fa:
            if (r4 < 0) goto L_0x0314
            java.lang.Object r19 = r12.i(r4)
            r37 = r6
            r6 = r19
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r7.containsKey(r6)
            if (r6 != 0) goto L_0x030f
            r12.g(r4)
        L_0x030f:
            r6 = -1
            int r4 = r4 + r6
            r6 = r37
            goto L_0x02fa
        L_0x0314:
            r37 = r6
            r6 = -1
            java.util.Set r4 = r12.keySet()
            k(r1, r4)
            java.util.Collection r4 = r12.values()
            k(r7, r4)
            boolean r4 = r12.isEmpty()
            if (r4 == 0) goto L_0x033a
            r10.clear()
            r11.clear()
            r1 = r32
            r4 = r33
            r7 = r35
            r0 = 0
            goto L_0x03c9
        L_0x033a:
            if (r2 == 0) goto L_0x0340
            r13.getEnterTransitionCallback()
            goto L_0x0343
        L_0x0340:
            r15.getEnterTransitionCallback()
        L_0x0343:
            androidx.fragment.app.i r4 = new androidx.fragment.app.i
            r4.<init>(r9, r8, r2, r7)
            androidx.core.view.A.a(r3, r4)
            java.util.Collection r4 = r1.values()
            r10.addAll(r4)
            boolean r4 = r14.isEmpty()
            if (r4 != 0) goto L_0x036d
            r4 = 0
            java.lang.Object r13 = r14.get(r4)
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r1 = r1.get(r13)
            android.view.View r1 = (android.view.View) r1
            r13 = r36
            r5.m(r1, r13)
            r29 = r1
            goto L_0x0370
        L_0x036d:
            r13 = r36
            r4 = 0
        L_0x0370:
            java.util.Collection r1 = r7.values()
            r11.addAll(r1)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x039a
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r7.get(r0)
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L_0x039a
            androidx.fragment.app.d r1 = new androidx.fragment.app.d
            r4 = r33
            r1.<init>((androidx.fragment.app.p0) r5, (android.view.View) r0, (android.graphics.Rect) r4)
            androidx.core.view.A.a(r3, r1)
            r1 = r32
            r28 = 1
            goto L_0x039e
        L_0x039a:
            r4 = r33
            r1 = r32
        L_0x039e:
            r5.p(r13, r1, r10)
            r21 = 0
            r22 = 0
            r19 = r5
            r20 = r13
            r23 = r13
            r24 = r11
            r19.l(r20, r21, r22, r23, r24)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7 = r35
            r7.put(r8, r0)
            r7.put(r9, r0)
            r0 = r13
            goto L_0x03c9
        L_0x03bc:
            r37 = r6
            r31 = r13
            r34 = r14
            r6 = -1
            r38 = r7
            r7 = r1
            r1 = r4
            r4 = r38
        L_0x03c9:
            r15 = r30
            r13 = r31
            r14 = r34
            r6 = r37
            r38 = r4
            r4 = r1
            r1 = r7
            r7 = r38
            goto L_0x01de
        L_0x03d9:
            r37 = r6
            r31 = r13
            r34 = r14
            r38 = r7
            r7 = r1
            r1 = r4
            r4 = r38
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r6 = r31.iterator()
            r13 = 0
            r14 = 0
        L_0x03f0:
            boolean r15 = r6.hasNext()
            if (r15 == 0) goto L_0x04da
            java.lang.Object r15 = r6.next()
            androidx.fragment.app.l r15 = (androidx.fragment.app.C0193l) r15
            boolean r19 = r15.b()
            r41 = r6
            androidx.fragment.app.t0 r6 = r15.f3320a
            r25 = r12
            if (r19 == 0) goto L_0x0415
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r7.put(r6, r12)
            r15.a()
            r6 = r41
            r12 = r25
            goto L_0x03f0
        L_0x0415:
            java.lang.Object r12 = r15.f3324c
            java.lang.Object r12 = r5.f(r12)
            if (r0 == 0) goto L_0x0424
            if (r6 == r8) goto L_0x0421
            if (r6 != r9) goto L_0x0424
        L_0x0421:
            r19 = 1
            goto L_0x0426
        L_0x0424:
            r19 = 0
        L_0x0426:
            if (r12 != 0) goto L_0x043e
            if (r19 != 0) goto L_0x0432
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r7.put(r6, r12)
            r15.a()
        L_0x0432:
            r30 = r0
            r32 = r1
            r35 = r9
            r33 = r10
            r0 = r29
            goto L_0x04ca
        L_0x043e:
            r35 = r9
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r30 = r0
            androidx.fragment.app.Fragment r0 = r6.f3361c
            android.view.View r0 = r0.mView
            a(r0, r9)
            if (r19 == 0) goto L_0x0459
            if (r6 != r8) goto L_0x0456
            r9.removeAll(r10)
            goto L_0x0459
        L_0x0456:
            r9.removeAll(r11)
        L_0x0459:
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L_0x0467
            r5.a(r1, r12)
            r32 = r1
        L_0x0464:
            r33 = r10
            goto L_0x04a1
        L_0x0467:
            r5.b(r12, r9)
            r23 = 0
            r24 = 0
            r19 = r5
            r20 = r12
            r21 = r12
            r22 = r9
            r19.l(r20, r21, r22, r23, r24)
            int r0 = r6.f3359a
            r32 = r1
            r1 = 3
            if (r0 != r1) goto L_0x0464
            r0 = r34
            r0.remove(r6)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r9)
            androidx.fragment.app.Fragment r0 = r6.f3361c
            r33 = r10
            android.view.View r10 = r0.mView
            r1.remove(r10)
            android.view.View r0 = r0.mView
            r5.k(r12, r0, r1)
            androidx.fragment.app.g r0 = new androidx.fragment.app.g
            r1 = 1
            r0.<init>(r9, r1)
            androidx.core.view.A.a(r3, r0)
        L_0x04a1:
            int r0 = r6.f3359a
            r1 = 2
            if (r0 != r1) goto L_0x04b1
            r2.addAll(r9)
            if (r28 == 0) goto L_0x04ae
            r5.n(r12, r4)
        L_0x04ae:
            r0 = r29
            goto L_0x04b6
        L_0x04b1:
            r0 = r29
            r5.m(r0, r12)
        L_0x04b6:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r7.put(r6, r1)
            boolean r1 = r15.f3325d
            if (r1 == 0) goto L_0x04c5
            java.lang.Object r1 = r5.j(r13, r12)
            r13 = r1
            goto L_0x04ca
        L_0x04c5:
            java.lang.Object r1 = r5.j(r14, r12)
            r14 = r1
        L_0x04ca:
            r6 = r41
            r29 = r0
            r12 = r25
            r0 = r30
            r1 = r32
            r10 = r33
            r9 = r35
            goto L_0x03f0
        L_0x04da:
            r1 = r0
            r35 = r9
            r33 = r10
            r25 = r12
            java.lang.Object r0 = r5.i(r13, r14, r1)
            if (r0 != 0) goto L_0x04ed
            r18 = r8
            r12 = r37
            goto L_0x01b4
        L_0x04ed:
            java.util.Iterator r4 = r31.iterator()
        L_0x04f1:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x055d
            java.lang.Object r6 = r4.next()
            androidx.fragment.app.l r6 = (androidx.fragment.app.C0193l) r6
            boolean r9 = r6.b()
            if (r9 == 0) goto L_0x0504
            goto L_0x04f1
        L_0x0504:
            androidx.fragment.app.t0 r9 = r6.f3320a
            r10 = r35
            if (r1 == 0) goto L_0x0510
            if (r9 == r8) goto L_0x050e
            if (r9 != r10) goto L_0x0510
        L_0x050e:
            r12 = 1
            goto L_0x0511
        L_0x0510:
            r12 = 0
        L_0x0511:
            java.lang.Object r13 = r6.f3324c
            if (r13 != 0) goto L_0x051b
            if (r12 == 0) goto L_0x0518
            goto L_0x051b
        L_0x0518:
            r12 = r37
            goto L_0x0558
        L_0x051b:
            java.util.WeakHashMap r12 = androidx.core.view.C0144b0.f2916a
            boolean r12 = r3.isLaidOut()
            if (r12 != 0) goto L_0x0549
            r12 = r37
            r13 = 2
            boolean r14 = android.util.Log.isLoggable(r12, r13)
            if (r14 == 0) goto L_0x0545
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "SpecialEffectsController: Container "
            r13.<init>(r14)
            r13.append(r3)
            java.lang.String r14 = " has not been laid out. Completing operation "
            r13.append(r14)
            r13.append(r9)
            java.lang.String r9 = r13.toString()
            android.util.Log.v(r12, r9)
        L_0x0545:
            r6.a()
            goto L_0x0558
        L_0x0549:
            r12 = r37
            androidx.fragment.app.Fragment r13 = r9.f3361c
            androidx.fragment.app.s0 r13 = new androidx.fragment.app.s0
            r14 = 2
            r13.<init>(r6, r9, r14)
            G.e r6 = r6.f3321b
            r5.o(r0, r6, r13)
        L_0x0558:
            r35 = r10
            r37 = r12
            goto L_0x04f1
        L_0x055d:
            r10 = r35
            r12 = r37
            java.util.WeakHashMap r4 = androidx.core.view.C0144b0.f2916a
            boolean r4 = r3.isLaidOut()
            if (r4 != 0) goto L_0x056f
            r18 = r8
            r35 = r10
            goto L_0x01b4
        L_0x056f:
            r4 = 4
            androidx.fragment.app.i0.a(r4, r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r6 = r11.size()
            r15 = 0
        L_0x057d:
            if (r15 >= r6) goto L_0x0595
            java.lang.Object r9 = r11.get(r15)
            android.view.View r9 = (android.view.View) r9
            java.util.WeakHashMap r13 = androidx.core.view.C0144b0.f2916a
            java.lang.String r13 = androidx.core.view.O.k(r9)
            r4.add(r13)
            r13 = 0
            androidx.core.view.O.v(r9, r13)
            r9 = 1
            int r15 = r15 + r9
            goto L_0x057d
        L_0x0595:
            r9 = 2
            boolean r6 = android.util.Log.isLoggable(r12, r9)
            if (r6 == 0) goto L_0x0603
            java.lang.String r6 = ">>>>> Beginning transition <<<<<"
            android.util.Log.v(r12, r6)
            java.lang.String r6 = ">>>>> SharedElementFirstOutViews <<<<<"
            android.util.Log.v(r12, r6)
            java.util.Iterator r6 = r33.iterator()
        L_0x05aa:
            boolean r9 = r6.hasNext()
            java.lang.String r13 = " Name: "
            java.lang.String r14 = "View: "
            if (r9 == 0) goto L_0x05d4
            java.lang.Object r9 = r6.next()
            android.view.View r9 = (android.view.View) r9
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r14)
            r15.append(r9)
            r15.append(r13)
            java.lang.String r9 = androidx.core.view.O.k(r9)
            r15.append(r9)
            java.lang.String r9 = r15.toString()
            android.util.Log.v(r12, r9)
            goto L_0x05aa
        L_0x05d4:
            java.lang.String r6 = ">>>>> SharedElementLastInViews <<<<<"
            android.util.Log.v(r12, r6)
            java.util.Iterator r6 = r11.iterator()
        L_0x05dd:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x0603
            java.lang.Object r9 = r6.next()
            android.view.View r9 = (android.view.View) r9
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r14)
            r15.append(r9)
            r15.append(r13)
            java.lang.String r9 = androidx.core.view.O.k(r9)
            r15.append(r9)
            java.lang.String r9 = r15.toString()
            android.util.Log.v(r12, r9)
            goto L_0x05dd
        L_0x0603:
            r5.c(r3, r0)
            int r0 = r11.size()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r15 = 0
        L_0x0610:
            if (r15 >= r0) goto L_0x0663
            r9 = r33
            java.lang.Object r13 = r9.get(r15)
            android.view.View r13 = (android.view.View) r13
            java.util.WeakHashMap r14 = androidx.core.view.C0144b0.f2916a
            java.lang.String r14 = androidx.core.view.O.k(r13)
            r6.add(r14)
            if (r14 != 0) goto L_0x062b
            r18 = r8
            r35 = r10
        L_0x0629:
            r8 = 1
            goto L_0x065b
        L_0x062b:
            r35 = r10
            r10 = 0
            androidx.core.view.O.v(r13, r10)
            r13 = r25
            java.lang.Object r18 = r13.get(r14)
            r10 = r18
            java.lang.String r10 = (java.lang.String) r10
            r25 = r13
            r13 = 0
        L_0x063e:
            r18 = r8
            if (r13 >= r0) goto L_0x0629
            java.lang.Object r8 = r4.get(r13)
            boolean r8 = r10.equals(r8)
            if (r8 == 0) goto L_0x0656
            java.lang.Object r8 = r11.get(r13)
            android.view.View r8 = (android.view.View) r8
            androidx.core.view.O.v(r8, r14)
            goto L_0x0629
        L_0x0656:
            r8 = 1
            int r13 = r13 + r8
            r8 = r18
            goto L_0x063e
        L_0x065b:
            int r15 = r15 + r8
            r33 = r9
            r8 = r18
            r10 = r35
            goto L_0x0610
        L_0x0663:
            r18 = r8
            r35 = r10
            r9 = r33
            androidx.fragment.app.o0 r8 = new androidx.fragment.app.o0
            r19 = r8
            r20 = r0
            r21 = r11
            r22 = r4
            r23 = r9
            r24 = r6
            r19.<init>(r20, r21, r22, r23, r24)
            androidx.core.view.A.a(r3, r8)
            r15 = 0
            androidx.fragment.app.i0.a(r15, r2)
            r5.q(r1, r9, r11)
        L_0x0684:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = r7.containsValue(r0)
            android.content.Context r1 = r3.getContext()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r4 = r27.iterator()
            r5 = r15
        L_0x0698:
            boolean r6 = r4.hasNext()
            java.lang.String r8 = " has started."
            if (r6 == 0) goto L_0x074a
            java.lang.Object r6 = r4.next()
            androidx.fragment.app.j r6 = (androidx.fragment.app.C0191j) r6
            boolean r9 = r6.b()
            if (r9 == 0) goto L_0x06b0
        L_0x06ac:
            r6.a()
            goto L_0x0698
        L_0x06b0:
            androidx.fragment.app.f r9 = r6.c(r1)
            if (r9 != 0) goto L_0x06b7
            goto L_0x06ac
        L_0x06b7:
            java.lang.Cloneable r9 = r9.f3278c
            android.animation.Animator r9 = (android.animation.Animator) r9
            if (r9 != 0) goto L_0x06c1
            r2.add(r6)
            goto L_0x0698
        L_0x06c1:
            androidx.fragment.app.t0 r10 = r6.f3320a
            androidx.fragment.app.Fragment r11 = r10.f3361c
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            java.lang.Object r14 = r7.get(r10)
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L_0x06f2
            r13 = 2
            boolean r8 = android.util.Log.isLoggable(r12, r13)
            if (r8 == 0) goto L_0x06ee
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Ignoring Animator set on "
            r8.<init>(r9)
            r8.append(r11)
            java.lang.String r9 = " as this Fragment was involved in a Transition."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            android.util.Log.v(r12, r8)
        L_0x06ee:
            r6.a()
            goto L_0x0698
        L_0x06f2:
            int r5 = r10.f3359a
            r13 = 3
            if (r5 != r13) goto L_0x06fa
            r31 = 1
            goto L_0x06fc
        L_0x06fa:
            r31 = r15
        L_0x06fc:
            r14 = r34
            if (r31 == 0) goto L_0x0703
            r14.remove(r10)
        L_0x0703:
            android.view.View r5 = r11.mView
            r3.startViewTransition(r5)
            androidx.fragment.app.e r11 = new androidx.fragment.app.e
            r28 = r11
            r29 = r3
            r30 = r5
            r32 = r10
            r33 = r6
            r28.<init>(r29, r30, r31, r32, r33)
            r9.addListener(r11)
            r9.setTarget(r5)
            r9.start()
            r5 = 2
            boolean r11 = android.util.Log.isLoggable(r12, r5)
            if (r11 == 0) goto L_0x073b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r11 = "Animator from operation "
            r5.<init>(r11)
            r5.append(r10)
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r12, r5)
        L_0x073b:
            androidx.fragment.app.f r5 = new androidx.fragment.app.f
            r5.<init>(r9, r10)
            G.e r6 = r6.f3321b
            r6.b(r5)
            r34 = r14
            r5 = 1
            goto L_0x0698
        L_0x074a:
            r14 = r34
            java.util.Iterator r2 = r2.iterator()
        L_0x0750:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x07ed
            java.lang.Object r4 = r2.next()
            androidx.fragment.app.j r4 = (androidx.fragment.app.C0191j) r4
            androidx.fragment.app.t0 r6 = r4.f3320a
            androidx.fragment.app.Fragment r7 = r6.f3361c
            java.lang.String r9 = "Ignoring Animation set on "
            if (r0 == 0) goto L_0x0783
            r10 = 2
            boolean r6 = android.util.Log.isLoggable(r12, r10)
            if (r6 == 0) goto L_0x077f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r9)
            r6.append(r7)
            java.lang.String r7 = " as Animations cannot run alongside Transitions."
        L_0x0775:
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.v(r12, r6)
        L_0x077f:
            r4.a()
            goto L_0x0750
        L_0x0783:
            if (r5 == 0) goto L_0x0797
            r10 = 2
            boolean r6 = android.util.Log.isLoggable(r12, r10)
            if (r6 == 0) goto L_0x077f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r9)
            r6.append(r7)
            java.lang.String r7 = " as Animations cannot run alongside Animators."
            goto L_0x0775
        L_0x0797:
            android.view.View r7 = r7.mView
            androidx.fragment.app.f r9 = r4.c(r1)
            r9.getClass()
            java.lang.Object r9 = r9.f3279d
            android.view.animation.Animation r9 = (android.view.animation.Animation) r9
            r9.getClass()
            int r10 = r6.f3359a
            r11 = 1
            if (r10 == r11) goto L_0x07b3
            r7.startAnimation(r9)
            r4.a()
            goto L_0x07e1
        L_0x07b3:
            r3.startViewTransition(r7)
            androidx.fragment.app.F r10 = new androidx.fragment.app.F
            r10.<init>(r9, r3, r7)
            androidx.fragment.app.h r9 = new androidx.fragment.app.h
            r9.<init>(r7, r3, r4, r6)
            r10.setAnimationListener(r9)
            r7.startAnimation(r10)
            r9 = 2
            boolean r10 = android.util.Log.isLoggable(r12, r9)
            if (r10 == 0) goto L_0x07e1
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Animation from operation "
            r9.<init>(r10)
            r9.append(r6)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            android.util.Log.v(r12, r9)
        L_0x07e1:
            androidx.fragment.app.f0 r9 = new androidx.fragment.app.f0
            r9.<init>(r7, r3, r4, r6)
            G.e r4 = r4.f3321b
            r4.b(r9)
            goto L_0x0750
        L_0x07ed:
            java.util.Iterator r0 = r14.iterator()
        L_0x07f1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0807
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.t0 r1 = (androidx.fragment.app.t0) r1
            androidx.fragment.app.Fragment r2 = r1.f3361c
            android.view.View r2 = r2.mView
            int r1 = r1.f3359a
            A.a.a(r1, r2)
            goto L_0x07f1
        L_0x0807:
            r14.clear()
            r0 = 2
            boolean r0 = android.util.Log.isLoggable(r12, r0)
            if (r0 == 0) goto L_0x082e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Completed executing operations from "
            r0.<init>(r1)
            r7 = r18
            r0.append(r7)
            r1 = r26
            r0.append(r1)
            r7 = r35
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r12, r0)
        L_0x082e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0194m.c(java.util.ArrayList, boolean):void");
    }

    public final void d() {
        if (!this.f3337e) {
            ViewGroup viewGroup = this.f3333a;
            WeakHashMap weakHashMap = C0144b0.f2916a;
            if (!viewGroup.isAttachedToWindow()) {
                g();
                this.f3336d = false;
                return;
            }
            synchronized (this.f3334b) {
                try {
                    if (!this.f3334b.isEmpty()) {
                        ArrayList arrayList = new ArrayList(this.f3335c);
                        this.f3335c.clear();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            t0 t0Var = (t0) it.next();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + t0Var);
                            }
                            t0Var.a();
                            if (!t0Var.g) {
                                this.f3335c.add(t0Var);
                            }
                        }
                        l();
                        ArrayList arrayList2 = new ArrayList(this.f3334b);
                        this.f3334b.clear();
                        this.f3335c.addAll(arrayList2);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((t0) it2.next()).d();
                        }
                        c(arrayList2, this.f3336d);
                        this.f3336d = false;
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final t0 f(Fragment fragment) {
        Iterator it = this.f3334b.iterator();
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            if (t0Var.f3361c.equals(fragment) && !t0Var.f3364f) {
                return t0Var;
            }
        }
        return null;
    }

    public final void g() {
        String str;
        String str2;
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f3333a;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f3334b) {
            try {
                l();
                Iterator it = this.f3334b.iterator();
                while (it.hasNext()) {
                    ((t0) it.next()).d();
                }
                Iterator it2 = new ArrayList(this.f3335c).iterator();
                while (it2.hasNext()) {
                    t0 t0Var = (t0) it2.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f3333a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(t0Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    t0Var.a();
                }
                Iterator it3 = new ArrayList(this.f3334b).iterator();
                while (it3.hasNext()) {
                    t0 t0Var2 = (t0) it3.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f3333a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(t0Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    t0Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.f3334b) {
            try {
                l();
                this.f3337e = false;
                int size = this.f3334b.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    t0 t0Var = (t0) this.f3334b.get(size);
                    int c3 = a.c(t0Var.f3361c.mView);
                    if (t0Var.f3359a == 2 && c3 != 2) {
                        this.f3337e = t0Var.f3361c.isPostponed();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        Iterator it = this.f3334b.iterator();
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            if (t0Var.f3360b == 2) {
                t0Var.c(a.b(t0Var.f3361c.requireView().getVisibility()), 1);
            }
        }
    }
}
