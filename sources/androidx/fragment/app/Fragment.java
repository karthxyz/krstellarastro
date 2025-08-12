package androidx.fragment.app;

import X.b;
import X.c;
import X.d;
import X.h;
import a0.C0075b;
import a0.C0076c;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.i;
import androidx.lifecycle.A;
import androidx.lifecycle.B;
import androidx.lifecycle.C0215i;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.C0227v;
import androidx.lifecycle.N;
import androidx.lifecycle.S;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.lifecycle.Z;
import androidx.lifecycle.r;
import b0.C0290b;
import b0.C0291c;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import d.C0304a;
import f1.g;
import j0.C0351d;
import j0.C0352e;
import j0.C0353f;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p.C0385l;
import t0.C0402G;
import z.C0484b;
import z.C0485c;
import z.C0486d;
import z.F;

public abstract class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, C0225t, Z, C0215i, C0353f {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    C0204x mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    X mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    X mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    X mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    I mHost;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    C0227v mLifecycleRegistry;
    C0220n mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<C0205y> mOnPreAttachedListeners;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final C0205y mSavedStateAttachListener;
    C0352e mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mUserVisibleHint;
    View mView;
    q0 mViewLifecycleOwner;
    B mViewLifecycleOwnerLiveData;
    String mWho;

    /* JADX WARNING: type inference failed for: r0v8, types: [androidx.lifecycle.B, androidx.lifecycle.A] */
    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new X();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new C0199s(this, 0);
        this.mMaxState = C0220n.f3468i;
        this.mViewLifecycleOwnerLiveData = new A();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new C0200t(this);
        d();
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, (Bundle) null);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, androidx.fragment.app.x] */
    public final C0204x a() {
        if (this.mAnimationInfo == null) {
            ? obj = new Object();
            obj.f3381i = null;
            Object obj2 = USE_DEFAULT_TRANSITION;
            obj.f3382j = obj2;
            obj.f3383k = null;
            obj.f3384l = obj2;
            obj.f3385m = null;
            obj.n = obj2;
            obj.f3388q = 1.0f;
            obj.f3389r = null;
            this.mAnimationInfo = obj;
        }
        return this.mAnimationInfo;
    }

    public final int b() {
        C0220n nVar = this.mMaxState;
        return (nVar == C0220n.f3466d || this.mParentFragment == null) ? nVar.ordinal() : Math.min(nVar.ordinal(), this.mParentFragment.b());
    }

    public final Fragment c(boolean z2) {
        String str;
        if (z2) {
            c cVar = d.f1856a;
            d.b(new h(this, "Attempting to get target fragment from fragment " + this));
            d.a(this).getClass();
            b bVar = b.f1852i;
            if (bVar instanceof Void) {
                Void voidR = (Void) bVar;
            }
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        X x2 = this.mFragmentManager;
        if (x2 == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return x2.f3199c.c(str);
    }

    public void callStartTransitionListener(boolean z2) {
        ViewGroup viewGroup;
        X x2;
        C0204x xVar = this.mAnimationInfo;
        if (xVar != null) {
            xVar.f3390s = false;
        }
        if (this.mView != null && (viewGroup = this.mContainer) != null && (x2 = this.mFragmentManager) != null) {
            C0194m h2 = C0194m.h(viewGroup, x2.F());
            h2.j();
            if (z2) {
                this.mHost.f3160f.post(new C0188g(h2, 3));
            } else {
                h2.d();
            }
            Handler handler = this.mPostponedHandler;
            if (handler != null) {
                handler.removeCallbacks(this.mPostponedDurationRunnable);
                this.mPostponedHandler = null;
            }
        }
    }

    public G createFragmentContainer() {
        return new C0201u(this);
    }

    public final void d() {
        this.mLifecycleRegistry = new C0227v(this);
        this.mSavedStateRegistryController = new C0352e(this);
        this.mDefaultFactory = null;
        if (!this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            C0205y yVar = this.mSavedStateAttachListener;
            if (this.mState >= 0) {
                yVar.a();
            } else {
                this.mOnPreAttachedListeners.add(yVar);
            }
        }
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment c3 = c(false);
        if (c3 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(c3);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            C0290b.a(this).b(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.u(a.g(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final r e(C0304a aVar, C0202v vVar, androidx.activity.result.b bVar) {
        if (this.mState <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            C0203w wVar = new C0203w(this, vVar, atomicReference, aVar, bVar);
            if (this.mState >= 0) {
                wVar.a();
            } else {
                this.mOnPreAttachedListeners.add(wVar);
            }
            return new r(atomicReference);
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Fragment findFragmentByWho(String str) {
        if (str.equals(this.mWho)) {
            return this;
        }
        return this.mChildFragmentManager.f3199c.d(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final E getActivity() {
        I i2 = this.mHost;
        if (i2 == null) {
            return null;
        }
        return (E) i2.f3158c;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null || (bool = xVar.f3387p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null || (bool = xVar.f3386o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        xVar.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final X getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        I i2 = this.mHost;
        if (i2 == null) {
            return null;
        }
        return i2.f3159d;
    }

    public C0075b getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        if (application == null && Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C0076c cVar = new C0076c();
        LinkedHashMap linkedHashMap = cVar.f1878a;
        if (application != null) {
            linkedHashMap.put(V.f3451c, application);
        }
        linkedHashMap.put(N.f3426a, this);
        linkedHashMap.put(N.f3427b, this);
        if (getArguments() != null) {
            linkedHashMap.put(N.f3428c, getArguments());
        }
        return cVar;
    }

    public X getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager != null) {
            if (this.mDefaultFactory == null) {
                Context applicationContext = requireContext().getApplicationContext();
                while (true) {
                    if (!(applicationContext instanceof ContextWrapper)) {
                        application = null;
                        break;
                    } else if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    } else {
                        applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                    }
                }
                if (application == null && Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                this.mDefaultFactory = new S(application, this, getArguments());
            }
            return this.mDefaultFactory;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public int getEnterAnim() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return 0;
        }
        return xVar.f3375b;
    }

    public Object getEnterTransition() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        return xVar.f3381i;
    }

    public F getEnterTransitionCallback() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        xVar.getClass();
        return null;
    }

    public int getExitAnim() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return 0;
        }
        return xVar.f3376c;
    }

    public Object getExitTransition() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        return xVar.f3383k;
    }

    public F getExitTransitionCallback() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        xVar.getClass();
        return null;
    }

    public View getFocusedView() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        return xVar.f3389r;
    }

    @Deprecated
    public final X getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        I i2 = this.mHost;
        if (i2 == null) {
            return null;
        }
        return ((D) i2).f3148i;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater((Bundle) null) : layoutInflater;
    }

    public C0221o getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public C0290b getLoaderManager() {
        return C0290b.a(this);
    }

    public int getNextTransition() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return 0;
        }
        return xVar.f3379f;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final X getParentFragmentManager() {
        X x2 = this.mFragmentManager;
        if (x2 != null) {
            return x2;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return false;
        }
        return xVar.f3374a;
    }

    public int getPopEnterAnim() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return 0;
        }
        return xVar.f3377d;
    }

    public int getPopExitAnim() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return 0;
        }
        return xVar.f3378e;
    }

    public float getPostOnViewCreatedAlpha() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return 1.0f;
        }
        return xVar.f3388q;
    }

    public Object getReenterTransition() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        Object obj = xVar.f3384l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        c cVar = d.f1856a;
        d.b(new h(this, "Attempting to get retain instance for fragment " + this));
        d.a(this).getClass();
        b bVar = b.f1851f;
        if (bVar instanceof Void) {
            Void voidR = (Void) bVar;
        }
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        Object obj = xVar.f3382j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    public final C0351d getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f5116b;
    }

    public Object getSharedElementEnterTransition() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        return xVar.f3385m;
    }

    public Object getSharedElementReturnTransition() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return null;
        }
        Object obj = xVar.n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.g;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.ArrayList<java.lang.String> getSharedElementSourceNames() {
        /*
            r1 = this;
            androidx.fragment.app.x r0 = r1.mAnimationInfo
            if (r0 == 0) goto L_0x000a
            java.util.ArrayList r0 = r0.g
            if (r0 != 0) goto L_0x0009
            goto L_0x000a
        L_0x0009:
            return r0
        L_0x000a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.getSharedElementSourceNames():java.util.ArrayList");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.f3380h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.ArrayList<java.lang.String> getSharedElementTargetNames() {
        /*
            r1 = this;
            androidx.fragment.app.x r0 = r1.mAnimationInfo
            if (r0 == 0) goto L_0x000a
            java.util.ArrayList r0 = r0.f3380h
            if (r0 != 0) goto L_0x0009
            goto L_0x000a
        L_0x0009:
            return r0
        L_0x000a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.getSharedElementTargetNames():java.util.ArrayList");
    }

    public final String getString(int i2) {
        return getResources().getString(i2);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return c(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        c cVar = d.f1856a;
        d.b(new h(this, "Attempting to get target request code from fragment " + this));
        d.a(this).getClass();
        b bVar = b.f1852i;
        if (bVar instanceof Void) {
            Void voidR = (Void) bVar;
        }
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i2) {
        return getResources().getText(i2);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public C0225t getViewLifecycleOwner() {
        q0 q0Var = this.mViewLifecycleOwner;
        if (q0Var != null) {
            return q0Var;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public A getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    public Y getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        } else if (b() != 1) {
            HashMap hashMap = this.mFragmentManager.f3195M.f3234f;
            Y y2 = (Y) hashMap.get(this.mWho);
            if (y2 != null) {
                return y2;
            }
            Y y3 = new Y();
            hashMap.put(this.mWho, y3);
            return y3;
        } else {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        d();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new X();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (!this.mHidden) {
            X x2 = this.mFragmentManager;
            if (x2 != null) {
                Fragment fragment = this.mParentFragment;
                x2.getClass();
                if (fragment != null && fragment.isHidden()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        Fragment fragment;
        if (!this.mMenuVisible || (this.mFragmentManager != null && (fragment = this.mParentFragment) != null && !fragment.isMenuVisible())) {
            return false;
        }
        return true;
    }

    public boolean isPostponed() {
        C0204x xVar = this.mAnimationInfo;
        if (xVar == null) {
            return false;
        }
        return xVar.f3390s;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        X x2 = this.mFragmentManager;
        if (x2 == null) {
            return false;
        }
        return x2.K();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = r1.mView;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isVisible() {
        /*
            r1 = this;
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L_0x0020
            boolean r0 = r1.isHidden()
            if (r0 != 0) goto L_0x0020
            android.view.View r0 = r1.mView
            if (r0 == 0) goto L_0x0020
            android.os.IBinder r0 = r0.getWindowToken()
            if (r0 == 0) goto L_0x0020
            android.view.View r0 = r1.mView
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0020
            r0 = 1
            goto L_0x0021
        L_0x0020:
            r0 = 0
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.isVisible():boolean");
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.M();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i2 + " resultCode: " + i3 + " data: " + intent);
        }
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState(bundle);
        X x2 = this.mChildFragmentManager;
        if (x2.f3214t < 1) {
            x2.F = false;
            x2.f3189G = false;
            x2.f3195M.f3236i = false;
            x2.t(1);
        }
    }

    public Animation onCreateAnimation(int i2, boolean z2, int i3) {
        return null;
    }

    public Animator onCreateAnimator(int i2, boolean z2, int i3) {
        return null;
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = this.mContentLayoutId;
        if (i2 != 0) {
            return layoutInflater.inflate(i2, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z2) {
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z2) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z2) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z2) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.M();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
            }
            if (this.mView != null) {
                restoreViewState(this.mSavedFragmentState);
            }
            this.mSavedFragmentState = null;
            X x2 = this.mChildFragmentManager;
            x2.F = false;
            x2.f3189G = false;
            x2.f3195M.f3236i = false;
            x2.t(4);
            return;
        }
        throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onActivityCreated()"));
    }

    public void performAttach() {
        Iterator<C0205y> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.f3159d);
        if (this.mCalled) {
            Iterator it2 = this.mFragmentManager.n.iterator();
            while (it2.hasNext()) {
                ((b0) it2.next()).a(this);
            }
            X x2 = this.mChildFragmentManager;
            x2.F = false;
            x2.f3189G = false;
            x2.f3195M.f3236i = false;
            x2.t(0);
            return;
        }
        throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onAttach()"));
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.i(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.M();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new r() {
            public final void a(C0225t tVar, C0219m mVar) {
                View view;
                if (mVar == C0219m.ON_STOP && (view = Fragment.this.mView) != null) {
                    view.cancelPendingInputEvents();
                }
            }
        });
        this.mSavedStateRegistryController.b(bundle);
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.e(C0219m.ON_CREATE);
            return;
        }
        throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onCreate()"));
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z2 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z2 = true;
        }
        return z2 | this.mChildFragmentManager.j(menu, menuInflater);
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.M();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new q0(this, getViewModelStore());
        View onCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = onCreateView;
        if (onCreateView != null) {
            this.mViewLifecycleOwner.b();
            N.h(this.mView, this.mViewLifecycleOwner);
            View view = this.mView;
            q0 q0Var = this.mViewLifecycleOwner;
            g.e(view, "<this>");
            view.setTag(R.id.view_tree_view_model_store_owner, q0Var);
            C0402G.y(this.mView, this.mViewLifecycleOwner);
            this.mViewLifecycleOwnerLiveData.i(this.mViewLifecycleOwner);
        } else if (this.mViewLifecycleOwner.f3349f == null) {
            this.mViewLifecycleOwner = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    public void performDestroy() {
        this.mChildFragmentManager.k();
        this.mLifecycleRegistry.e(C0219m.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.t(1);
        if (this.mView != null) {
            q0 q0Var = this.mViewLifecycleOwner;
            q0Var.b();
            if (q0Var.f3349f.f3475c.compareTo(C0220n.f3467f) >= 0) {
                this.mViewLifecycleOwner.a(C0219m.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            C0385l lVar = C0290b.a(this).f4100b.f4097d;
            int i2 = lVar.f5285f;
            for (int i3 = 0; i3 < i2; i3++) {
                ((C0291c) lVar.f5284d[i3]).k();
            }
            this.mPerformedCreateView = false;
            return;
        }
        throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onDestroyView()"));
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled) {
            X x2 = this.mChildFragmentManager;
            if (!x2.f3190H) {
                x2.k();
                this.mChildFragmentManager = new X();
                return;
            }
            return;
        }
        throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onDetach()"));
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = onGetLayoutInflater;
        return onGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z2) {
        onMultiWindowModeChanged(z2);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (!this.mHasMenu || !this.mMenuVisible || !onOptionsItemSelected(menuItem)) {
            return this.mChildFragmentManager.o(menuItem);
        }
        return true;
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                onOptionsMenuClosed(menu);
            }
            this.mChildFragmentManager.p(menu);
        }
    }

    public void performPause() {
        this.mChildFragmentManager.t(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(C0219m.ON_PAUSE);
        }
        this.mLifecycleRegistry.e(C0219m.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z2) {
        onPictureInPictureModeChanged(z2);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z2 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z2 = true;
        }
        return z2 | this.mChildFragmentManager.s(menu);
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean J2 = X.J(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != J2) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(J2);
            onPrimaryNavigationFragmentChanged(J2);
            X x2 = this.mChildFragmentManager;
            x2.d0();
            x2.q(x2.f3218x);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.M();
        this.mChildFragmentManager.x(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (this.mCalled) {
            C0227v vVar = this.mLifecycleRegistry;
            C0219m mVar = C0219m.ON_RESUME;
            vVar.e(mVar);
            if (this.mView != null) {
                this.mViewLifecycleOwner.f3349f.e(mVar);
            }
            X x2 = this.mChildFragmentManager;
            x2.F = false;
            x2.f3189G = false;
            x2.f3195M.f3236i = false;
            x2.t(7);
            return;
        }
        throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onResume()"));
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.c(bundle);
        bundle.putParcelable("android:support:fragments", this.mChildFragmentManager.U());
    }

    public void performStart() {
        this.mChildFragmentManager.M();
        this.mChildFragmentManager.x(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (this.mCalled) {
            C0227v vVar = this.mLifecycleRegistry;
            C0219m mVar = C0219m.ON_START;
            vVar.e(mVar);
            if (this.mView != null) {
                this.mViewLifecycleOwner.f3349f.e(mVar);
            }
            X x2 = this.mChildFragmentManager;
            x2.F = false;
            x2.f3189G = false;
            x2.f3195M.f3236i = false;
            x2.t(5);
            return;
        }
        throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onStart()"));
    }

    public void performStop() {
        X x2 = this.mChildFragmentManager;
        x2.f3189G = true;
        x2.f3195M.f3236i = true;
        x2.t(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(C0219m.ON_STOP);
        }
        this.mLifecycleRegistry.e(C0219m.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        onViewCreated(this.mView, this.mSavedFragmentState);
        this.mChildFragmentManager.t(2);
    }

    public void postponeEnterTransition() {
        a().f3390s = true;
    }

    public final <I, O> androidx.activity.result.c registerForActivityResult(C0304a aVar, androidx.activity.result.b bVar) {
        return e(aVar, new C0202v(this, 0), bVar);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i2) {
        if (this.mHost != null) {
            X parentFragmentManager = getParentFragmentManager();
            if (parentFragmentManager.f3186C != null) {
                parentFragmentManager.f3187D.addLast(new U(this.mWho, i2));
                parentFragmentManager.f3186C.a(strArr);
                return;
            }
            parentFragmentManager.f3215u.getClass();
            return;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " not attached to Activity"));
    }

    public final E requireActivity() {
        E activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final X requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " not attached to a host."));
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(A.a.q("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.mChildFragmentManager.T(parcelable);
            X x2 = this.mChildFragmentManager;
            x2.F = false;
            x2.f3189G = false;
            x2.f3195M.f3236i = false;
            x2.t(1);
        }
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        if (this.mView != null) {
            q0 q0Var = this.mViewLifecycleOwner;
            q0Var.g.b(this.mSavedViewRegistryState);
            this.mSavedViewRegistryState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new AndroidRuntimeException(A.a.q("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        } else if (this.mView != null) {
            this.mViewLifecycleOwner.a(C0219m.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z2) {
        a().f3387p = Boolean.valueOf(z2);
    }

    public void setAllowReturnTransitionOverlap(boolean z2) {
        a().f3386o = Boolean.valueOf(z2);
    }

    public void setAnimations(int i2, int i3, int i4, int i5) {
        if (this.mAnimationInfo != null || i2 != 0 || i3 != 0 || i4 != 0 || i5 != 0) {
            a().f3375b = i2;
            a().f3376c = i3;
            a().f3377d = i4;
            a().f3378e = i5;
        }
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager == null || !isStateSaved()) {
            this.mArguments = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    public void setEnterSharedElementCallback(F f2) {
        a().getClass();
    }

    public void setEnterTransition(Object obj) {
        a().f3381i = obj;
    }

    public void setExitSharedElementCallback(F f2) {
        a().getClass();
    }

    public void setExitTransition(Object obj) {
        a().f3383k = obj;
    }

    public void setFocusedView(View view) {
        a().f3389r = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z2) {
        if (this.mHasMenu != z2) {
            this.mHasMenu = z2;
            if (isAdded() && !isHidden()) {
                ((D) this.mHost).f3148i.invalidateMenu();
            }
        }
    }

    public void setInitialSavedState(C0206z zVar) {
        Bundle bundle;
        if (this.mFragmentManager == null) {
            if (zVar == null || (bundle = zVar.f3391c) == null) {
                bundle = null;
            }
            this.mSavedFragmentState = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added");
    }

    public void setMenuVisibility(boolean z2) {
        if (this.mMenuVisible != z2) {
            this.mMenuVisible = z2;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((D) this.mHost).f3148i.invalidateMenu();
            }
        }
    }

    public void setNextTransition(int i2) {
        if (this.mAnimationInfo != null || i2 != 0) {
            a();
            this.mAnimationInfo.f3379f = i2;
        }
    }

    public void setPopDirection(boolean z2) {
        if (this.mAnimationInfo != null) {
            a().f3374a = z2;
        }
    }

    public void setPostOnViewCreatedAlpha(float f2) {
        a().f3388q = f2;
    }

    public void setReenterTransition(Object obj) {
        a().f3384l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z2) {
        c cVar = d.f1856a;
        d.b(new h(this, "Attempting to set retain instance for fragment " + this));
        d.a(this).getClass();
        b bVar = b.f1851f;
        if (bVar instanceof Void) {
            Void voidR = (Void) bVar;
        }
        this.mRetainInstance = z2;
        X x2 = this.mFragmentManager;
        if (x2 == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z2) {
            x2.f3195M.c(this);
        } else {
            x2.f3195M.f(this);
        }
    }

    public void setReturnTransition(Object obj) {
        a().f3382j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        a().f3385m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        a();
        C0204x xVar = this.mAnimationInfo;
        xVar.g = arrayList;
        xVar.f3380h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        a().n = obj;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i2) {
        X x2;
        if (fragment != null) {
            c cVar = d.f1856a;
            d.b(new h(this, "Attempting to set target fragment " + fragment + " with request code " + i2 + " for fragment " + this));
            d.a(this).getClass();
            b bVar = b.f1852i;
            if (bVar instanceof Void) {
                Void voidR = (Void) bVar;
            }
        }
        X x3 = this.mFragmentManager;
        if (fragment != null) {
            x2 = fragment.mFragmentManager;
        } else {
            x2 = null;
        }
        if (x3 == null || x2 == null || x3 == x2) {
            Fragment fragment2 = fragment;
            while (fragment2 != null) {
                if (!fragment2.equals(this)) {
                    fragment2 = fragment2.c(false);
                } else {
                    throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
                }
            }
            if (fragment == null) {
                this.mTargetWho = null;
            } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
                this.mTargetWho = null;
                this.mTarget = fragment;
                this.mTargetRequestCode = i2;
                return;
            } else {
                this.mTargetWho = fragment.mWho;
            }
            this.mTarget = null;
            this.mTargetRequestCode = i2;
            return;
        }
        throw new IllegalArgumentException(A.a.q("Fragment ", fragment, " must share the same FragmentManager to be set as a target fragment"));
    }

    @Deprecated
    public void setUserVisibleHint(boolean z2) {
        c cVar = d.f1856a;
        d.b(new h(this, "Attempting to set user visible hint to " + z2 + " for fragment " + this));
        d.a(this).getClass();
        b bVar = b.g;
        if (bVar instanceof Void) {
            Void voidR = (Void) bVar;
        }
        boolean z3 = false;
        if (!this.mUserVisibleHint && z2 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            X x2 = this.mFragmentManager;
            e0 f2 = x2.f(this);
            Fragment fragment = f2.f3275c;
            if (fragment.mDeferStart) {
                if (x2.f3198b) {
                    x2.f3191I = true;
                } else {
                    fragment.mDeferStart = false;
                    f2.j();
                }
            }
        }
        this.mUserVisibleHint = z2;
        if (this.mState < 5 && !z2) {
            z3 = true;
        }
        this.mDeferStart = z3;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z2);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        I i2 = this.mHost;
        if (i2 == null) {
            return false;
        }
        D d2 = (D) i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33) {
            d2.getClass();
            if (TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                return false;
            }
        }
        E e2 = d2.f3148i;
        if (i3 >= 32) {
            return C0486d.a(e2, str);
        }
        if (i3 == 31) {
            return C0485c.b(e2, str);
        }
        return C0484b.c(e2, str);
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent) {
        startActivity(intent, (Bundle) null);
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i2) {
        startActivityForResult(intent, i2, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        IntentSender intentSender2 = intentSender;
        int i6 = i2;
        Intent intent2 = intent;
        Bundle bundle2 = bundle;
        if (this.mHost != null) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i2 + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle2);
            }
            X parentFragmentManager = getParentFragmentManager();
            if (parentFragmentManager.f3185B != null) {
                if (bundle2 != null) {
                    if (intent2 == null) {
                        intent2 = new Intent();
                        intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                    }
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "ActivityOptions " + bundle2 + " were added to fillInIntent " + intent2 + " for fragment " + this);
                    }
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle2);
                }
                g.e(intentSender, "intentSender");
                int i7 = i3;
                i iVar = new i(intentSender, intent2, i3, i4);
                parentFragmentManager.f3187D.addLast(new U(this.mWho, i2));
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
                }
                parentFragmentManager.f3185B.a(iVar);
                return;
            }
            int i8 = i3;
            int i9 = i4;
            I i10 = parentFragmentManager.f3215u;
            if (i6 == -1) {
                i10.f3158c.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
            } else {
                i10.getClass();
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
        } else {
            throw new IllegalStateException(A.a.q("Fragment ", this, " not attached to Activity"));
        }
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo != null && a().f3390s) {
            if (this.mHost == null) {
                a().f3390s = false;
            } else if (Looper.myLooper() != this.mHost.f3160f.getLooper()) {
                this.mHost.f3160f.postAtFrontOfQueue(new C0199s(this, 1));
            } else {
                callStartTransitionListener(true);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(UserVerificationMethods.USER_VERIFY_PATTERN);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener((View.OnCreateContextMenuListener) null);
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) Q.b(context.getClassLoader(), str).getConstructor((Class[]) null).newInstance((Object[]) null);
            if (bundle != null) {
                bundle.setClassLoader(fragment.getClass().getClassLoader());
                fragment.setArguments(bundle);
            }
            return fragment;
        } catch (InstantiationException e2) {
            throw new RuntimeException(A.a.s("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(A.a.s("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException(A.a.s("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException(A.a.s("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e5);
        }
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        I i2 = this.mHost;
        if (i2 != null) {
            E e2 = ((D) i2).f3148i;
            LayoutInflater cloneInContext = e2.getLayoutInflater().cloneInContext(e2);
            cloneInContext.setFactory2(this.mChildFragmentManager.f3202f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public final String getString(int i2, Object... objArr) {
        return getResources().getString(i2, objArr);
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        I i2 = this.mHost;
        Activity activity = i2 == null ? null : i2.f3158c;
        if (activity != null) {
            this.mCalled = false;
            onAttach(activity);
        }
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        I i2 = this.mHost;
        Activity activity = i2 == null ? null : i2.f3158c;
        if (activity != null) {
            this.mCalled = false;
            onInflate(activity, attributeSet, bundle);
        }
    }

    public final void postponeEnterTransition(long j2, TimeUnit timeUnit) {
        Handler handler;
        a().f3390s = true;
        Handler handler2 = this.mPostponedHandler;
        if (handler2 != null) {
            handler2.removeCallbacks(this.mPostponedDurationRunnable);
        }
        X x2 = this.mFragmentManager;
        if (x2 != null) {
            handler = x2.f3215u.f3160f;
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler = handler;
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j2));
    }

    public final <I, O> androidx.activity.result.c registerForActivityResult(C0304a aVar, androidx.activity.result.g gVar, androidx.activity.result.b bVar) {
        return e(aVar, new C0202v(gVar, 2), bVar);
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        I i2 = this.mHost;
        if (i2 != null) {
            A.i.startActivity(i2.f3159d, intent, bundle);
            return;
        }
        throw new IllegalStateException(A.a.q("Fragment ", this, " not attached to Activity"));
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle) {
        if (this.mHost != null) {
            X parentFragmentManager = getParentFragmentManager();
            if (parentFragmentManager.f3184A != null) {
                parentFragmentManager.f3187D.addLast(new U(this.mWho, i2));
                if (!(intent == null || bundle == null)) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
                }
                parentFragmentManager.f3184A.a(intent);
                return;
            }
            I i3 = parentFragmentManager.f3215u;
            if (i2 == -1) {
                A.i.startActivity(i3.f3159d, intent, bundle);
            } else {
                i3.getClass();
                throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
            }
        } else {
            throw new IllegalStateException(A.a.q("Fragment ", this, " not attached to Activity"));
        }
    }

    public Fragment(int i2) {
        this();
        this.mContentLayoutId = i2;
    }
}
