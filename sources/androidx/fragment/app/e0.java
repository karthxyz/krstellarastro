package androidx.fragment.app;

import A.a;
import X.b;
import X.c;
import X.d;
import X.h;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.C0144b0;
import androidx.core.view.M;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.Z;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0187f f3273a;

    /* renamed from: b  reason: collision with root package name */
    public final f0 f3274b;

    /* renamed from: c  reason: collision with root package name */
    public final Fragment f3275c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3276d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f3277e = -1;

    public e0(C0187f fVar, f0 f0Var, Fragment fragment) {
        this.f3273a = fVar;
        this.f3274b = f0Var;
        this.f3275c = fragment;
    }

    public final void a() {
        View view;
        View view2;
        f0 f0Var = this.f3274b;
        f0Var.getClass();
        Fragment fragment = this.f3275c;
        ViewGroup viewGroup = fragment.mContainer;
        int i2 = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) f0Var.f3280c;
            int indexOf = arrayList.indexOf(fragment);
            int i3 = indexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        Fragment fragment2 = (Fragment) arrayList.get(indexOf);
                        if (fragment2.mContainer == viewGroup && (view = fragment2.mView) != null) {
                            i2 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment3 = (Fragment) arrayList.get(i3);
                    if (fragment3.mContainer == viewGroup && (view2 = fragment3.mView) != null) {
                        i2 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        fragment.mContainer.addView(fragment.mView, i2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: androidx.fragment.app.e0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r7 = this;
            r0 = 3
            java.lang.String r1 = "FragmentManager"
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            androidx.fragment.app.Fragment r2 = r7.f3275c
            if (r0 == 0) goto L_0x001c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "moveto ATTACHED: "
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r1, r0)
        L_0x001c:
            androidx.fragment.app.Fragment r0 = r2.mTarget
            r1 = 0
            java.lang.String r3 = " that does not belong to this FragmentManager!"
            java.lang.String r4 = " declared target fragment "
            java.lang.String r5 = "Fragment "
            androidx.fragment.app.f0 r6 = r7.f3274b
            if (r0 == 0) goto L_0x005e
            java.lang.String r0 = r0.mWho
            java.lang.Object r6 = r6.f3281d
            java.util.HashMap r6 = (java.util.HashMap) r6
            java.lang.Object r0 = r6.get(r0)
            androidx.fragment.app.e0 r0 = (androidx.fragment.app.e0) r0
            if (r0 == 0) goto L_0x0041
            androidx.fragment.app.Fragment r3 = r2.mTarget
            java.lang.String r3 = r3.mWho
            r2.mTargetWho = r3
            r2.mTarget = r1
            r1 = r0
            goto L_0x0087
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            r1.append(r2)
            r1.append(r4)
            androidx.fragment.app.Fragment r2 = r2.mTarget
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x005e:
            java.lang.String r0 = r2.mTargetWho
            if (r0 == 0) goto L_0x0087
            java.lang.Object r1 = r6.f3281d
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r0)
            r1 = r0
            androidx.fragment.app.e0 r1 = (androidx.fragment.app.e0) r1
            if (r1 == 0) goto L_0x0070
            goto L_0x0087
        L_0x0070:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = r2.mTargetWho
            java.lang.String r1 = com.google.common.math.a.j(r1, r2, r3)
            r0.<init>(r1)
            throw r0
        L_0x0087:
            if (r1 == 0) goto L_0x008c
            r1.j()
        L_0x008c:
            androidx.fragment.app.X r0 = r2.mFragmentManager
            androidx.fragment.app.I r1 = r0.f3215u
            r2.mHost = r1
            androidx.fragment.app.Fragment r0 = r0.f3217w
            r2.mParentFragment = r0
            androidx.fragment.app.f r0 = r7.f3273a
            r1 = 0
            r0.h(r1)
            r2.performAttach()
            r0.c(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.e0.b():void");
    }

    public final int c() {
        t0 t0Var;
        Fragment fragment = this.f3275c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i2 = this.f3277e;
        int ordinal = fragment.mMaxState.ordinal();
        int i3 = 0;
        if (ordinal == 1) {
            i2 = Math.min(i2, 0);
        } else if (ordinal == 2) {
            i2 = Math.min(i2, 1);
        } else if (ordinal == 3) {
            i2 = Math.min(i2, 5);
        } else if (ordinal != 4) {
            i2 = Math.min(i2, -1);
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                i2 = Math.max(this.f3277e, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    i2 = Math.min(i2, 2);
                }
            } else {
                i2 = this.f3277e < 4 ? Math.min(i2, fragment.mState) : Math.min(i2, 1);
            }
        }
        if (!fragment.mAdded) {
            i2 = Math.min(i2, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            C0194m i4 = C0194m.i(viewGroup, fragment.getParentFragmentManager());
            i4.getClass();
            t0 f2 = i4.f(fragment);
            if (f2 != null) {
                i3 = f2.f3360b;
            }
            Iterator it = i4.f3335c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t0Var = null;
                    break;
                }
                t0Var = (t0) it.next();
                if (t0Var.f3361c.equals(fragment) && !t0Var.f3364f) {
                    break;
                }
            }
            if (t0Var != null && (i3 == 0 || i3 == 1)) {
                i3 = t0Var.f3360b;
            }
        }
        if (i3 == 2) {
            i2 = Math.min(i2, 6);
        } else if (i3 == 3) {
            i2 = Math.max(i2, 3);
        } else if (fragment.mRemoving) {
            if (fragment.isInBackStack()) {
                i2 = Math.min(i2, 1);
            } else {
                i2 = Math.min(i2, -1);
            }
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            i2 = Math.min(i2, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i2 + " for " + fragment);
        }
        return i2;
    }

    public final void d() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f3275c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        if (!fragment.mIsCreated) {
            C0187f fVar = this.f3273a;
            fVar.i(false);
            fragment.performCreate(fragment.mSavedFragmentState);
            fVar.d(false);
            return;
        }
        fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
        fragment.mState = 1;
    }

    public final void e() {
        String str;
        Fragment fragment = this.f3275c;
        if (!fragment.mFromLayout) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            LayoutInflater performGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
            ViewGroup viewGroup = fragment.mContainer;
            if (viewGroup == null) {
                int i2 = fragment.mContainerId;
                if (i2 == 0) {
                    viewGroup = null;
                } else if (i2 != -1) {
                    viewGroup = (ViewGroup) fragment.mFragmentManager.f3216v.b(i2);
                    if (viewGroup == null) {
                        if (!fragment.mRestored) {
                            try {
                                str = fragment.getResources().getResourceName(fragment.mContainerId);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + str + ") for fragment " + fragment);
                        }
                    } else if (!(viewGroup instanceof FragmentContainerView)) {
                        c cVar = d.f1856a;
                        d.b(new h(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        d.a(fragment).getClass();
                        b bVar = b.f1853j;
                        if (bVar instanceof Void) {
                            Void voidR = (Void) bVar;
                        }
                    }
                } else {
                    throw new IllegalArgumentException(a.q("Cannot create fragment ", fragment, " for a container view with no id"));
                }
            }
            fragment.mContainer = viewGroup;
            fragment.performCreateView(performGetLayoutInflater, viewGroup, fragment.mSavedFragmentState);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (viewGroup != null) {
                    a();
                }
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                View view2 = fragment.mView;
                WeakHashMap weakHashMap = C0144b0.f2916a;
                if (view2.isAttachedToWindow()) {
                    M.c(fragment.mView);
                } else {
                    View view3 = fragment.mView;
                    view3.addOnAttachStateChangeListener(new d0(view3));
                }
                fragment.performViewCreated();
                this.f3273a.n(fragment, fragment.mView, false);
                int visibility = fragment.mView.getVisibility();
                fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
                if (fragment.mContainer != null && visibility == 0) {
                    View findFocus = fragment.mView.findFocus();
                    if (findFocus != null) {
                        fragment.setFocusedView(findFocus);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + fragment);
                        }
                    }
                    fragment.mView.setAlpha(0.0f);
                }
            }
            fragment.mState = 2;
        }
    }

    public final void f() {
        boolean z2;
        Fragment c3;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f3275c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean z3 = true;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        f0 f0Var = this.f3274b;
        if (z2 && !fragment.mBeingSaved) {
            c0 c0Var = (c0) ((HashMap) f0Var.f3282f).remove(fragment.mWho);
        }
        if (!z2) {
            a0 a0Var = (a0) f0Var.g;
            if (a0Var.f3232d.containsKey(fragment.mWho) && a0Var.g && !a0Var.f3235h) {
                String str = fragment.mTargetWho;
                if (!(str == null || (c3 = f0Var.c(str)) == null || !c3.mRetainInstance)) {
                    fragment.mTarget = c3;
                }
                fragment.mState = 0;
                return;
            }
        }
        I i2 = fragment.mHost;
        if (i2 instanceof Z) {
            z3 = ((a0) f0Var.g).f3235h;
        } else {
            Context context = i2.f3159d;
            if (context instanceof Activity) {
                z3 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if ((z2 && !fragment.mBeingSaved) || z3) {
            ((a0) f0Var.g).d(fragment);
        }
        fragment.performDestroy();
        this.f3273a.e(false);
        Iterator it = f0Var.e().iterator();
        while (it.hasNext()) {
            e0 e0Var = (e0) it.next();
            if (e0Var != null) {
                String str2 = fragment.mWho;
                Fragment fragment2 = e0Var.f3275c;
                if (str2.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str3 = fragment.mTargetWho;
        if (str3 != null) {
            fragment.mTarget = f0Var.c(str3);
        }
        f0Var.i(this);
    }

    public final void g() {
        View view;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f3275c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (!(viewGroup == null || (view = fragment.mView) == null)) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f3273a.o(false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.i((Object) null);
        fragment.mInLayout = false;
    }

    public final void h() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f3275c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.performDetach();
        this.f3273a.f(false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            a0 a0Var = (a0) this.f3274b.g;
            if (a0Var.f3232d.containsKey(fragment.mWho) && a0Var.g && !a0Var.f3235h) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.initState();
    }

    public final void i() {
        Fragment fragment = this.f3275c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), (ViewGroup) null, fragment.mSavedFragmentState);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.f3273a.n(fragment, fragment.mView, false);
                fragment.mState = 2;
            }
        }
    }

    public final void j() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z2 = this.f3276d;
        Fragment fragment = this.f3275c;
        if (!z2) {
            try {
                this.f3276d = true;
                boolean z3 = false;
                while (true) {
                    int c3 = c();
                    int i2 = fragment.mState;
                    f0 f0Var = this.f3274b;
                    if (c3 != i2) {
                        C0187f fVar = this.f3273a;
                        if (c3 <= i2) {
                            switch (i2 - 1) {
                                case -1:
                                    h();
                                    break;
                                case 0:
                                    if (fragment.mBeingSaved) {
                                        if (((c0) ((HashMap) f0Var.f3282f).get(fragment.mWho)) == null) {
                                            n();
                                        }
                                    }
                                    f();
                                    break;
                                case 1:
                                    g();
                                    fragment.mState = 1;
                                    break;
                                case 2:
                                    fragment.mInLayout = false;
                                    fragment.mState = 2;
                                    break;
                                case 3:
                                    if (Log.isLoggable("FragmentManager", 3)) {
                                        Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                                    }
                                    if (fragment.mBeingSaved) {
                                        n();
                                    } else if (fragment.mView != null && fragment.mSavedViewState == null) {
                                        o();
                                    }
                                    if (!(fragment.mView == null || (viewGroup2 = fragment.mContainer) == null)) {
                                        C0194m i3 = C0194m.i(viewGroup2, fragment.getParentFragmentManager());
                                        i3.getClass();
                                        if (Log.isLoggable("FragmentManager", 2)) {
                                            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                        }
                                        i3.b(1, 3, this);
                                    }
                                    fragment.mState = 3;
                                    break;
                                case 4:
                                    if (Log.isLoggable("FragmentManager", 3)) {
                                        Log.d("FragmentManager", "movefrom STARTED: " + fragment);
                                    }
                                    fragment.performStop();
                                    fVar.m(false);
                                    break;
                                case 5:
                                    fragment.mState = 5;
                                    break;
                                case 6:
                                    if (Log.isLoggable("FragmentManager", 3)) {
                                        Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
                                    }
                                    fragment.performPause();
                                    fVar.g(false);
                                    break;
                            }
                        } else {
                            switch (i2 + 1) {
                                case 0:
                                    b();
                                    break;
                                case 1:
                                    d();
                                    break;
                                case 2:
                                    i();
                                    e();
                                    break;
                                case 3:
                                    if (Log.isLoggable("FragmentManager", 3)) {
                                        Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
                                    }
                                    fragment.performActivityCreated(fragment.mSavedFragmentState);
                                    fVar.b(false);
                                    break;
                                case 4:
                                    if (!(fragment.mView == null || (viewGroup3 = fragment.mContainer) == null)) {
                                        C0194m i4 = C0194m.i(viewGroup3, fragment.getParentFragmentManager());
                                        int b3 = a.b(fragment.mView.getVisibility());
                                        i4.getClass();
                                        if (Log.isLoggable("FragmentManager", 2)) {
                                            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                        }
                                        i4.b(b3, 2, this);
                                    }
                                    fragment.mState = 4;
                                    break;
                                case 5:
                                    if (Log.isLoggable("FragmentManager", 3)) {
                                        Log.d("FragmentManager", "moveto STARTED: " + fragment);
                                    }
                                    fragment.performStart();
                                    fVar.l(false);
                                    break;
                                case 6:
                                    fragment.mState = 6;
                                    break;
                                case 7:
                                    l();
                                    break;
                            }
                        }
                        z3 = true;
                    } else {
                        if (!z3 && i2 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !fragment.mBeingSaved) {
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                            }
                            ((a0) f0Var.g).d(fragment);
                            f0Var.i(this);
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "initState called for fragment: " + fragment);
                            }
                            fragment.initState();
                        }
                        if (fragment.mHiddenChanged) {
                            if (!(fragment.mView == null || (viewGroup = fragment.mContainer) == null)) {
                                C0194m i5 = C0194m.i(viewGroup, fragment.getParentFragmentManager());
                                if (fragment.mHidden) {
                                    i5.getClass();
                                    if (Log.isLoggable("FragmentManager", 2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                    }
                                    i5.b(3, 1, this);
                                } else {
                                    i5.getClass();
                                    if (Log.isLoggable("FragmentManager", 2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                    }
                                    i5.b(2, 1, this);
                                }
                            }
                            X x2 = fragment.mFragmentManager;
                            if (x2 != null && fragment.mAdded && X.H(fragment)) {
                                x2.f3188E = true;
                            }
                            fragment.mHiddenChanged = false;
                            fragment.onHiddenChanged(fragment.mHidden);
                            fragment.mChildFragmentManager.n();
                        }
                        this.f3276d = false;
                        return;
                    }
                }
            } catch (Throwable th) {
                this.f3276d = false;
                throw th;
            }
        } else if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
        }
    }

    public final void k(ClassLoader classLoader) {
        Fragment fragment = this.f3275c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
            fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("android:view_registry_state");
            fragment.mTargetWho = fragment.mSavedFragmentState.getString("android:target_state");
            if (fragment.mTargetWho != null) {
                fragment.mTargetRequestCode = fragment.mSavedFragmentState.getInt("android:target_req_state", 0);
            }
            Boolean bool = fragment.mSavedUserVisibleHint;
            if (bool != null) {
                fragment.mUserVisibleHint = bool.booleanValue();
                fragment.mSavedUserVisibleHint = null;
            } else {
                fragment.mUserVisibleHint = fragment.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
            }
            if (!fragment.mUserVisibleHint) {
                fragment.mDeferStart = true;
            }
        }
    }

    public final void l() {
        String str;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        Fragment fragment = this.f3275c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView != fragment.mView) {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent == null) {
                        break;
                    } else if (parent == fragment.mView) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
            }
            boolean requestFocus = focusedView.requestFocus();
            if (Log.isLoggable("FragmentManager", 2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(" ");
                if (requestFocus) {
                    str = "succeeded";
                } else {
                    str = "failed";
                }
                sb.append(str);
                sb.append(" on Fragment ");
                sb.append(fragment);
                sb.append(" resulting in focused view ");
                sb.append(fragment.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        fragment.setFocusedView((View) null);
        fragment.performResume();
        this.f3273a.j(false);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final Bundle m() {
        Bundle bundle = new Bundle();
        Fragment fragment = this.f3275c;
        fragment.performSaveInstanceState(bundle);
        this.f3273a.k(false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (fragment.mView != null) {
            o();
        }
        if (fragment.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", fragment.mSavedViewState);
        }
        if (fragment.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", fragment.mSavedViewRegistryState);
        }
        if (!fragment.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", fragment.mUserVisibleHint);
        }
        return bundle;
    }

    public final void n() {
        Fragment fragment = this.f3275c;
        c0 c0Var = new c0(fragment);
        if (fragment.mState <= -1 || c0Var.f3263u != null) {
            c0Var.f3263u = fragment.mSavedFragmentState;
        } else {
            Bundle m2 = m();
            c0Var.f3263u = m2;
            if (fragment.mTargetWho != null) {
                if (m2 == null) {
                    c0Var.f3263u = new Bundle();
                }
                c0Var.f3263u.putString("android:target_state", fragment.mTargetWho);
                int i2 = fragment.mTargetRequestCode;
                if (i2 != 0) {
                    c0Var.f3263u.putInt("android:target_req_state", i2);
                }
            }
        }
        c0 c0Var2 = (c0) ((HashMap) this.f3274b.f3282f).put(fragment.mWho, c0Var);
    }

    public final void o() {
        Fragment fragment = this.f3275c;
        if (fragment.mView != null) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Saving view state for fragment " + fragment + " with view " + fragment.mView);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            fragment.mView.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                fragment.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            fragment.mViewLifecycleOwner.g.c(bundle);
            if (!bundle.isEmpty()) {
                fragment.mSavedViewRegistryState = bundle;
            }
        }
    }

    public e0(C0187f fVar, f0 f0Var, Fragment fragment, c0 c0Var) {
        this.f3273a = fVar;
        this.f3274b = f0Var;
        this.f3275c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = c0Var.f3263u;
        fragment.mSavedFragmentState = bundle == null ? new Bundle() : bundle;
    }

    public e0(C0187f fVar, f0 f0Var, ClassLoader classLoader, Q q2, c0 c0Var) {
        this.f3273a = fVar;
        this.f3274b = f0Var;
        Fragment instantiate = Fragment.instantiate(q2.f3176a.f3215u.f3159d, c0Var.f3252c, (Bundle) null);
        Bundle bundle = c0Var.f3260r;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        instantiate.setArguments(bundle);
        instantiate.mWho = c0Var.f3253d;
        instantiate.mFromLayout = c0Var.f3254f;
        instantiate.mRestored = true;
        instantiate.mFragmentId = c0Var.g;
        instantiate.mContainerId = c0Var.f3255i;
        instantiate.mTag = c0Var.f3256j;
        instantiate.mRetainInstance = c0Var.f3257o;
        instantiate.mRemoving = c0Var.f3258p;
        instantiate.mDetached = c0Var.f3259q;
        instantiate.mHidden = c0Var.f3261s;
        instantiate.mMaxState = C0220n.values()[c0Var.f3262t];
        Bundle bundle2 = c0Var.f3263u;
        instantiate.mSavedFragmentState = bundle2 == null ? new Bundle() : bundle2;
        this.f3275c = instantiate;
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + instantiate);
        }
    }
}
