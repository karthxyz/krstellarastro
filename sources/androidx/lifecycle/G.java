package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import f1.g;

public final class G extends C0213g {
    final /* synthetic */ H this$0;

    public G(H h2) {
        this.this$0 = h2;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        g.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i2 = K.f3413d;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            g.c(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((K) findFragmentByTag).f3414c = this.this$0.f3412p;
        }
    }

    public void onActivityPaused(Activity activity) {
        g.e(activity, "activity");
        H h2 = this.this$0;
        int i2 = h2.f3407d - 1;
        h2.f3407d = i2;
        if (i2 == 0) {
            Handler handler = h2.f3409i;
            g.b(handler);
            handler.postDelayed(h2.f3411o, 700);
        }
    }

    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        g.e(activity, "activity");
        E.a(activity, new F(this.this$0));
    }

    public void onActivityStopped(Activity activity) {
        g.e(activity, "activity");
        H h2 = this.this$0;
        int i2 = h2.f3406c - 1;
        h2.f3406c = i2;
        if (i2 == 0 && h2.f3408f) {
            h2.f3410j.e(C0219m.ON_STOP);
            h2.g = true;
        }
    }
}
