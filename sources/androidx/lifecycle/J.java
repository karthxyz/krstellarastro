package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import f1.g;

public final class J implements Application.ActivityLifecycleCallbacks {
    public static final I Companion = new Object();

    public static final void registerIn(Activity activity) {
        Companion.getClass();
        g.e(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new J());
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        g.e(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        g.e(activity, "activity");
    }

    public void onActivityPaused(Activity activity) {
        g.e(activity, "activity");
    }

    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        g.e(activity, "activity");
        int i2 = K.f3413d;
        N.d(activity, C0219m.ON_CREATE);
    }

    public void onActivityPostResumed(Activity activity) {
        g.e(activity, "activity");
        int i2 = K.f3413d;
        N.d(activity, C0219m.ON_RESUME);
    }

    public void onActivityPostStarted(Activity activity) {
        g.e(activity, "activity");
        int i2 = K.f3413d;
        N.d(activity, C0219m.ON_START);
    }

    public void onActivityPreDestroyed(Activity activity) {
        g.e(activity, "activity");
        int i2 = K.f3413d;
        N.d(activity, C0219m.ON_DESTROY);
    }

    public void onActivityPrePaused(Activity activity) {
        g.e(activity, "activity");
        int i2 = K.f3413d;
        N.d(activity, C0219m.ON_PAUSE);
    }

    public void onActivityPreStopped(Activity activity) {
        g.e(activity, "activity");
        int i2 = K.f3413d;
        N.d(activity, C0219m.ON_STOP);
    }

    public void onActivityResumed(Activity activity) {
        g.e(activity, "activity");
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        g.e(activity, "activity");
        g.e(bundle, "bundle");
    }

    public void onActivityStarted(Activity activity) {
        g.e(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        g.e(activity, "activity");
    }
}
