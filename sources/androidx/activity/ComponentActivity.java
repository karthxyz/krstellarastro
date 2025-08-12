package androidx.activity;

import A.l;
import C0.f;
import H0.C0016f0;
import J.a;
import K1.C0512d;
import a0.C0075b;
import a0.C0076c;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.b;
import androidx.activity.result.c;
import androidx.activity.result.g;
import androidx.activity.result.h;
import androidx.core.view.C0163l;
import androidx.core.view.C0171p;
import androidx.fragment.app.P;
import androidx.lifecycle.C0215i;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.C0227v;
import androidx.lifecycle.K;
import androidx.lifecycle.N;
import androidx.lifecycle.S;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.lifecycle.Z;
import androidx.lifecycle.r;
import c.C0295a;
import c.C0296b;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.guruvashishta.brahmaved.R;
import d.C0304a;
import j0.C0351d;
import j0.C0352e;
import j0.C0353f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import t0.C0402G;
import z.C;
import z.D;
import z.E;
import z.m;
import z.o;

public abstract class ComponentActivity extends m implements Z, C0215i, C0353f, y, h, l, A.m, C, D, C0163l {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final g mActivityResultRegistry;
    private int mContentLayoutId;
    final C0295a mContextAwareHelper = new C0295a();
    private X mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;
    final o mFullyDrawnReporter;
    private final C0227v mLifecycleRegistry = new C0227v(this);
    private final C0171p mMenuHostHelper = new C0171p(new d(this, 0));
    private final AtomicInteger mNextLocalRequestCode;
    /* access modifiers changed from: private */
    public x mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<a> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<a> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<a> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<a> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<a> mOnTrimMemoryListeners;
    final l mReportFullyDrawnExecutor;
    final C0352e mSavedStateRegistryController;
    private Y mViewModelStore;

    /* JADX WARNING: type inference failed for: r1v15, types: [androidx.activity.ImmLeaksCleaner, androidx.lifecycle.s, java.lang.Object] */
    public ComponentActivity() {
        C0352e eVar = new C0352e(this);
        this.mSavedStateRegistryController = eVar;
        this.mOnBackPressedDispatcher = null;
        m mVar = new m(this);
        this.mReportFullyDrawnExecutor = mVar;
        this.mFullyDrawnReporter = new o(mVar, new e(this, 0));
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new i(this);
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() != null) {
            int i2 = Build.VERSION.SDK_INT;
            getLifecycle().a(new r() {
                public final void a(C0225t tVar, C0219m mVar) {
                    View view;
                    if (mVar == C0219m.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        if (window != null) {
                            view = window.peekDecorView();
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            view.cancelPendingInputEvents();
                        }
                    }
                }
            });
            getLifecycle().a(new r() {
                public final void a(C0225t tVar, C0219m mVar) {
                    if (mVar == C0219m.ON_DESTROY) {
                        ComponentActivity.this.mContextAwareHelper.f4103b = null;
                        if (!ComponentActivity.this.isChangingConfigurations()) {
                            ComponentActivity.this.getViewModelStore().a();
                        }
                        m mVar2 = (m) ComponentActivity.this.mReportFullyDrawnExecutor;
                        ComponentActivity componentActivity = mVar2.g;
                        componentActivity.getWindow().getDecorView().removeCallbacks(mVar2);
                        componentActivity.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(mVar2);
                    }
                }
            });
            getLifecycle().a(new r() {
                public final void a(C0225t tVar, C0219m mVar) {
                    ComponentActivity componentActivity = ComponentActivity.this;
                    componentActivity.ensureViewModelStore();
                    componentActivity.getLifecycle().b(this);
                }
            });
            eVar.a();
            N.e(this);
            if (i2 <= 23) {
                C0221o lifecycle = getLifecycle();
                ? obj = new Object();
                obj.f1933c = this;
                lifecycle.a(obj);
            }
            getSavedStateRegistry().d(ACTIVITY_RESULT_TAG, new f(this, 0));
            addOnContextAvailableListener(new g(this));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    public static void a(ComponentActivity componentActivity) {
        Bundle a3 = componentActivity.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (a3 != null) {
            g gVar = componentActivity.mActivityResultRegistry;
            gVar.getClass();
            ArrayList<Integer> integerArrayList = a3.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = a3.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList != null && integerArrayList != null) {
                gVar.f1984d = a3.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                Bundle bundle = a3.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                Bundle bundle2 = gVar.g;
                bundle2.putAll(bundle);
                for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
                    String str = stringArrayList.get(i2);
                    HashMap hashMap = gVar.f1982b;
                    boolean containsKey = hashMap.containsKey(str);
                    HashMap hashMap2 = gVar.f1981a;
                    if (containsKey) {
                        Integer num = (Integer) hashMap.remove(str);
                        if (!bundle2.containsKey(str)) {
                            hashMap2.remove(num);
                        }
                    }
                    Integer num2 = integerArrayList.get(i2);
                    num2.intValue();
                    String str2 = stringArrayList.get(i2);
                    hashMap2.put(num2, str2);
                    hashMap.put(str2, num2);
                }
            }
        }
    }

    public static Bundle b(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        g gVar = componentActivity.mActivityResultRegistry;
        gVar.getClass();
        HashMap hashMap = gVar.f1982b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList(hashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList(hashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList(gVar.f1984d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) gVar.g.clone());
        return bundle;
    }

    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.g(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(androidx.core.view.r rVar) {
        C0171p pVar = this.mMenuHostHelper;
        pVar.f2958b.add(rVar);
        pVar.f2957a.run();
    }

    public final void addOnConfigurationChangedListener(a aVar) {
        this.mOnConfigurationChangedListeners.add(aVar);
    }

    public final void addOnContextAvailableListener(C0296b bVar) {
        C0295a aVar = this.mContextAwareHelper;
        aVar.getClass();
        f1.g.e(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Context context = aVar.f4103b;
        if (context != null) {
            bVar.a(context);
        }
        aVar.f4102a.add(bVar);
    }

    public final void addOnMultiWindowModeChangedListener(a aVar) {
        this.mOnMultiWindowModeChangedListeners.add(aVar);
    }

    public final void addOnNewIntentListener(a aVar) {
        this.mOnNewIntentListeners.add(aVar);
    }

    public final void addOnPictureInPictureModeChangedListener(a aVar) {
        this.mOnPictureInPictureModeChangedListeners.add(aVar);
    }

    public final void addOnTrimMemoryListener(a aVar) {
        this.mOnTrimMemoryListeners.add(aVar);
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            k kVar = (k) getLastNonConfigurationInstance();
            if (kVar != null) {
                this.mViewModelStore = kVar.f1954b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new Y();
            }
        }
    }

    public final g getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    public C0075b getDefaultViewModelCreationExtras() {
        C0076c cVar = new C0076c();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cVar.f1878a;
        if (application != null) {
            linkedHashMap.put(V.f3451c, getApplication());
        }
        linkedHashMap.put(N.f3426a, this);
        linkedHashMap.put(N.f3427b, this);
        if (!(getIntent() == null || getIntent().getExtras() == null)) {
            linkedHashMap.put(N.f3428c, getIntent().getExtras());
        }
        return cVar;
    }

    public X getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new S(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    public o getFullyDrawnReporter() {
        return this.mFullyDrawnReporter;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        k kVar = (k) getLastNonConfigurationInstance();
        if (kVar != null) {
            return kVar.f1953a;
        }
        return null;
    }

    public C0221o getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public final x getOnBackPressedDispatcher() {
        if (this.mOnBackPressedDispatcher == null) {
            this.mOnBackPressedDispatcher = new x(new C0016f0(this, 2));
            getLifecycle().a(new r() {
                public final void a(C0225t tVar, C0219m mVar) {
                    if (mVar == C0219m.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                        x access$100 = ComponentActivity.this.mOnBackPressedDispatcher;
                        OnBackInvokedDispatcher a3 = j.a((ComponentActivity) tVar);
                        access$100.getClass();
                        f1.g.e(a3, "invoker");
                        access$100.f2003e = a3;
                        access$100.c(access$100.g);
                    }
                }
            });
        }
        return this.mOnBackPressedDispatcher;
    }

    public final C0351d getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f5116b;
    }

    public Y getViewModelStore() {
        if (getApplication() != null) {
            ensureViewModelStore();
            return this.mViewModelStore;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public void initializeViewTreeOwners() {
        N.h(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        f1.g.e(decorView, "<this>");
        decorView.setTag(R.id.view_tree_view_model_store_owner, this);
        C0402G.y(getWindow().getDecorView(), this);
        C0512d.C(getWindow().getDecorView(), this);
        View decorView2 = getWindow().getDecorView();
        f1.g.e(decorView2, "<this>");
        decorView2.setTag(R.id.report_drawn, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        if (!this.mActivityResultRegistry.a(i2, i3, intent)) {
            super.onActivityResult(i2, i3, intent);
        }
    }

    @Deprecated
    public void onBackPressed() {
        getOnBackPressedDispatcher().b();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<a> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.b(bundle);
        C0295a aVar = this.mContextAwareHelper;
        aVar.getClass();
        aVar.f4103b = this;
        Iterator it = aVar.f4102a.iterator();
        while (it.hasNext()) {
            ((C0296b) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i2 = K.f3413d;
        N.g(this);
        int i3 = this.mContentLayoutId;
        if (i3 != 0) {
            setContentView(i3);
        }
    }

    public boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        C0171p pVar = this.mMenuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = pVar.f2958b.iterator();
        while (it.hasNext()) {
            ((P) ((androidx.core.view.r) it.next())).f3174a.j(menu, menuInflater);
        }
        return true;
    }

    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            return this.mMenuHostHelper.c(menuItem);
        }
        return false;
    }

    public void onMultiWindowModeChanged(boolean z2) {
        if (!this.mDispatchingOnMultiWindowModeChanged) {
            Iterator<a> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new o(z2));
            }
        }
    }

    public void onNewIntent(@SuppressLint({"UnknownNullness", "MissingNullability"}) Intent intent) {
        super.onNewIntent(intent);
        Iterator<a> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    public void onPanelClosed(int i2, Menu menu) {
        Iterator it = this.mMenuHostHelper.f2958b.iterator();
        while (it.hasNext()) {
            ((P) ((androidx.core.view.r) it.next())).f3174a.p(menu);
        }
        super.onPanelClosed(i2, menu);
    }

    public void onPictureInPictureModeChanged(boolean z2) {
        if (!this.mDispatchingOnPictureInPictureModeChanged) {
            Iterator<a> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new E(z2));
            }
        }
    }

    public boolean onPreparePanel(int i2, View view, Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        Iterator it = this.mMenuHostHelper.f2958b.iterator();
        while (it.hasNext()) {
            ((P) ((androidx.core.view.r) it.next())).f3174a.s(menu);
        }
        return true;
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (!this.mActivityResultRegistry.a(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i2, strArr, iArr);
        }
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [androidx.activity.k, java.lang.Object] */
    public final Object onRetainNonConfigurationInstance() {
        k kVar;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        Y y2 = this.mViewModelStore;
        if (y2 == null && (kVar = (k) getLastNonConfigurationInstance()) != null) {
            y2 = kVar.f1954b;
        }
        if (y2 == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        ? obj = new Object();
        obj.f1953a = onRetainCustomNonConfigurationInstance;
        obj.f1954b = y2;
        return obj;
    }

    public void onSaveInstanceState(Bundle bundle) {
        C0221o lifecycle = getLifecycle();
        if (lifecycle instanceof C0227v) {
            ((C0227v) lifecycle).g();
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.c(bundle);
    }

    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator<a> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i2));
        }
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.f4103b;
    }

    public final <I, O> c registerForActivityResult(C0304a aVar, b bVar) {
        return registerForActivityResult(aVar, this.mActivityResultRegistry, bVar);
    }

    public void removeMenuProvider(androidx.core.view.r rVar) {
        this.mMenuHostHelper.d(rVar);
    }

    public final void removeOnConfigurationChangedListener(a aVar) {
        this.mOnConfigurationChangedListeners.remove(aVar);
    }

    public final void removeOnContextAvailableListener(C0296b bVar) {
        C0295a aVar = this.mContextAwareHelper;
        aVar.getClass();
        f1.g.e(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        aVar.f4102a.remove(bVar);
    }

    public final void removeOnMultiWindowModeChangedListener(a aVar) {
        this.mOnMultiWindowModeChangedListeners.remove(aVar);
    }

    public final void removeOnNewIntentListener(a aVar) {
        this.mOnNewIntentListeners.remove(aVar);
    }

    public final void removeOnPictureInPictureModeChangedListener(a aVar) {
        this.mOnPictureInPictureModeChangedListeners.remove(aVar);
    }

    public final void removeOnTrimMemoryListener(a aVar) {
        this.mOnTrimMemoryListeners.remove(aVar);
    }

    public void reportFullyDrawn() {
        try {
            if (f.t()) {
                Trace.beginSection(f.D("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            this.mFullyDrawnReporter.a();
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void setContentView(int i2) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.g(getWindow().getDecorView());
        super.setContentView(i2);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i2) {
        super.startActivityForResult(intent, i2);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    /* JADX INFO: finally extract failed */
    public void onMultiWindowModeChanged(boolean z2, Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z2, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<a> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                f1.g.e(configuration, "newConfig");
                it.next().accept(new o(z2));
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z2, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<a> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                f1.g.e(configuration, "newConfig");
                it.next().accept(new E(z2));
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    public final <I, O> c registerForActivityResult(C0304a aVar, g gVar, b bVar) {
        return gVar.c("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, aVar, bVar);
    }

    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.g(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        super.startActivityForResult(intent, i2, bundle);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    public void addMenuProvider(androidx.core.view.r rVar, C0225t tVar) {
        this.mMenuHostHelper.a(rVar, tVar);
    }

    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.g(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(androidx.core.view.r rVar, C0225t tVar, C0220n nVar) {
        this.mMenuHostHelper.b(rVar, tVar, nVar);
    }
}
