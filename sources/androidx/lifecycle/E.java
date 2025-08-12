package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import f1.g;

public abstract class E {
    public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        g.e(activity, "activity");
        g.e(activityLifecycleCallbacks, "callback");
        activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }
}
