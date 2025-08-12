package androidx.lifecycle;

import android.app.Activity;
import f1.g;

public final class F extends C0213g {
    final /* synthetic */ H this$0;

    public F(H h2) {
        this.this$0 = h2;
    }

    public void onActivityPostResumed(Activity activity) {
        g.e(activity, "activity");
        this.this$0.a();
    }

    public void onActivityPostStarted(Activity activity) {
        g.e(activity, "activity");
        H h2 = this.this$0;
        int i2 = h2.f3406c + 1;
        h2.f3406c = i2;
        if (i2 == 1 && h2.g) {
            h2.f3410j.e(C0219m.ON_START);
            h2.g = false;
        }
    }
}
