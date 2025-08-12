package androidx.fragment.app;

import A.a;
import A.l;
import A.m;
import T1.g;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.d;
import androidx.activity.x;
import androidx.lifecycle.C0220n;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.guruvashishta.brahmaved.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import z.C;
import z.D;

public abstract class X {

    /* renamed from: A  reason: collision with root package name */
    public d f3184A;

    /* renamed from: B  reason: collision with root package name */
    public d f3185B;

    /* renamed from: C  reason: collision with root package name */
    public d f3186C;

    /* renamed from: D  reason: collision with root package name */
    public ArrayDeque f3187D = new ArrayDeque();

    /* renamed from: E  reason: collision with root package name */
    public boolean f3188E;
    public boolean F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f3189G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f3190H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f3191I;

    /* renamed from: J  reason: collision with root package name */
    public ArrayList f3192J;

    /* renamed from: K  reason: collision with root package name */
    public ArrayList f3193K;

    /* renamed from: L  reason: collision with root package name */
    public ArrayList f3194L;

    /* renamed from: M  reason: collision with root package name */
    public a0 f3195M;

    /* renamed from: N  reason: collision with root package name */
    public final C0188g f3196N = new C0188g(this, 4);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3197a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public boolean f3198b;

    /* renamed from: c  reason: collision with root package name */
    public final f0 f3199c = new f0();

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f3200d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f3201e;

    /* renamed from: f  reason: collision with root package name */
    public final K f3202f = new K(this);
    public x g;

    /* renamed from: h  reason: collision with root package name */
    public final O f3203h = new O(this);

    /* renamed from: i  reason: collision with root package name */
    public final AtomicInteger f3204i = new AtomicInteger();

    /* renamed from: j  reason: collision with root package name */
    public final Map f3205j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k  reason: collision with root package name */
    public final Map f3206k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l  reason: collision with root package name */
    public final Map f3207l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m  reason: collision with root package name */
    public final C0187f f3208m = new C0187f(this);
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();

    /* renamed from: o  reason: collision with root package name */
    public final M f3209o = new M(this, 0);

    /* renamed from: p  reason: collision with root package name */
    public final M f3210p = new M(this, 1);

    /* renamed from: q  reason: collision with root package name */
    public final M f3211q = new M(this, 2);

    /* renamed from: r  reason: collision with root package name */
    public final M f3212r = new M(this, 3);

    /* renamed from: s  reason: collision with root package name */
    public final P f3213s = new P(this);

    /* renamed from: t  reason: collision with root package name */
    public int f3214t = -1;

    /* renamed from: u  reason: collision with root package name */
    public I f3215u;

    /* renamed from: v  reason: collision with root package name */
    public G f3216v;

    /* renamed from: w  reason: collision with root package name */
    public Fragment f3217w;

    /* renamed from: x  reason: collision with root package name */
    public Fragment f3218x;

    /* renamed from: y  reason: collision with root package name */
    public final Q f3219y = new Q(this);

    /* renamed from: z  reason: collision with root package name */
    public final g f3220z = new g(13);

    public static boolean H(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        Iterator it = fragment.mChildFragmentManager.f3199c.f().iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            Fragment fragment2 = (Fragment) it.next();
            if (fragment2 != null) {
                z2 = H(fragment2);
                continue;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        X x2 = fragment.mFragmentManager;
        if (!fragment.equals(x2.f3218x) || !J(x2.f3217w)) {
            return false;
        }
        return true;
    }

    public static void b0(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final Fragment A(int i2) {
        f0 f0Var = this.f3199c;
        ArrayList arrayList = (ArrayList) f0Var.f3280c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i2) {
                return fragment;
            }
        }
        for (e0 e0Var : ((HashMap) f0Var.f3281d).values()) {
            if (e0Var != null) {
                Fragment fragment2 = e0Var.f3275c;
                if (fragment2.mFragmentId == i2) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment B(String str) {
        f0 f0Var = this.f3199c;
        ArrayList arrayList = (ArrayList) f0Var.f3280c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && str.equals(fragment.mTag)) {
                return fragment;
            }
        }
        for (e0 e0Var : ((HashMap) f0Var.f3281d).values()) {
            if (e0Var != null) {
                Fragment fragment2 = e0Var.f3275c;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment C(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment c3 = this.f3199c.c(string);
        if (c3 != null) {
            return c3;
        }
        c0(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        throw null;
    }

    public final ViewGroup D(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f3216v.c()) {
            View b3 = this.f3216v.b(fragment.mContainerId);
            if (b3 instanceof ViewGroup) {
                return (ViewGroup) b3;
            }
        }
        return null;
    }

    public final Q E() {
        Fragment fragment = this.f3217w;
        if (fragment != null) {
            return fragment.mFragmentManager.E();
        }
        return this.f3219y;
    }

    public final g F() {
        Fragment fragment = this.f3217w;
        if (fragment != null) {
            return fragment.mFragmentManager.F();
        }
        return this.f3220z;
    }

    public final void G(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            a0(fragment);
        }
    }

    public final boolean I() {
        Fragment fragment = this.f3217w;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f3217w.getParentFragmentManager().I();
    }

    public final boolean K() {
        return this.F || this.f3189G;
    }

    public final void L(int i2, boolean z2) {
        HashMap hashMap;
        I i3;
        if (this.f3215u == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        } else if (z2 || i2 != this.f3214t) {
            this.f3214t = i2;
            f0 f0Var = this.f3199c;
            Iterator it = ((ArrayList) f0Var.f3280c).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                hashMap = (HashMap) f0Var.f3281d;
                if (!hasNext) {
                    break;
                }
                e0 e0Var = (e0) hashMap.get(((Fragment) it.next()).mWho);
                if (e0Var != null) {
                    e0Var.j();
                }
            }
            for (e0 e0Var2 : hashMap.values()) {
                if (e0Var2 != null) {
                    e0Var2.j();
                    Fragment fragment = e0Var2.f3275c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !((HashMap) f0Var.f3282f).containsKey(fragment.mWho)) {
                            e0Var2.n();
                        }
                        f0Var.i(e0Var2);
                    }
                }
            }
            Iterator it2 = f0Var.e().iterator();
            while (it2.hasNext()) {
                e0 e0Var3 = (e0) it2.next();
                Fragment fragment2 = e0Var3.f3275c;
                if (fragment2.mDeferStart) {
                    if (this.f3198b) {
                        this.f3191I = true;
                    } else {
                        fragment2.mDeferStart = false;
                        e0Var3.j();
                    }
                }
            }
            if (this.f3188E && (i3 = this.f3215u) != null && this.f3214t == 7) {
                ((D) i3).f3148i.invalidateMenu();
                this.f3188E = false;
            }
        }
    }

    public final void M() {
        if (this.f3215u != null) {
            this.F = false;
            this.f3189G = false;
            this.f3195M.f3236i = false;
            for (Fragment fragment : this.f3199c.g()) {
                if (fragment != null) {
                    fragment.noteStateNotSaved();
                }
            }
        }
    }

    public final boolean N() {
        return O(-1, 0);
    }

    public final boolean O(int i2, int i3) {
        x(false);
        w(true);
        Fragment fragment = this.f3218x;
        if (fragment != null && i2 < 0 && fragment.getChildFragmentManager().N()) {
            return true;
        }
        boolean P2 = P(this.f3192J, this.f3193K, (String) null, i2, i3);
        if (P2) {
            this.f3198b = true;
            try {
                S(this.f3192J, this.f3193K);
            } finally {
                d();
            }
        }
        d0();
        boolean z2 = this.f3191I;
        f0 f0Var = this.f3199c;
        if (z2) {
            this.f3191I = false;
            Iterator it = f0Var.e().iterator();
            while (it.hasNext()) {
                e0 e0Var = (e0) it.next();
                Fragment fragment2 = e0Var.f3275c;
                if (fragment2.mDeferStart) {
                    if (this.f3198b) {
                        this.f3191I = true;
                    } else {
                        fragment2.mDeferStart = false;
                        e0Var.j();
                    }
                }
            }
        }
        ((HashMap) f0Var.f3281d).values().removeAll(Collections.singleton((Object) null));
        return P2;
    }

    public final boolean P(ArrayList arrayList, ArrayList arrayList2, String str, int i2, int i3) {
        boolean z2;
        if ((i3 & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList3 = this.f3200d;
        int i4 = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (str != null || i2 >= 0) {
                int size = this.f3200d.size() - 1;
                while (size >= 0) {
                    C0182a aVar = (C0182a) this.f3200d.get(size);
                    if ((str != null && str.equals(aVar.f3303h)) || (i2 >= 0 && i2 == aVar.f3230r)) {
                        break;
                    }
                    size--;
                }
                if (size >= 0) {
                    if (z2) {
                        while (size > 0) {
                            C0182a aVar2 = (C0182a) this.f3200d.get(size - 1);
                            if ((str == null || !str.equals(aVar2.f3303h)) && (i2 < 0 || i2 != aVar2.f3230r)) {
                                break;
                            }
                            size--;
                        }
                    } else if (size != this.f3200d.size() - 1) {
                        size++;
                    }
                }
                i4 = size;
            } else {
                i4 = z2 ? 0 : this.f3200d.size() - 1;
            }
        }
        if (i4 < 0) {
            return false;
        }
        for (int size2 = this.f3200d.size() - 1; size2 >= i4; size2--) {
            arrayList.add((C0182a) this.f3200d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void Q(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            c0(new IllegalStateException(a.q("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void R(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z2 = !fragment.isInBackStack();
        if (!fragment.mDetached || z2) {
            f0 f0Var = this.f3199c;
            synchronized (((ArrayList) f0Var.f3280c)) {
                ((ArrayList) f0Var.f3280c).remove(fragment);
            }
            fragment.mAdded = false;
            if (H(fragment)) {
                this.f3188E = true;
            }
            fragment.mRemoving = true;
            a0(fragment);
        }
    }

    public final void S(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i2 < size) {
                    if (!((C0182a) arrayList.get(i2)).f3309o) {
                        if (i3 != i2) {
                            z(arrayList, arrayList2, i3, i2);
                        }
                        i3 = i2 + 1;
                        if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                            while (i3 < size && ((Boolean) arrayList2.get(i3)).booleanValue() && !((C0182a) arrayList.get(i3)).f3309o) {
                                i3++;
                            }
                        }
                        z(arrayList, arrayList2, i2, i3);
                        i2 = i3 - 1;
                    }
                    i2++;
                }
                if (i3 != size) {
                    z(arrayList, arrayList2, i3, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARNING: type inference failed for: r14v1, types: [androidx.fragment.app.g0, java.lang.Object] */
    public final void T(Parcelable parcelable) {
        int i2;
        C0187f fVar;
        int i3;
        boolean z2;
        e0 e0Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String next : bundle3.keySet()) {
            if (next.startsWith("result_") && (bundle2 = bundle3.getBundle(next)) != null) {
                bundle2.setClassLoader(this.f3215u.f3159d.getClassLoader());
                this.f3206k.put(next.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String next2 : bundle3.keySet()) {
            if (next2.startsWith("fragment_") && (bundle = bundle3.getBundle(next2)) != null) {
                bundle.setClassLoader(this.f3215u.f3159d.getClassLoader());
                arrayList.add((c0) bundle.getParcelable("state"));
            }
        }
        f0 f0Var = this.f3199c;
        HashMap hashMap = (HashMap) f0Var.f3282f;
        hashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c0 c0Var = (c0) it.next();
            hashMap.put(c0Var.f3253d, c0Var);
        }
        Z z3 = (Z) bundle3.getParcelable("state");
        if (z3 != null) {
            HashMap hashMap2 = (HashMap) f0Var.f3281d;
            hashMap2.clear();
            Iterator it2 = z3.f3221c.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                i2 = 2;
                fVar = this.f3208m;
                if (!hasNext) {
                    break;
                }
                c0 c0Var2 = (c0) ((HashMap) f0Var.f3282f).remove((String) it2.next());
                if (c0Var2 != null) {
                    Fragment fragment = (Fragment) this.f3195M.f3232d.get(c0Var2.f3253d);
                    if (fragment != null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                        }
                        e0Var = new e0(fVar, f0Var, fragment, c0Var2);
                    } else {
                        e0Var = new e0(this.f3208m, this.f3199c, this.f3215u.f3159d.getClassLoader(), E(), c0Var2);
                    }
                    Fragment fragment2 = e0Var.f3275c;
                    fragment2.mFragmentManager = this;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                    }
                    e0Var.k(this.f3215u.f3159d.getClassLoader());
                    f0Var.h(e0Var);
                    e0Var.f3277e = this.f3214t;
                }
            }
            a0 a0Var = this.f3195M;
            a0Var.getClass();
            Iterator it3 = new ArrayList(a0Var.f3232d.values()).iterator();
            while (it3.hasNext()) {
                Fragment fragment3 = (Fragment) it3.next();
                if (hashMap2.get(fragment3.mWho) == null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + z3.f3221c);
                    }
                    this.f3195M.f(fragment3);
                    fragment3.mFragmentManager = this;
                    e0 e0Var2 = new e0(fVar, f0Var, fragment3);
                    e0Var2.f3277e = 1;
                    e0Var2.j();
                    fragment3.mRemoving = true;
                    e0Var2.j();
                }
            }
            ArrayList<String> arrayList2 = z3.f3222d;
            ((ArrayList) f0Var.f3280c).clear();
            if (arrayList2 != null) {
                for (String str : arrayList2) {
                    Fragment c3 = f0Var.c(str);
                    if (c3 != null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + c3);
                        }
                        f0Var.b(c3);
                    } else {
                        throw new IllegalStateException(a.s("No instantiated fragment for (", str, ")"));
                    }
                }
            }
            if (z3.f3223f != null) {
                this.f3200d = new ArrayList(z3.f3223f.length);
                int i4 = 0;
                while (true) {
                    C0183b[] bVarArr = z3.f3223f;
                    if (i4 >= bVarArr.length) {
                        break;
                    }
                    C0183b bVar = bVarArr[i4];
                    bVar.getClass();
                    C0182a aVar = new C0182a(this);
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        int[] iArr = bVar.f3237c;
                        if (i5 >= iArr.length) {
                            break;
                        }
                        ? obj = new Object();
                        int i7 = i5 + 1;
                        obj.f3285a = iArr[i5];
                        if (Log.isLoggable("FragmentManager", i2)) {
                            Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i6 + " base fragment #" + iArr[i7]);
                        }
                        obj.f3291h = C0220n.values()[bVar.f3239f[i6]];
                        obj.f3292i = C0220n.values()[bVar.g[i6]];
                        int i8 = i5 + 2;
                        if (iArr[i7] != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        obj.f3287c = z2;
                        int i9 = iArr[i8];
                        obj.f3288d = i9;
                        int i10 = iArr[i5 + 3];
                        obj.f3289e = i10;
                        int i11 = i5 + 5;
                        int i12 = iArr[i5 + 4];
                        obj.f3290f = i12;
                        i5 += 6;
                        int i13 = iArr[i11];
                        obj.g = i13;
                        aVar.f3298b = i9;
                        aVar.f3299c = i10;
                        aVar.f3300d = i12;
                        aVar.f3301e = i13;
                        aVar.b(obj);
                        i6++;
                        i2 = 2;
                    }
                    aVar.f3302f = bVar.f3240i;
                    aVar.f3303h = bVar.f3241j;
                    aVar.g = true;
                    aVar.f3304i = bVar.f3243p;
                    aVar.f3305j = bVar.f3244q;
                    aVar.f3306k = bVar.f3245r;
                    aVar.f3307l = bVar.f3246s;
                    aVar.f3308m = bVar.f3247t;
                    aVar.n = bVar.f3248u;
                    aVar.f3309o = bVar.f3249v;
                    aVar.f3230r = bVar.f3242o;
                    int i14 = 0;
                    while (true) {
                        ArrayList arrayList3 = bVar.f3238d;
                        if (i14 >= arrayList3.size()) {
                            break;
                        }
                        String str2 = (String) arrayList3.get(i14);
                        if (str2 != null) {
                            ((g0) aVar.f3297a.get(i14)).f3286b = f0Var.c(str2);
                        }
                        i14++;
                    }
                    aVar.d(1);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreAllState: back stack #" + i4 + " (index " + aVar.f3230r + "): " + aVar);
                        PrintWriter printWriter = new PrintWriter(new r0());
                        aVar.g("  ", printWriter, false);
                        printWriter.close();
                    }
                    this.f3200d.add(aVar);
                    i4++;
                    i2 = 2;
                }
                i3 = 0;
            } else {
                i3 = 0;
                this.f3200d = null;
            }
            this.f3204i.set(z3.g);
            String str3 = z3.f3224i;
            if (str3 != null) {
                Fragment c4 = f0Var.c(str3);
                this.f3218x = c4;
                q(c4);
            }
            ArrayList arrayList4 = z3.f3225j;
            if (arrayList4 != null) {
                for (int i15 = i3; i15 < arrayList4.size(); i15++) {
                    this.f3205j.put((String) arrayList4.get(i15), (C0184c) z3.f3226o.get(i15));
                }
            }
            this.f3187D = new ArrayDeque(z3.f3227p);
        }
    }

    /* JADX WARNING: type inference failed for: r1v17, types: [android.os.Parcelable, java.lang.Object, androidx.fragment.app.Z] */
    public final Bundle U() {
        int i2;
        ArrayList arrayList;
        C0183b[] bVarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0194m mVar = (C0194m) it.next();
            if (mVar.f3337e) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                mVar.f3337e = false;
                mVar.d();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((C0194m) it2.next()).g();
        }
        x(true);
        this.F = true;
        this.f3195M.f3236i = true;
        f0 f0Var = this.f3199c;
        f0Var.getClass();
        HashMap hashMap = (HashMap) f0Var.f3281d;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        for (e0 e0Var : hashMap.values()) {
            if (e0Var != null) {
                e0Var.n();
                Fragment fragment = e0Var.f3275c;
                arrayList2.add(fragment.mWho);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.mSavedFragmentState);
                }
            }
        }
        f0 f0Var2 = this.f3199c;
        f0Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) f0Var2.f3282f).values());
        if (!arrayList3.isEmpty()) {
            f0 f0Var3 = this.f3199c;
            synchronized (((ArrayList) f0Var3.f3280c)) {
                try {
                    if (((ArrayList) f0Var3.f3280c).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) f0Var3.f3280c).size());
                        Iterator it3 = ((ArrayList) f0Var3.f3280c).iterator();
                        while (it3.hasNext()) {
                            Fragment fragment2 = (Fragment) it3.next();
                            arrayList.add(fragment2.mWho);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.mWho + "): " + fragment2);
                            }
                        }
                    }
                } finally {
                    while (true) {
                    }
                }
            }
            ArrayList arrayList4 = this.f3200d;
            if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
                bVarArr = null;
            } else {
                bVarArr = new C0183b[size];
                for (i2 = 0; i2 < size; i2++) {
                    bVarArr[i2] = new C0183b((C0182a) this.f3200d.get(i2));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f3200d.get(i2));
                    }
                }
            }
            ? obj = new Object();
            obj.f3224i = null;
            ArrayList arrayList5 = new ArrayList();
            obj.f3225j = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            obj.f3226o = arrayList6;
            obj.f3221c = arrayList2;
            obj.f3222d = arrayList;
            obj.f3223f = bVarArr;
            obj.g = this.f3204i.get();
            Fragment fragment3 = this.f3218x;
            if (fragment3 != null) {
                obj.f3224i = fragment3.mWho;
            }
            arrayList5.addAll(this.f3205j.keySet());
            arrayList6.addAll(this.f3205j.values());
            obj.f3227p = new ArrayList(this.f3187D);
            bundle.putParcelable("state", obj);
            for (String str : this.f3206k.keySet()) {
                bundle.putBundle(a.r("result_", str), (Bundle) this.f3206k.get(str));
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                c0 c0Var = (c0) it4.next();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", c0Var);
                bundle.putBundle("fragment_" + c0Var.f3253d, bundle2);
            }
        } else if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    public final C0206z V(Fragment fragment) {
        Bundle m2;
        e0 e0Var = (e0) ((HashMap) this.f3199c.f3281d).get(fragment.mWho);
        if (e0Var != null) {
            Fragment fragment2 = e0Var.f3275c;
            if (fragment2.equals(fragment)) {
                if (fragment2.mState <= -1 || (m2 = e0Var.m()) == null) {
                    return null;
                }
                return new C0206z(m2);
            }
        }
        c0(new IllegalStateException(a.q("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    public final void W() {
        synchronized (this.f3197a) {
            try {
                if (this.f3197a.size() == 1) {
                    this.f3215u.f3160f.removeCallbacks(this.f3196N);
                    this.f3215u.f3160f.post(this.f3196N);
                    d0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void X(Fragment fragment, boolean z2) {
        ViewGroup D2 = D(fragment);
        if (D2 != null && (D2 instanceof FragmentContainerView)) {
            ((FragmentContainerView) D2).setDrawDisappearingViewsLast(!z2);
        }
    }

    public final void Y(Fragment fragment, C0220n nVar) {
        if (!fragment.equals(this.f3199c.c(fragment.mWho)) || !(fragment.mHost == null || fragment.mFragmentManager == this)) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        fragment.mMaxState = nVar;
    }

    public final void Z(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.f3199c.c(fragment.mWho)) || !(fragment.mHost == null || fragment.mFragmentManager == this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.f3218x;
        this.f3218x = fragment;
        q(fragment2);
        q(this.f3218x);
    }

    public final e0 a(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            X.d.c(fragment, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        e0 f2 = f(fragment);
        fragment.mFragmentManager = this;
        f0 f0Var = this.f3199c;
        f0Var.h(f2);
        if (!fragment.mDetached) {
            f0Var.b(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (H(fragment)) {
                this.f3188E = true;
            }
        }
        return f2;
    }

    public final void a0(Fragment fragment) {
        ViewGroup D2 = D(fragment);
        if (D2 != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (D2.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    D2.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) D2.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v32, resolved type: androidx.activity.y} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v33, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v34, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v35, resolved type: androidx.fragment.app.Fragment} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x015c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(androidx.fragment.app.I r5, androidx.fragment.app.G r6, androidx.fragment.app.Fragment r7) {
        /*
            r4 = this;
            androidx.fragment.app.I r0 = r4.f3215u
            if (r0 != 0) goto L_0x0173
            r4.f3215u = r5
            r4.f3216v = r6
            r4.f3217w = r7
            java.util.concurrent.CopyOnWriteArrayList r6 = r4.n
            if (r7 == 0) goto L_0x0017
            androidx.fragment.app.S r0 = new androidx.fragment.app.S
            r0.<init>(r7)
        L_0x0013:
            r6.add(r0)
            goto L_0x001f
        L_0x0017:
            boolean r0 = r5 instanceof androidx.fragment.app.b0
            if (r0 == 0) goto L_0x001f
            r0 = r5
            androidx.fragment.app.b0 r0 = (androidx.fragment.app.b0) r0
            goto L_0x0013
        L_0x001f:
            androidx.fragment.app.Fragment r6 = r4.f3217w
            if (r6 == 0) goto L_0x0026
            r4.d0()
        L_0x0026:
            boolean r6 = r5 instanceof androidx.activity.y
            if (r6 == 0) goto L_0x003b
            r6 = r5
            androidx.activity.y r6 = (androidx.activity.y) r6
            androidx.activity.x r0 = r6.getOnBackPressedDispatcher()
            r4.g = r0
            if (r7 == 0) goto L_0x0036
            r6 = r7
        L_0x0036:
            androidx.fragment.app.O r1 = r4.f3203h
            r0.a(r6, r1)
        L_0x003b:
            if (r7 == 0) goto L_0x005c
            androidx.fragment.app.X r5 = r7.mFragmentManager
            androidx.fragment.app.a0 r5 = r5.f3195M
            java.util.HashMap r6 = r5.f3233e
            java.lang.String r0 = r7.mWho
            java.lang.Object r0 = r6.get(r0)
            androidx.fragment.app.a0 r0 = (androidx.fragment.app.a0) r0
            if (r0 != 0) goto L_0x0059
            androidx.fragment.app.a0 r0 = new androidx.fragment.app.a0
            boolean r5 = r5.g
            r0.<init>(r5)
            java.lang.String r5 = r7.mWho
            r6.put(r5, r0)
        L_0x0059:
            r4.f3195M = r0
            goto L_0x0093
        L_0x005c:
            boolean r6 = r5 instanceof androidx.lifecycle.Z
            if (r6 == 0) goto L_0x008c
            androidx.lifecycle.Z r5 = (androidx.lifecycle.Z) r5
            androidx.lifecycle.Y r5 = r5.getViewModelStore()
            C0.m r6 = new C0.m
            T1.g r0 = androidx.fragment.app.a0.f3231j
            r6.<init>((androidx.lifecycle.Y) r5, (androidx.lifecycle.X) r0)
            java.lang.Class<androidx.fragment.app.a0> r5 = androidx.fragment.app.a0.class
            java.lang.String r0 = r5.getCanonicalName()
            if (r0 == 0) goto L_0x0084
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.U r5 = r6.K(r0, r5)
            androidx.fragment.app.a0 r5 = (androidx.fragment.app.a0) r5
        L_0x0081:
            r4.f3195M = r5
            goto L_0x0093
        L_0x0084:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Local and anonymous classes can not be ViewModels"
            r5.<init>(r6)
            throw r5
        L_0x008c:
            androidx.fragment.app.a0 r5 = new androidx.fragment.app.a0
            r6 = 0
            r5.<init>(r6)
            goto L_0x0081
        L_0x0093:
            androidx.fragment.app.a0 r5 = r4.f3195M
            boolean r6 = r4.K()
            r5.f3236i = r6
            androidx.fragment.app.a0 r5 = r4.f3195M
            androidx.fragment.app.f0 r6 = r4.f3199c
            r6.g = r5
            androidx.fragment.app.I r5 = r4.f3215u
            boolean r6 = r5 instanceof j0.C0353f
            if (r6 == 0) goto L_0x00c3
            if (r7 != 0) goto L_0x00c3
            j0.f r5 = (j0.C0353f) r5
            j0.d r5 = r5.getSavedStateRegistry()
            androidx.fragment.app.A r6 = new androidx.fragment.app.A
            r0 = 1
            r6.<init>(r4, r0)
            java.lang.String r0 = "android:support:fragments"
            r5.d(r0, r6)
            android.os.Bundle r5 = r5.a(r0)
            if (r5 == 0) goto L_0x00c3
            r4.T(r5)
        L_0x00c3:
            androidx.fragment.app.I r5 = r4.f3215u
            boolean r6 = r5 instanceof androidx.activity.result.h
            if (r6 == 0) goto L_0x012f
            androidx.activity.result.h r5 = (androidx.activity.result.h) r5
            androidx.activity.result.g r5 = r5.getActivityResultRegistry()
            if (r7 == 0) goto L_0x00df
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = r7.mWho
            java.lang.String r1 = ":"
            java.lang.String r6 = com.google.common.math.a.j(r6, r0, r1)
            goto L_0x00e1
        L_0x00df:
            java.lang.String r6 = ""
        L_0x00e1:
            java.lang.String r0 = "FragmentManager:"
            java.lang.String r6 = A.a.r(r0, r6)
            java.lang.String r0 = "StartActivityForResult"
            java.lang.String r0 = com.google.common.math.a.g(r6, r0)
            androidx.fragment.app.T r1 = new androidx.fragment.app.T
            r2 = 2
            r1.<init>(r2)
            androidx.fragment.app.N r2 = new androidx.fragment.app.N
            r3 = 1
            r2.<init>(r4, r3)
            androidx.activity.result.d r0 = r5.d(r0, r1, r2)
            r4.f3184A = r0
            java.lang.String r0 = "StartIntentSenderForResult"
            java.lang.String r0 = com.google.common.math.a.g(r6, r0)
            androidx.fragment.app.T r1 = new androidx.fragment.app.T
            r2 = 0
            r1.<init>(r2)
            androidx.fragment.app.N r2 = new androidx.fragment.app.N
            r3 = 2
            r2.<init>(r4, r3)
            androidx.activity.result.d r0 = r5.d(r0, r1, r2)
            r4.f3185B = r0
            java.lang.String r0 = "RequestPermissions"
            java.lang.String r6 = com.google.common.math.a.g(r6, r0)
            androidx.fragment.app.T r0 = new androidx.fragment.app.T
            r1 = 1
            r0.<init>(r1)
            androidx.fragment.app.N r1 = new androidx.fragment.app.N
            r2 = 0
            r1.<init>(r4, r2)
            androidx.activity.result.d r5 = r5.d(r6, r0, r1)
            r4.f3186C = r5
        L_0x012f:
            androidx.fragment.app.I r5 = r4.f3215u
            boolean r6 = r5 instanceof A.l
            if (r6 == 0) goto L_0x013c
            A.l r5 = (A.l) r5
            androidx.fragment.app.M r6 = r4.f3209o
            r5.addOnConfigurationChangedListener(r6)
        L_0x013c:
            androidx.fragment.app.I r5 = r4.f3215u
            boolean r6 = r5 instanceof A.m
            if (r6 == 0) goto L_0x0149
            A.m r5 = (A.m) r5
            androidx.fragment.app.M r6 = r4.f3210p
            r5.addOnTrimMemoryListener(r6)
        L_0x0149:
            androidx.fragment.app.I r5 = r4.f3215u
            boolean r6 = r5 instanceof z.C
            if (r6 == 0) goto L_0x0156
            z.C r5 = (z.C) r5
            androidx.fragment.app.M r6 = r4.f3211q
            r5.addOnMultiWindowModeChangedListener(r6)
        L_0x0156:
            androidx.fragment.app.I r5 = r4.f3215u
            boolean r6 = r5 instanceof z.D
            if (r6 == 0) goto L_0x0163
            z.D r5 = (z.D) r5
            androidx.fragment.app.M r6 = r4.f3212r
            r5.addOnPictureInPictureModeChangedListener(r6)
        L_0x0163:
            androidx.fragment.app.I r5 = r4.f3215u
            boolean r6 = r5 instanceof androidx.core.view.C0163l
            if (r6 == 0) goto L_0x0172
            if (r7 != 0) goto L_0x0172
            androidx.core.view.l r5 = (androidx.core.view.C0163l) r5
            androidx.fragment.app.P r6 = r4.f3213s
            r5.addMenuProvider(r6)
        L_0x0172:
            return
        L_0x0173:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Already attached"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.X.b(androidx.fragment.app.I, androidx.fragment.app.G, androidx.fragment.app.Fragment):void");
    }

    public final void c(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (!fragment.mAdded) {
                this.f3199c.b(fragment);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (H(fragment)) {
                    this.f3188E = true;
                }
            }
        }
    }

    public final void c0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new r0());
        I i2 = this.f3215u;
        if (i2 != null) {
            try {
                ((D) i2).f3148i.dump("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        } else {
            u("  ", (FileDescriptor) null, printWriter, new String[0]);
        }
        throw illegalStateException;
    }

    public final void d() {
        this.f3198b = false;
        this.f3193K.clear();
        this.f3192J.clear();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        r0 = r3.f3203h;
        r1 = r3.f3200d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0020, code lost:
        if (r1 == null) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
        if (r1.size() <= 0) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
        if (J(r3.f3217w) == false) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0032, code lost:
        r0.f3170a = r2;
        r0 = r0.f3172c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0036, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0038, code lost:
        r0.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0() {
        /*
            r3 = this;
            java.util.ArrayList r0 = r3.f3197a
            monitor-enter(r0)
            java.util.ArrayList r1 = r3.f3197a     // Catch:{ all -> 0x0019 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0019 }
            r2 = 1
            if (r1 != 0) goto L_0x001b
            androidx.fragment.app.O r1 = r3.f3203h     // Catch:{ all -> 0x0019 }
            r1.f3170a = r2     // Catch:{ all -> 0x0019 }
            e1.a r1 = r1.f3172c     // Catch:{ all -> 0x0019 }
            if (r1 == 0) goto L_0x0017
            r1.a()     // Catch:{ all -> 0x0019 }
        L_0x0017:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            return
        L_0x0019:
            r1 = move-exception
            goto L_0x003c
        L_0x001b:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            androidx.fragment.app.O r0 = r3.f3203h
            java.util.ArrayList r1 = r3.f3200d
            if (r1 == 0) goto L_0x0031
            int r1 = r1.size()
            if (r1 <= 0) goto L_0x0031
            androidx.fragment.app.Fragment r1 = r3.f3217w
            boolean r1 = J(r1)
            if (r1 == 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r2 = 0
        L_0x0032:
            r0.f3170a = r2
            e1.a r0 = r0.f3172c
            if (r0 == 0) goto L_0x003b
            r0.a()
        L_0x003b:
            return
        L_0x003c:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.X.d0():void");
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f3199c.e().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((e0) it.next()).f3275c.mContainer;
            if (viewGroup != null) {
                hashSet.add(C0194m.h(viewGroup, F()));
            }
        }
        return hashSet;
    }

    public final e0 f(Fragment fragment) {
        String str = fragment.mWho;
        f0 f0Var = this.f3199c;
        e0 e0Var = (e0) ((HashMap) f0Var.f3281d).get(str);
        if (e0Var != null) {
            return e0Var;
        }
        e0 e0Var2 = new e0(this.f3208m, f0Var, fragment);
        e0Var2.k(this.f3215u.f3159d.getClassLoader());
        e0Var2.f3277e = this.f3214t;
        return e0Var2;
    }

    public final void g(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                f0 f0Var = this.f3199c;
                synchronized (((ArrayList) f0Var.f3280c)) {
                    ((ArrayList) f0Var.f3280c).remove(fragment);
                }
                fragment.mAdded = false;
                if (H(fragment)) {
                    this.f3188E = true;
                }
                a0(fragment);
            }
        }
    }

    public final void h(boolean z2, Configuration configuration) {
        if (!z2 || !(this.f3215u instanceof l)) {
            for (Fragment fragment : this.f3199c.g()) {
                if (fragment != null) {
                    fragment.performConfigurationChanged(configuration);
                    if (z2) {
                        fragment.mChildFragmentManager.h(true, configuration);
                    }
                }
            }
            return;
        }
        c0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        throw null;
    }

    public final boolean i(MenuItem menuItem) {
        if (this.f3214t < 1) {
            return false;
        }
        for (Fragment fragment : this.f3199c.g()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(Menu menu, MenuInflater menuInflater) {
        if (this.f3214t < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (Fragment fragment : this.f3199c.g()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z2 = true;
            }
        }
        if (this.f3201e != null) {
            for (int i2 = 0; i2 < this.f3201e.size(); i2++) {
                Fragment fragment2 = (Fragment) this.f3201e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f3201e = arrayList;
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003a, code lost:
        if (r0 != false) goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k() {
        /*
            r8 = this;
            r0 = 1
            r8.f3190H = r0
            r8.x(r0)
            java.util.HashSet r1 = r8.e()
            java.util.Iterator r1 = r1.iterator()
        L_0x000e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x001e
            java.lang.Object r2 = r1.next()
            androidx.fragment.app.m r2 = (androidx.fragment.app.C0194m) r2
            r2.g()
            goto L_0x000e
        L_0x001e:
            androidx.fragment.app.I r1 = r8.f3215u
            boolean r2 = r1 instanceof androidx.lifecycle.Z
            androidx.fragment.app.f0 r3 = r8.f3199c
            if (r2 == 0) goto L_0x002d
            java.lang.Object r0 = r3.g
            androidx.fragment.app.a0 r0 = (androidx.fragment.app.a0) r0
            boolean r0 = r0.f3235h
            goto L_0x003a
        L_0x002d:
            android.content.Context r1 = r1.f3159d
            boolean r2 = r1 instanceof android.app.Activity
            if (r2 == 0) goto L_0x003c
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r1 = r1.isChangingConfigurations()
            r0 = r0 ^ r1
        L_0x003a:
            if (r0 == 0) goto L_0x0089
        L_0x003c:
            java.util.Map r0 = r8.f3205j
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L_0x0046:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0089
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.c r1 = (androidx.fragment.app.C0184c) r1
            java.util.ArrayList r1 = r1.f3250c
            java.util.Iterator r1 = r1.iterator()
        L_0x0058:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0046
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r3.g
            androidx.fragment.app.a0 r4 = (androidx.fragment.app.a0) r4
            r4.getClass()
            r5 = 3
            java.lang.String r6 = "FragmentManager"
            boolean r5 = android.util.Log.isLoggable(r6, r5)
            if (r5 == 0) goto L_0x0085
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Clearing non-config state for saved state of Fragment "
            r5.<init>(r7)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r6, r5)
        L_0x0085:
            r4.e(r2)
            goto L_0x0058
        L_0x0089:
            r0 = -1
            r8.t(r0)
            androidx.fragment.app.I r0 = r8.f3215u
            boolean r1 = r0 instanceof A.m
            if (r1 == 0) goto L_0x009a
            A.m r0 = (A.m) r0
            androidx.fragment.app.M r1 = r8.f3210p
            r0.removeOnTrimMemoryListener(r1)
        L_0x009a:
            androidx.fragment.app.I r0 = r8.f3215u
            boolean r1 = r0 instanceof A.l
            if (r1 == 0) goto L_0x00a7
            A.l r0 = (A.l) r0
            androidx.fragment.app.M r1 = r8.f3209o
            r0.removeOnConfigurationChangedListener(r1)
        L_0x00a7:
            androidx.fragment.app.I r0 = r8.f3215u
            boolean r1 = r0 instanceof z.C
            if (r1 == 0) goto L_0x00b4
            z.C r0 = (z.C) r0
            androidx.fragment.app.M r1 = r8.f3211q
            r0.removeOnMultiWindowModeChangedListener(r1)
        L_0x00b4:
            androidx.fragment.app.I r0 = r8.f3215u
            boolean r1 = r0 instanceof z.D
            if (r1 == 0) goto L_0x00c1
            z.D r0 = (z.D) r0
            androidx.fragment.app.M r1 = r8.f3212r
            r0.removeOnPictureInPictureModeChangedListener(r1)
        L_0x00c1:
            androidx.fragment.app.I r0 = r8.f3215u
            boolean r1 = r0 instanceof androidx.core.view.C0163l
            if (r1 == 0) goto L_0x00d2
            androidx.fragment.app.Fragment r1 = r8.f3217w
            if (r1 != 0) goto L_0x00d2
            androidx.core.view.l r0 = (androidx.core.view.C0163l) r0
            androidx.fragment.app.P r1 = r8.f3213s
            r0.removeMenuProvider(r1)
        L_0x00d2:
            r0 = 0
            r8.f3215u = r0
            r8.f3216v = r0
            r8.f3217w = r0
            androidx.activity.x r1 = r8.g
            if (r1 == 0) goto L_0x00f7
            androidx.fragment.app.O r1 = r8.f3203h
            java.util.concurrent.CopyOnWriteArrayList r1 = r1.f3171b
            java.util.Iterator r1 = r1.iterator()
        L_0x00e5:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00f5
            java.lang.Object r2 = r1.next()
            androidx.activity.c r2 = (androidx.activity.c) r2
            r2.cancel()
            goto L_0x00e5
        L_0x00f5:
            r8.g = r0
        L_0x00f7:
            androidx.activity.result.d r0 = r8.f3184A
            if (r0 == 0) goto L_0x0108
            r0.b()
            androidx.activity.result.d r0 = r8.f3185B
            r0.b()
            androidx.activity.result.d r0 = r8.f3186C
            r0.b()
        L_0x0108:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.X.k():void");
    }

    public final void l(boolean z2) {
        if (!z2 || !(this.f3215u instanceof m)) {
            for (Fragment fragment : this.f3199c.g()) {
                if (fragment != null) {
                    fragment.performLowMemory();
                    if (z2) {
                        fragment.mChildFragmentManager.l(true);
                    }
                }
            }
            return;
        }
        c0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        throw null;
    }

    public final void m(boolean z2, boolean z3) {
        if (!z3 || !(this.f3215u instanceof C)) {
            for (Fragment fragment : this.f3199c.g()) {
                if (fragment != null) {
                    fragment.performMultiWindowModeChanged(z2);
                    if (z3) {
                        fragment.mChildFragmentManager.m(z2, true);
                    }
                }
            }
            return;
        }
        c0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        throw null;
    }

    public final void n() {
        Iterator it = this.f3199c.f().iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.n();
            }
        }
    }

    public final boolean o(MenuItem menuItem) {
        if (this.f3214t < 1) {
            return false;
        }
        for (Fragment fragment : this.f3199c.g()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void p(Menu menu) {
        if (this.f3214t >= 1) {
            for (Fragment fragment : this.f3199c.g()) {
                if (fragment != null) {
                    fragment.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    public final void q(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.f3199c.c(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void r(boolean z2, boolean z3) {
        if (!z3 || !(this.f3215u instanceof D)) {
            for (Fragment fragment : this.f3199c.g()) {
                if (fragment != null) {
                    fragment.performPictureInPictureModeChanged(z2);
                    if (z3) {
                        fragment.mChildFragmentManager.r(z2, true);
                    }
                }
            }
            return;
        }
        c0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        throw null;
    }

    public final boolean s(Menu menu) {
        boolean z2 = false;
        if (this.f3214t < 1) {
            return false;
        }
        for (Fragment fragment : this.f3199c.g()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: finally extract failed */
    public final void t(int i2) {
        try {
            this.f3198b = true;
            for (e0 e0Var : ((HashMap) this.f3199c.f3281d).values()) {
                if (e0Var != null) {
                    e0Var.f3277e = i2;
                }
            }
            L(i2, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0194m) it.next()).g();
            }
            this.f3198b = false;
            x(true);
        } catch (Throwable th) {
            this.f3198b = false;
            throw th;
        }
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(UserVerificationMethods.USER_VERIFY_PATTERN);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f3217w;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.f3217w;
        } else {
            I i2 = this.f3215u;
            if (i2 != null) {
                sb.append(i2.getClass().getSimpleName());
                sb.append("{");
                obj = this.f3215u;
            } else {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String g2 = com.google.common.math.a.g(str, "    ");
        f0 f0Var = this.f3199c;
        f0Var.getClass();
        String str2 = str + "    ";
        HashMap hashMap = (HashMap) f0Var.f3281d;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (e0 e0Var : hashMap.values()) {
                printWriter.print(str);
                if (e0Var != null) {
                    Fragment fragment = e0Var.f3275c;
                    printWriter.println(fragment);
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) f0Var.f3280c;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size3; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(((Fragment) arrayList.get(i2)).toString());
            }
        }
        ArrayList arrayList2 = this.f3201e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size2; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(((Fragment) this.f3201e.get(i3)).toString());
            }
        }
        ArrayList arrayList3 = this.f3200d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size; i4++) {
                C0182a aVar = (C0182a) this.f3200d.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.g(g2, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3204i.get());
        synchronized (this.f3197a) {
            try {
                int size4 = this.f3197a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i5 = 0; i5 < size4; i5++) {
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i5);
                        printWriter.print(": ");
                        printWriter.println((V) this.f3197a.get(i5));
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f3215u);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3216v);
        if (this.f3217w != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3217w);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3214t);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.F);
        printWriter.print(" mStopped=");
        printWriter.print(this.f3189G);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f3190H);
        if (this.f3188E) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f3188E);
        }
    }

    public final void v(V v2, boolean z2) {
        if (!z2) {
            if (this.f3215u == null) {
                if (this.f3190H) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (K()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f3197a) {
            try {
                if (this.f3215u != null) {
                    this.f3197a.add(v2);
                    W();
                } else if (!z2) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(boolean z2) {
        if (this.f3198b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f3215u == null) {
            if (this.f3190H) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() != this.f3215u.f3160f.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        } else if (!z2 && K()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        } else if (this.f3192J == null) {
            this.f3192J = new ArrayList();
            this.f3193K = new ArrayList();
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean x(boolean z2) {
        w(z2);
        boolean z3 = false;
        while (true) {
            ArrayList arrayList = this.f3192J;
            ArrayList arrayList2 = this.f3193K;
            synchronized (this.f3197a) {
                if (this.f3197a.isEmpty()) {
                    break;
                }
                try {
                    int size = this.f3197a.size();
                    boolean z4 = false;
                    for (int i2 = 0; i2 < size; i2++) {
                        z4 |= ((V) this.f3197a.get(i2)).a(arrayList, arrayList2);
                    }
                    if (!z4) {
                        break;
                    }
                    this.f3198b = true;
                    try {
                        S(this.f3192J, this.f3193K);
                        d();
                        z3 = true;
                    } catch (Throwable th) {
                        d();
                        throw th;
                    }
                } finally {
                    this.f3197a.clear();
                    this.f3215u.f3160f.removeCallbacks(this.f3196N);
                }
            }
        }
        d0();
        if (this.f3191I) {
            this.f3191I = false;
            Iterator it = this.f3199c.e().iterator();
            while (it.hasNext()) {
                e0 e0Var = (e0) it.next();
                Fragment fragment = e0Var.f3275c;
                if (fragment.mDeferStart) {
                    if (this.f3198b) {
                        this.f3191I = true;
                    } else {
                        fragment.mDeferStart = false;
                        e0Var.j();
                    }
                }
            }
        }
        ((HashMap) this.f3199c.f3281d).values().removeAll(Collections.singleton((Object) null));
        return z3;
    }

    public final void y(V v2, boolean z2) {
        if (!z2 || (this.f3215u != null && !this.f3190H)) {
            w(z2);
            if (v2.a(this.f3192J, this.f3193K)) {
                this.f3198b = true;
                try {
                    S(this.f3192J, this.f3193K);
                } finally {
                    d();
                }
            }
            d0();
            boolean z3 = this.f3191I;
            f0 f0Var = this.f3199c;
            if (z3) {
                this.f3191I = false;
                Iterator it = f0Var.e().iterator();
                while (it.hasNext()) {
                    e0 e0Var = (e0) it.next();
                    Fragment fragment = e0Var.f3275c;
                    if (fragment.mDeferStart) {
                        if (this.f3198b) {
                            this.f3191I = true;
                        } else {
                            fragment.mDeferStart = false;
                            e0Var.j();
                        }
                    }
                }
            }
            ((HashMap) f0Var.f3281d).values().removeAll(Collections.singleton((Object) null));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v33, resolved type: androidx.fragment.app.Fragment} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(java.util.ArrayList r23, java.util.ArrayList r24, int r25, int r26) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            java.lang.Object r5 = r1.get(r3)
            androidx.fragment.app.a r5 = (androidx.fragment.app.C0182a) r5
            boolean r5 = r5.f3309o
            java.util.ArrayList r6 = r0.f3194L
            if (r6 != 0) goto L_0x001e
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r0.f3194L = r6
            goto L_0x0021
        L_0x001e:
            r6.clear()
        L_0x0021:
            java.util.ArrayList r6 = r0.f3194L
            androidx.fragment.app.f0 r7 = r0.f3199c
            java.util.List r8 = r7.g()
            r6.addAll(r8)
            androidx.fragment.app.Fragment r6 = r0.f3218x
            r9 = r3
            r10 = 0
        L_0x0030:
            r11 = 1
            if (r9 >= r4) goto L_0x018a
            java.lang.Object r13 = r1.get(r9)
            androidx.fragment.app.a r13 = (androidx.fragment.app.C0182a) r13
            java.lang.Object r14 = r2.get(r9)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 != 0) goto L_0x013b
            java.util.ArrayList r14 = r0.f3194L
            r12 = 0
        L_0x0048:
            java.util.ArrayList r8 = r13.f3297a
            int r15 = r8.size()
            if (r12 >= r15) goto L_0x0138
            java.lang.Object r15 = r8.get(r12)
            androidx.fragment.app.g0 r15 = (androidx.fragment.app.g0) r15
            int r3 = r15.f3285a
            if (r3 == r11) goto L_0x0124
            r11 = 2
            r2 = 9
            if (r3 == r11) goto L_0x00a1
            r11 = 3
            if (r3 == r11) goto L_0x0088
            r11 = 6
            if (r3 == r11) goto L_0x0088
            r11 = 7
            if (r3 == r11) goto L_0x0083
            r11 = 8
            if (r3 == r11) goto L_0x006d
            goto L_0x007e
        L_0x006d:
            androidx.fragment.app.g0 r3 = new androidx.fragment.app.g0
            r11 = 0
            r3.<init>(r6, r2, r11)
            r8.add(r12, r3)
            r2 = 1
            r15.f3287c = r2
            int r12 = r12 + 1
            androidx.fragment.app.Fragment r2 = r15.f3286b
            r6 = r2
        L_0x007e:
            r20 = r7
            r1 = 1
            goto L_0x012c
        L_0x0083:
            r20 = r7
            r1 = 1
            goto L_0x0127
        L_0x0088:
            androidx.fragment.app.Fragment r3 = r15.f3286b
            r14.remove(r3)
            androidx.fragment.app.Fragment r3 = r15.f3286b
            if (r3 != r6) goto L_0x007e
            androidx.fragment.app.g0 r6 = new androidx.fragment.app.g0
            r6.<init>(r3, r2)
            r8.add(r12, r6)
            int r12 = r12 + 1
            r20 = r7
            r1 = 1
            r6 = 0
            goto L_0x012c
        L_0x00a1:
            androidx.fragment.app.Fragment r3 = r15.f3286b
            int r11 = r3.mContainerId
            int r17 = r14.size()
            r16 = 1
            int r17 = r17 + -1
            r2 = r17
            r17 = 0
        L_0x00b1:
            if (r2 < 0) goto L_0x0111
            java.lang.Object r19 = r14.get(r2)
            r20 = r7
            r7 = r19
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            int r1 = r7.mContainerId
            if (r1 != r11) goto L_0x0105
            if (r7 != r3) goto L_0x00c9
            r18 = r11
            r1 = 1
            r17 = 1
            goto L_0x0108
        L_0x00c9:
            if (r7 != r6) goto L_0x00dd
            androidx.fragment.app.g0 r1 = new androidx.fragment.app.g0
            r18 = r11
            r6 = 0
            r11 = 9
            r1.<init>(r7, r11, r6)
            r8.add(r12, r1)
            int r12 = r12 + 1
            r1 = r6
            r6 = 0
            goto L_0x00e2
        L_0x00dd:
            r18 = r11
            r1 = 0
            r11 = 9
        L_0x00e2:
            androidx.fragment.app.g0 r11 = new androidx.fragment.app.g0
            r21 = r6
            r6 = 3
            r11.<init>(r7, r6, r1)
            int r1 = r15.f3288d
            r11.f3288d = r1
            int r1 = r15.f3290f
            r11.f3290f = r1
            int r1 = r15.f3289e
            r11.f3289e = r1
            int r1 = r15.g
            r11.g = r1
            r8.add(r12, r11)
            r14.remove(r7)
            r1 = 1
            int r12 = r12 + r1
            r6 = r21
            goto L_0x0108
        L_0x0105:
            r18 = r11
            r1 = 1
        L_0x0108:
            int r2 = r2 + -1
            r1 = r23
            r11 = r18
            r7 = r20
            goto L_0x00b1
        L_0x0111:
            r20 = r7
            r1 = 1
            if (r17 == 0) goto L_0x011c
            r8.remove(r12)
            int r12 = r12 + -1
            goto L_0x012c
        L_0x011c:
            r15.f3285a = r1
            r15.f3287c = r1
            r14.add(r3)
            goto L_0x012c
        L_0x0124:
            r20 = r7
            r1 = r11
        L_0x0127:
            androidx.fragment.app.Fragment r2 = r15.f3286b
            r14.add(r2)
        L_0x012c:
            int r12 = r12 + r1
            r2 = r24
            r3 = r25
            r11 = r1
            r7 = r20
            r1 = r23
            goto L_0x0048
        L_0x0138:
            r20 = r7
            goto L_0x0174
        L_0x013b:
            r20 = r7
            r1 = r11
            java.util.ArrayList r2 = r0.f3194L
            java.util.ArrayList r3 = r13.f3297a
            int r7 = r3.size()
            int r7 = r7 - r1
        L_0x0147:
            if (r7 < 0) goto L_0x0174
            java.lang.Object r8 = r3.get(r7)
            androidx.fragment.app.g0 r8 = (androidx.fragment.app.g0) r8
            int r11 = r8.f3285a
            if (r11 == r1) goto L_0x016a
            r1 = 3
            if (r11 == r1) goto L_0x0164
            switch(r11) {
                case 6: goto L_0x0164;
                case 7: goto L_0x016b;
                case 8: goto L_0x0162;
                case 9: goto L_0x015f;
                case 10: goto L_0x015a;
                default: goto L_0x0159;
            }
        L_0x0159:
            goto L_0x0170
        L_0x015a:
            androidx.lifecycle.n r11 = r8.f3291h
            r8.f3292i = r11
            goto L_0x0170
        L_0x015f:
            androidx.fragment.app.Fragment r6 = r8.f3286b
            goto L_0x0170
        L_0x0162:
            r6 = 0
            goto L_0x0170
        L_0x0164:
            androidx.fragment.app.Fragment r8 = r8.f3286b
            r2.add(r8)
            goto L_0x0170
        L_0x016a:
            r1 = 3
        L_0x016b:
            androidx.fragment.app.Fragment r8 = r8.f3286b
            r2.remove(r8)
        L_0x0170:
            int r7 = r7 + -1
            r1 = 1
            goto L_0x0147
        L_0x0174:
            if (r10 != 0) goto L_0x017d
            boolean r1 = r13.g
            if (r1 == 0) goto L_0x017b
            goto L_0x017d
        L_0x017b:
            r10 = 0
            goto L_0x017e
        L_0x017d:
            r10 = 1
        L_0x017e:
            int r9 = r9 + 1
            r1 = r23
            r2 = r24
            r3 = r25
            r7 = r20
            goto L_0x0030
        L_0x018a:
            r20 = r7
            java.util.ArrayList r1 = r0.f3194L
            r1.clear()
            if (r5 != 0) goto L_0x01d2
            int r1 = r0.f3214t
            r2 = 1
            if (r1 < r2) goto L_0x01d2
            r1 = r25
        L_0x019a:
            if (r1 >= r4) goto L_0x01d2
            r2 = r23
            java.lang.Object r3 = r2.get(r1)
            androidx.fragment.app.a r3 = (androidx.fragment.app.C0182a) r3
            java.util.ArrayList r3 = r3.f3297a
            java.util.Iterator r3 = r3.iterator()
        L_0x01aa:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x01cd
            java.lang.Object r5 = r3.next()
            androidx.fragment.app.g0 r5 = (androidx.fragment.app.g0) r5
            androidx.fragment.app.Fragment r5 = r5.f3286b
            if (r5 == 0) goto L_0x01c8
            androidx.fragment.app.X r6 = r5.mFragmentManager
            if (r6 == 0) goto L_0x01c8
            androidx.fragment.app.e0 r5 = r0.f(r5)
            r6 = r20
            r6.h(r5)
            goto L_0x01ca
        L_0x01c8:
            r6 = r20
        L_0x01ca:
            r20 = r6
            goto L_0x01aa
        L_0x01cd:
            r6 = r20
            int r1 = r1 + 1
            goto L_0x019a
        L_0x01d2:
            r2 = r23
            r1 = r25
        L_0x01d6:
            r3 = -1
            if (r1 >= r4) goto L_0x0390
            java.lang.Object r5 = r2.get(r1)
            androidx.fragment.app.a r5 = (androidx.fragment.app.C0182a) r5
            r6 = r24
            java.lang.Object r7 = r6.get(r1)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.String r8 = "Unknown cmd: "
            if (r7 == 0) goto L_0x02cc
            r5.d(r3)
            java.util.ArrayList r3 = r5.f3297a
            int r7 = r3.size()
            r9 = 1
            int r7 = r7 - r9
        L_0x01fa:
            if (r7 < 0) goto L_0x02c9
            java.lang.Object r10 = r3.get(r7)
            androidx.fragment.app.g0 r10 = (androidx.fragment.app.g0) r10
            androidx.fragment.app.Fragment r11 = r10.f3286b
            if (r11 == 0) goto L_0x0231
            r12 = 0
            r11.mBeingSaved = r12
            r11.setPopDirection(r9)
            int r9 = r5.f3302f
            r12 = 8194(0x2002, float:1.1482E-41)
            r13 = 4097(0x1001, float:5.741E-42)
            if (r9 == r13) goto L_0x0227
            if (r9 == r12) goto L_0x0224
            r12 = 4100(0x1004, float:5.745E-42)
            r13 = 8197(0x2005, float:1.1486E-41)
            if (r9 == r13) goto L_0x0227
            r14 = 4099(0x1003, float:5.744E-42)
            if (r9 == r14) goto L_0x0226
            if (r9 == r12) goto L_0x0224
            r12 = 0
            goto L_0x0227
        L_0x0224:
            r12 = r13
            goto L_0x0227
        L_0x0226:
            r12 = r14
        L_0x0227:
            r11.setNextTransition(r12)
            java.util.ArrayList r9 = r5.n
            java.util.ArrayList r12 = r5.f3308m
            r11.setSharedElementNames(r9, r12)
        L_0x0231:
            int r9 = r10.f3285a
            androidx.fragment.app.X r12 = r5.f3228p
            switch(r9) {
                case 1: goto L_0x02b3;
                case 2: goto L_0x0238;
                case 3: goto L_0x02a4;
                case 4: goto L_0x0292;
                case 5: goto L_0x027f;
                case 6: goto L_0x0270;
                case 7: goto L_0x025d;
                case 8: goto L_0x0258;
                case 9: goto L_0x0254;
                case 10: goto L_0x024c;
                default: goto L_0x0238;
            }
        L_0x0238:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            int r3 = r10.f3285a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x024c:
            androidx.lifecycle.n r9 = r10.f3291h
            r12.Y(r11, r9)
        L_0x0251:
            r9 = 1
            goto L_0x02c5
        L_0x0254:
            r12.Z(r11)
            goto L_0x0251
        L_0x0258:
            r9 = 0
            r12.Z(r9)
            goto L_0x0251
        L_0x025d:
            int r9 = r10.f3288d
            int r13 = r10.f3289e
            int r14 = r10.f3290f
            int r10 = r10.g
            r11.setAnimations(r9, r13, r14, r10)
            r9 = 1
            r12.X(r11, r9)
            r12.g(r11)
            goto L_0x0251
        L_0x0270:
            int r9 = r10.f3288d
            int r13 = r10.f3289e
            int r14 = r10.f3290f
            int r10 = r10.g
            r11.setAnimations(r9, r13, r14, r10)
            r12.c(r11)
            goto L_0x0251
        L_0x027f:
            int r9 = r10.f3288d
            int r13 = r10.f3289e
            int r14 = r10.f3290f
            int r10 = r10.g
            r11.setAnimations(r9, r13, r14, r10)
            r9 = 1
            r12.X(r11, r9)
            r12.G(r11)
            goto L_0x0251
        L_0x0292:
            int r9 = r10.f3288d
            int r13 = r10.f3289e
            int r14 = r10.f3290f
            int r10 = r10.g
            r11.setAnimations(r9, r13, r14, r10)
            r12.getClass()
            b0(r11)
            goto L_0x0251
        L_0x02a4:
            int r9 = r10.f3288d
            int r13 = r10.f3289e
            int r14 = r10.f3290f
            int r10 = r10.g
            r11.setAnimations(r9, r13, r14, r10)
            r12.a(r11)
            goto L_0x0251
        L_0x02b3:
            int r9 = r10.f3288d
            int r13 = r10.f3289e
            int r14 = r10.f3290f
            int r10 = r10.g
            r11.setAnimations(r9, r13, r14, r10)
            r9 = 1
            r12.X(r11, r9)
            r12.R(r11)
        L_0x02c5:
            int r7 = r7 + -1
            goto L_0x01fa
        L_0x02c9:
            r9 = 0
            goto L_0x038c
        L_0x02cc:
            r9 = 1
            r5.d(r9)
            java.util.ArrayList r3 = r5.f3297a
            int r7 = r3.size()
            r11 = 0
        L_0x02d7:
            if (r11 >= r7) goto L_0x02c9
            java.lang.Object r9 = r3.get(r11)
            androidx.fragment.app.g0 r9 = (androidx.fragment.app.g0) r9
            androidx.fragment.app.Fragment r10 = r9.f3286b
            if (r10 == 0) goto L_0x02f5
            r12 = 0
            r10.mBeingSaved = r12
            r10.setPopDirection(r12)
            int r12 = r5.f3302f
            r10.setNextTransition(r12)
            java.util.ArrayList r12 = r5.f3308m
            java.util.ArrayList r13 = r5.n
            r10.setSharedElementNames(r12, r13)
        L_0x02f5:
            int r12 = r9.f3285a
            androidx.fragment.app.X r13 = r5.f3228p
            switch(r12) {
                case 1: goto L_0x0376;
                case 2: goto L_0x02fc;
                case 3: goto L_0x0367;
                case 4: goto L_0x0358;
                case 5: goto L_0x0345;
                case 6: goto L_0x0336;
                case 7: goto L_0x0322;
                case 8: goto L_0x031d;
                case 9: goto L_0x0318;
                case 10: goto L_0x0310;
                default: goto L_0x02fc;
            }
        L_0x02fc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            int r3 = r9.f3285a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0310:
            androidx.lifecycle.n r9 = r9.f3292i
            r13.Y(r10, r9)
        L_0x0315:
            r9 = 0
            goto L_0x0388
        L_0x0318:
            r12 = 0
            r13.Z(r12)
            goto L_0x0315
        L_0x031d:
            r12 = 0
            r13.Z(r10)
            goto L_0x0315
        L_0x0322:
            r12 = 0
            int r14 = r9.f3288d
            int r15 = r9.f3289e
            int r12 = r9.f3290f
            int r9 = r9.g
            r10.setAnimations(r14, r15, r12, r9)
            r9 = 0
            r13.X(r10, r9)
            r13.c(r10)
            goto L_0x0315
        L_0x0336:
            int r12 = r9.f3288d
            int r14 = r9.f3289e
            int r15 = r9.f3290f
            int r9 = r9.g
            r10.setAnimations(r12, r14, r15, r9)
            r13.g(r10)
            goto L_0x0315
        L_0x0345:
            int r12 = r9.f3288d
            int r14 = r9.f3289e
            int r15 = r9.f3290f
            int r9 = r9.g
            r10.setAnimations(r12, r14, r15, r9)
            r9 = 0
            r13.X(r10, r9)
            b0(r10)
            goto L_0x0315
        L_0x0358:
            int r12 = r9.f3288d
            int r14 = r9.f3289e
            int r15 = r9.f3290f
            int r9 = r9.g
            r10.setAnimations(r12, r14, r15, r9)
            r13.G(r10)
            goto L_0x0315
        L_0x0367:
            int r12 = r9.f3288d
            int r14 = r9.f3289e
            int r15 = r9.f3290f
            int r9 = r9.g
            r10.setAnimations(r12, r14, r15, r9)
            r13.R(r10)
            goto L_0x0315
        L_0x0376:
            int r12 = r9.f3288d
            int r14 = r9.f3289e
            int r15 = r9.f3290f
            int r9 = r9.g
            r10.setAnimations(r12, r14, r15, r9)
            r9 = 0
            r13.X(r10, r9)
            r13.a(r10)
        L_0x0388:
            int r11 = r11 + 1
            goto L_0x02d7
        L_0x038c:
            int r1 = r1 + 1
            goto L_0x01d6
        L_0x0390:
            r6 = r24
            int r1 = r4 + -1
            java.lang.Object r1 = r6.get(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r5 = r25
        L_0x03a0:
            if (r5 >= r4) goto L_0x03eb
            java.lang.Object r7 = r2.get(r5)
            androidx.fragment.app.a r7 = (androidx.fragment.app.C0182a) r7
            if (r1 == 0) goto L_0x03ca
            java.util.ArrayList r8 = r7.f3297a
            int r8 = r8.size()
            r9 = 1
            int r8 = r8 - r9
        L_0x03b2:
            if (r8 < 0) goto L_0x03e8
            java.util.ArrayList r9 = r7.f3297a
            java.lang.Object r9 = r9.get(r8)
            androidx.fragment.app.g0 r9 = (androidx.fragment.app.g0) r9
            androidx.fragment.app.Fragment r9 = r9.f3286b
            if (r9 == 0) goto L_0x03c7
            androidx.fragment.app.e0 r9 = r0.f(r9)
            r9.j()
        L_0x03c7:
            int r8 = r8 + -1
            goto L_0x03b2
        L_0x03ca:
            java.util.ArrayList r7 = r7.f3297a
            java.util.Iterator r7 = r7.iterator()
        L_0x03d0:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x03e8
            java.lang.Object r8 = r7.next()
            androidx.fragment.app.g0 r8 = (androidx.fragment.app.g0) r8
            androidx.fragment.app.Fragment r8 = r8.f3286b
            if (r8 == 0) goto L_0x03d0
            androidx.fragment.app.e0 r8 = r0.f(r8)
            r8.j()
            goto L_0x03d0
        L_0x03e8:
            int r5 = r5 + 1
            goto L_0x03a0
        L_0x03eb:
            int r5 = r0.f3214t
            r7 = 1
            r0.L(r5, r7)
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r7 = r25
        L_0x03f8:
            if (r7 >= r4) goto L_0x0429
            java.lang.Object r8 = r2.get(r7)
            androidx.fragment.app.a r8 = (androidx.fragment.app.C0182a) r8
            java.util.ArrayList r8 = r8.f3297a
            java.util.Iterator r8 = r8.iterator()
        L_0x0406:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0426
            java.lang.Object r9 = r8.next()
            androidx.fragment.app.g0 r9 = (androidx.fragment.app.g0) r9
            androidx.fragment.app.Fragment r9 = r9.f3286b
            if (r9 == 0) goto L_0x0406
            android.view.ViewGroup r9 = r9.mContainer
            if (r9 == 0) goto L_0x0406
            T1.g r10 = r22.F()
            androidx.fragment.app.m r9 = androidx.fragment.app.C0194m.h(r9, r10)
            r5.add(r9)
            goto L_0x0406
        L_0x0426:
            int r7 = r7 + 1
            goto L_0x03f8
        L_0x0429:
            java.util.Iterator r5 = r5.iterator()
        L_0x042d:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0442
            java.lang.Object r7 = r5.next()
            androidx.fragment.app.m r7 = (androidx.fragment.app.C0194m) r7
            r7.f3336d = r1
            r7.j()
            r7.d()
            goto L_0x042d
        L_0x0442:
            r1 = r25
        L_0x0444:
            if (r1 >= r4) goto L_0x0464
            java.lang.Object r5 = r2.get(r1)
            androidx.fragment.app.a r5 = (androidx.fragment.app.C0182a) r5
            java.lang.Object r7 = r6.get(r1)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x045e
            int r7 = r5.f3230r
            if (r7 < 0) goto L_0x045e
            r5.f3230r = r3
        L_0x045e:
            r5.getClass()
            int r1 = r1 + 1
            goto L_0x0444
        L_0x0464:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.X.z(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }
}
