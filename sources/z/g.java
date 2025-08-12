package z;

import B0.b;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

public final class g implements Application.ActivityLifecycleCallbacks {

    /* renamed from: c  reason: collision with root package name */
    public Object f5947c;

    /* renamed from: d  reason: collision with root package name */
    public Activity f5948d;

    /* renamed from: f  reason: collision with root package name */
    public final int f5949f;
    public boolean g = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5950i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5951j = false;

    public g(Activity activity) {
        this.f5948d = activity;
        this.f5949f = activity.hashCode();
    }

    public final void onActivityDestroyed(Activity activity) {
        if (this.f5948d == activity) {
            this.f5948d = null;
            this.f5950i = true;
        }
    }

    public final void onActivityPaused(Activity activity) {
        if (this.f5950i && !this.f5951j && !this.g) {
            Object obj = this.f5947c;
            try {
                Object obj2 = h.f5954c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f5949f) {
                    h.g.postAtFrontOfQueue(new b(h.f5953b.get(activity), 12, obj2, false));
                    this.f5951j = true;
                    this.f5947c = null;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
        }
    }

    public final void onActivityStarted(Activity activity) {
        if (this.f5948d == activity) {
            this.g = true;
        }
    }

    public final void onActivityResumed(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
