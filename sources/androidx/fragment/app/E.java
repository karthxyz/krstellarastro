package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0227v;
import b0.C0290b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import z.C0483a;
import z.C0487e;
import z.F;

public abstract class E extends ComponentActivity implements C0487e {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final C0227v mFragmentLifecycleRegistry = new C0227v(this);
    final H mFragments = new H(new D(this));
    boolean mResumed;
    boolean mStopped = true;

    public E() {
        getSavedStateRegistry().d(LIFECYCLE_TAG, new A(this, 0));
        addOnConfigurationChangedListener(new B(this, 0));
        addOnNewIntentListener(new B(this, 1));
        addOnContextAvailableListener(new C(this));
    }

    public static boolean c(X x2) {
        boolean z2 = false;
        for (Fragment fragment : x2.f3199c.g()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    z2 |= c(fragment.getChildFragmentManager());
                }
                q0 q0Var = fragment.mViewLifecycleOwner;
                C0220n nVar = C0220n.g;
                if (q0Var != null) {
                    q0Var.b();
                    if (q0Var.f3349f.f3475c.compareTo(nVar) >= 0) {
                        fragment.mViewLifecycleOwner.f3349f.g();
                        z2 = true;
                    }
                }
                if (fragment.mLifecycleRegistry.f3475c.compareTo(nVar) >= 0) {
                    fragment.mLifecycleRegistry.g();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f3157a.g.f3202f.onCreateView(view, str, context, attributeSet);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                C0290b.a(this).b(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.f3157a.g.u(str, fileDescriptor, printWriter, strArr);
        }
    }

    public X getSupportFragmentManager() {
        return this.mFragments.f3157a.g;
    }

    @Deprecated
    public C0290b getSupportLoaderManager() {
        return C0290b.a(this);
    }

    public void markFragmentsCreated() {
        do {
        } while (c(getSupportFragmentManager()));
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i2, i3, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(C0219m.ON_CREATE);
        Y y2 = this.mFragments.f3157a.g;
        y2.F = false;
        y2.f3189G = false;
        y2.f3195M.f3236i = false;
        y2.t(1);
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f3157a.g.k();
        this.mFragmentLifecycleRegistry.e(C0219m.ON_DESTROY);
    }

    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 6) {
            return this.mFragments.f3157a.g.i(menuItem);
        }
        return false;
    }

    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f3157a.g.t(5);
        this.mFragmentLifecycleRegistry.e(C0219m.ON_PAUSE);
    }

    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f3157a.g.x(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(C0219m.ON_RESUME);
        Y y2 = this.mFragments.f3157a.g;
        y2.F = false;
        y2.f3189G = false;
        y2.f3195M.f3236i = false;
        y2.t(7);
    }

    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            Y y2 = this.mFragments.f3157a.g;
            y2.F = false;
            y2.f3189G = false;
            y2.f3195M.f3236i = false;
            y2.t(4);
        }
        this.mFragments.f3157a.g.x(true);
        this.mFragmentLifecycleRegistry.e(C0219m.ON_START);
        Y y3 = this.mFragments.f3157a.g;
        y3.F = false;
        y3.f3189G = false;
        y3.f3195M.f3236i = false;
        y3.t(5);
    }

    public void onStateNotSaved() {
        this.mFragments.a();
    }

    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        Y y2 = this.mFragments.f3157a.g;
        y2.f3189G = true;
        y2.f3195M.f3236i = true;
        y2.t(4);
        this.mFragmentLifecycleRegistry.e(C0219m.ON_STOP);
    }

    public void setEnterSharedElementCallback(F f2) {
        C0483a.c(this, (SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(F f2) {
        C0483a.d(this, (SharedElementCallback) null);
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i2) {
        startActivityFromFragment(fragment, intent, i2, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        if (i2 == -1) {
            startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        C0483a.a(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        C0483a.b(this);
    }

    public void supportStartPostponedEnterTransition() {
        C0483a.e(this);
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i2) {
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView((View) null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle) {
        if (i2 == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i2, bundle);
        }
    }
}
