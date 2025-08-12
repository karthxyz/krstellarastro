package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import f1.g;

/* renamed from: androidx.lifecycle.g  reason: case insensitive filesystem */
public abstract class C0213g implements Application.ActivityLifecycleCallbacks {
    public void onActivityCreated(Activity activity, Bundle bundle) {
        g.e(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        g.e(activity, "activity");
    }

    public void onActivityPaused(Activity activity) {
        g.e(activity, "activity");
    }

    public void onActivityResumed(Activity activity) {
        g.e(activity, "activity");
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        g.e(activity, "activity");
        g.e(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        g.e(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        g.e(activity, "activity");
    }
}
